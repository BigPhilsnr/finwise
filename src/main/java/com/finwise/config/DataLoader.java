package com.finwise.config;

import com.finwise.model.*;
import com.finwise.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create roles
        Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseGet(() -> {
                    Role role = new Role(ERole.ROLE_USER);
                    return roleRepository.save(role);
                });

        Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                .orElseGet(() -> {
                    Role role = new Role(ERole.ROLE_ADMIN);
                    return roleRepository.save(role);
                });

        // Create sample users
        User user1 = new User();
        user1.setUsername("john_doe");
        user1.setPassword(passwordEncoder.encode("password123"));
        user1.setEmail("john@example.com");
        user1.setEnabled(true);
        user1.setRoles(new HashSet<>(Arrays.asList(userRole)));

        User user2 = new User();
        user2.setUsername("admin");
        user2.setPassword(passwordEncoder.encode("admin123"));
        user2.setEmail("admin@example.com");
        user2.setEnabled(true);
        user2.setRoles(new HashSet<>(Arrays.asList(adminRole)));

        userRepository.saveAll(Arrays.asList(user1, user2));

        // Create sample budgets
        Budget budget1 = new Budget();
        budget1.setName("Monthly Budget");
        budget1.setAmount(BigDecimal.valueOf(5000.00));
        budget1.setCategory("General");
        budget1.setUser(user1);

        Budget budget2 = new Budget();
        budget2.setName("Food Budget");
        budget2.setAmount(BigDecimal.valueOf(800.00));
        budget2.setCategory("Food");
        budget2.setUser(user1);

        budgetRepository.saveAll(Arrays.asList(budget1, budget2));

        // Create sample transactions
        Transaction transaction1 = new Transaction();
        transaction1.setAmount(BigDecimal.valueOf(150.00));
        transaction1.setDescription("Grocery shopping");
        transaction1.setCategory("Food");
        transaction1.setType(Transaction.TransactionType.EXPENSE);
        transaction1.setDate(LocalDate.now());
        transaction1.setUser(user1);

        Transaction transaction2 = new Transaction();
        transaction2.setAmount(BigDecimal.valueOf(3000.00));
        transaction2.setDescription("Salary");
        transaction2.setCategory("Income");
        transaction2.setType(Transaction.TransactionType.INCOME);
        transaction2.setDate(LocalDate.now());
        transaction2.setUser(user1);

        transactionRepository.saveAll(Arrays.asList(transaction1, transaction2));

        // Create sample portfolios
        Portfolio portfolio1 = new Portfolio();
        portfolio1.setName("Tech Stocks");
        portfolio1.setDescription("Technology sector investments");
        portfolio1.setTotalValue(BigDecimal.valueOf(10000.00));
        portfolio1.setUser(user1);

        Portfolio portfolio2 = new Portfolio();
        portfolio2.setName("Bonds");
        portfolio2.setDescription("Government bonds");
        portfolio2.setTotalValue(BigDecimal.valueOf(5000.00));
        portfolio2.setUser(user1);

        portfolioRepository.saveAll(Arrays.asList(portfolio1, portfolio2));

        // Create sample goals
        Goal goal1 = new Goal();
        goal1.setName("Emergency Fund");
        goal1.setDescription("Save for emergencies");
        goal1.setTargetAmount(BigDecimal.valueOf(10000.00));
        goal1.setCurrentAmount(BigDecimal.valueOf(2500.00));
        goal1.setTargetDate(LocalDate.now().plusYears(1));
        goal1.setUser(user1);

        Goal goal2 = new Goal();
        goal2.setName("Vacation Fund");
        goal2.setDescription("Save for summer vacation");
        goal2.setTargetAmount(BigDecimal.valueOf(5000.00));
        goal2.setCurrentAmount(BigDecimal.valueOf(1000.00));
        goal2.setTargetDate(LocalDate.now().plusMonths(6));
        goal2.setUser(user1);

        goalRepository.saveAll(Arrays.asList(goal1, goal2));
    }
}