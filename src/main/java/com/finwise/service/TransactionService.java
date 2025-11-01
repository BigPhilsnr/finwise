package com.finwise.service;

import com.finwise.model.Transaction;
import com.finwise.model.User;
import com.finwise.repository.TransactionRepository;
import com.finwise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }

    public Optional<Transaction> findById(Long id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return transactionRepository.findByUser(user);
        }
        return List.of();
    }

    public List<Transaction> findByUserUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return transactionRepository.findByUser(user.get());
        }
        return List.of();
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public Transaction findByIdAndUserUsername(Long id, String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            Optional<Transaction> transaction = transactionRepository.findById(id);
            if (transaction.isPresent() && transaction.get().getUser().getId().equals(user.get().getId())) {
                return transaction.get();
            }
        }
        return null;
    }

    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction updateTransaction(Long id, Transaction transactionDetails, String username) {
        Transaction transaction = findByIdAndUserUsername(id, username);
        if (transaction != null) {
            transaction.setAmount(transactionDetails.getAmount());
            transaction.setDescription(transactionDetails.getDescription());
            transaction.setCategory(transactionDetails.getCategory());
            transaction.setType(transactionDetails.getType());
            transaction.setDate(transactionDetails.getDate());
            return transactionRepository.save(transaction);
        }
        return null;
    }

    public boolean deleteTransaction(Long id, String username) {
        Transaction transaction = findByIdAndUserUsername(id, username);
        if (transaction != null) {
            transactionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Transaction> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return transactionRepository.findByUserAndDateBetween(user, start, end);
        }
        return List.of();
    }

    public Transaction save(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public void deleteById(Long id) {
        transactionRepository.deleteById(id);
    }
}