package com.finwise.controller;

import com.finwise.model.Portfolio;
import com.finwise.service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @GetMapping
    public ResponseEntity<List<Portfolio>> getPortfolios(Authentication authentication) {
        String username = authentication.getName();
        List<Portfolio> portfolios = portfolioService.findByUserUsername(username);
        return ResponseEntity.ok(portfolios);
    }

    @PostMapping
    public ResponseEntity<Portfolio> createPortfolio(@RequestBody Portfolio portfolio, Authentication authentication) {
        String username = authentication.getName();
        portfolio.setUser(portfolioService.findUserByUsername(username));
        Portfolio savedPortfolio = portfolioService.savePortfolio(portfolio);
        return ResponseEntity.ok(savedPortfolio);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Portfolio> getPortfolio(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        Portfolio portfolio = portfolioService.findByIdAndUserUsername(id, username);
        if (portfolio != null) {
            return ResponseEntity.ok(portfolio);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Portfolio> updatePortfolio(@PathVariable Long id, @RequestBody Portfolio portfolioDetails, Authentication authentication) {
        String username = authentication.getName();
        Portfolio updatedPortfolio = portfolioService.updatePortfolio(id, portfolioDetails, username);
        if (updatedPortfolio != null) {
            return ResponseEntity.ok(updatedPortfolio);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePortfolio(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        boolean deleted = portfolioService.deletePortfolio(id, username);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}