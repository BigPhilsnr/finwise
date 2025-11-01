package com.finwise.service;

import com.finwise.model.Budget;
import com.finwise.model.User;
import com.finwise.repository.BudgetRepository;
import com.finwise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Budget> findAll() {
        return budgetRepository.findAll();
    }

    public Optional<Budget> findById(Long id) {
        return budgetRepository.findById(id);
    }

    public List<Budget> findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return budgetRepository.findByUser(user);
        }
        return List.of();
    }

    public List<Budget> findByUserUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return budgetRepository.findByUser(user.get());
        }
        return List.of();
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public Budget findByIdAndUserUsername(Long id, String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            Optional<Budget> budget = budgetRepository.findById(id);
            if (budget.isPresent() && budget.get().getUser().getId().equals(user.get().getId())) {
                return budget.get();
            }
        }
        return null;
    }

    public Budget saveBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public Budget updateBudget(Long id, Budget budgetDetails, String username) {
        Budget budget = findByIdAndUserUsername(id, username);
        if (budget != null) {
            budget.setName(budgetDetails.getName());
            budget.setAmount(budgetDetails.getAmount());
            budget.setCategory(budgetDetails.getCategory());
            return budgetRepository.save(budget);
        }
        return null;
    }

    public boolean deleteBudget(Long id, String username) {
        Budget budget = findByIdAndUserUsername(id, username);
        if (budget != null) {
            budgetRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteById(Long id) {
        budgetRepository.deleteById(id);
    }
}