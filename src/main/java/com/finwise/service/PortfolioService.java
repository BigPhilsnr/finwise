package com.finwise.service;

import com.finwise.model.Portfolio;
import com.finwise.model.User;
import com.finwise.repository.PortfolioRepository;
import com.finwise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Portfolio> findAll() {
        return portfolioRepository.findAll();
    }

    public Optional<Portfolio> findById(Long id) {
        return portfolioRepository.findById(id);
    }

    public List<Portfolio> findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return portfolioRepository.findByUser(user);
        }
        return List.of();
    }

    public List<Portfolio> findByUserUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return portfolioRepository.findByUser(user.get());
        }
        return List.of();
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public Portfolio findByIdAndUserUsername(Long id, String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            Optional<Portfolio> portfolio = portfolioRepository.findById(id);
            if (portfolio.isPresent() && portfolio.get().getUser().getId().equals(user.get().getId())) {
                return portfolio.get();
            }
        }
        return null;
    }

    public Portfolio savePortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    public Portfolio updatePortfolio(Long id, Portfolio portfolioDetails, String username) {
        Portfolio portfolio = findByIdAndUserUsername(id, username);
        if (portfolio != null) {
            portfolio.setName(portfolioDetails.getName());
            portfolio.setDescription(portfolioDetails.getDescription());
            portfolio.setTotalValue(portfolioDetails.getTotalValue());
            return portfolioRepository.save(portfolio);
        }
        return null;
    }

    public boolean deletePortfolio(Long id, String username) {
        Portfolio portfolio = findByIdAndUserUsername(id, username);
        if (portfolio != null) {
            portfolioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Portfolio save(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    public void deleteById(Long id) {
        portfolioRepository.deleteById(id);
    }
}