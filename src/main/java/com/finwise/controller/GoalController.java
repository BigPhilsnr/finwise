package com.finwise.controller;

import com.finwise.model.Goal;
import com.finwise.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    @Autowired
    private GoalService goalService;

    @GetMapping
    public ResponseEntity<List<Goal>> getGoals(Authentication authentication) {
        String username = authentication.getName();
        List<Goal> goals = goalService.findByUserUsername(username);
        return ResponseEntity.ok(goals);
    }

    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody Goal goal, Authentication authentication) {
        String username = authentication.getName();
        goal.setUser(goalService.findUserByUsername(username));
        Goal savedGoal = goalService.saveGoal(goal);
        return ResponseEntity.ok(savedGoal);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goal> getGoal(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        Goal goal = goalService.findByIdAndUserUsername(id, username);
        if (goal != null) {
            return ResponseEntity.ok(goal);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Goal> updateGoal(@PathVariable Long id, @RequestBody Goal goalDetails, Authentication authentication) {
        String username = authentication.getName();
        Goal updatedGoal = goalService.updateGoal(id, goalDetails, username);
        if (updatedGoal != null) {
            return ResponseEntity.ok(updatedGoal);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        boolean deleted = goalService.deleteGoal(id, username);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}