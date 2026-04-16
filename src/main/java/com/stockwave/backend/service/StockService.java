package com.stockwave.backend.service;
import com.stockwave.backend.models.*;
import com.stockwave.backend.repositories.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {
    UserRepository userRepository;
    PortfolioRepository portfolioRepository;
    TransactionRepository transactionRepository;
    StockRepository stockRepository;

    public StockService(UserRepository userRepository, PortfolioRepository portfolioRepository, TransactionRepository transactionRepository,StockRepository stockRepository){
        this.userRepository = userRepository;
        this.portfolioRepository = portfolioRepository;
        this.transactionRepository = transactionRepository;
        this.stockRepository = stockRepository;
    }

    public String buyStock(String email, String symbol, int shares){
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() ->  new RuntimeException("User Not Found!"));

        Stock stock = stockRepository.findStockBySymbol(symbol)
                .orElseThrow(() -> new  RuntimeException("No such stock"));

        Double balance = user.getBalance();
        double purchase = shares * stock.getPrice();
        if(purchase > balance){
            throw new RuntimeException("Not enough balance available to purchase");
        }
        balance -= purchase;
        user.setBalance(balance);
        userRepository.save(user);

        Optional<Portfolio> existingPortfolio = portfolioRepository.findPortfolioItemByUserAndStock(user, stock);
        Portfolio portfolio;
        if(existingPortfolio.isPresent()) {
            portfolio = existingPortfolio.get();
            portfolio.setSharesOwned(portfolio.getSharesOwned() + shares);
            portfolioRepository.save(portfolio);
        } else {
            Portfolio newPortfolio = new Portfolio();
            newPortfolio.setUser(user);
            newPortfolio.setStock(stock);
            newPortfolio.setSharesOwned(shares);
            portfolioRepository.save(newPortfolio);
        }

        Transaction transaction = new Transaction();
        transaction.setType(TransactionType.BUY);
        transaction.setStock(stock);
        transaction.setUser(user);
        transaction.setTotalAmount(purchase);
        transaction.setTotalShares(shares);
        transaction.setPriceDuringPurchase(stock.getPrice());
        transactionRepository.save(transaction);

        return "Stock " + symbol + " purchased successfully";
    }

    public String sellStock(String email, String symbol, int shares){
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() ->  new RuntimeException("User Not Found!"));

        Stock stock = stockRepository.findStockBySymbol(symbol)
                .orElseThrow(() -> new  RuntimeException("No such stock"));

        Optional<Portfolio> existingPortfolio = portfolioRepository.findPortfolioItemByUserAndStock(user, stock);
        if(existingPortfolio.isEmpty()){
            throw new RuntimeException("No such stock purchased to be sold");
        }

        Portfolio portfolio = existingPortfolio.get();
        double sales = shares * stock.getPrice();
        if(shares > portfolio.getSharesOwned()){
            throw new RuntimeException("No enough shares to sell");
        }
        Double balance = user.getBalance();
        balance += sales;
        user.setBalance(balance);
        userRepository.save(user);

        portfolio.setSharesOwned(portfolio.getSharesOwned() - shares);
        if(portfolio.getSharesOwned() == 0){
            portfolioRepository.delete(portfolio);
        } else {
            portfolioRepository.save(portfolio);
        }

        Transaction transaction = new Transaction();
        transaction.setType(TransactionType.SELL);
        transaction.setStock(stock);
        transaction.setUser(user);
        transaction.setTotalAmount(sales);
        transaction.setTotalShares(shares);
        transaction.setPriceDuringPurchase(stock.getPrice());
        transactionRepository.save(transaction);

        return "Stock " + symbol + " sold successfully";
    }

    public List<Stock> getAllStocks() {
        return stockRepository.findAll();
    }

    public List<Portfolio> returnPortfolioByEmail(String email){
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found!"));

        return portfolioRepository.findByUser(user);
    }

    public List<Transaction> returnTransactionHistory(String email){
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found!"));
        return transactionRepository.findTransactionsByUser(user);
    }
}
