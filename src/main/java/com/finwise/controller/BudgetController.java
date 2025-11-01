package com.finwise.controller;

import com.finwise.model.Budget;
import com.finwise.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @GetMapping
    public ResponseEntity<List<Budget>> getBudgets(Authentication authentication) {
        String username = authentication.getName();
        List<Budget> budgets = budgetService.findByUserUsername(username);
        return ResponseEntity.ok(budgets);
    }

    @PostMapping
    public ResponseEntity<Budget> createBudget(@RequestBody Budget budget, Authentication authentication) {
        String username = authentication.getName();
        budget.setUser(budgetService.findUserByUsername(username));
        Budget savedBudget = budgetService.saveBudget(budget);
        return ResponseEntity.ok(savedBudget);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Budget> getBudget(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        Budget budget = budgetService.findByIdAndUserUsername(id, username);
        if (budget != null) {
            return ResponseEntity.ok(budget);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Budget> updateBudget(@PathVariable Long id, @RequestBody Budget budgetDetails, Authentication authentication) {
        String username = authentication.getName();
        Budget updatedBudget = budgetService.updateBudget(id, budgetDetails, username);
        if (updatedBudget != null) {
            return ResponseEntity.ok(updatedBudget);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBudget(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        boolean deleted = budgetService.deleteBudget(id, username);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}