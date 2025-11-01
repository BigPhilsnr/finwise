package com.finwise.service;

import com.finwise.model.Goal;
import com.finwise.model.User;
import com.finwise.repository.GoalRepository;
import com.finwise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Goal> findAll() {
        return goalRepository.findAll();
    }

    public Optional<Goal> findById(Long id) {
        return goalRepository.findById(id);
    }

    public List<Goal> findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return goalRepository.findByUser(user);
        }
        return List.of();
    }

    public List<Goal> findByUserUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return goalRepository.findByUser(user.get());
        }
        return List.of();
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public Goal findByIdAndUserUsername(Long id, String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            Optional<Goal> goal = goalRepository.findById(id);
            if (goal.isPresent() && goal.get().getUser().getId().equals(user.get().getId())) {
                return goal.get();
            }
        }
        return null;
    }

    public Goal saveGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    public Goal updateGoal(Long id, Goal goalDetails, String username) {
        Goal goal = findByIdAndUserUsername(id, username);
        if (goal != null) {
            goal.setName(goalDetails.getName());
            goal.setDescription(goalDetails.getDescription());
            goal.setTargetAmount(goalDetails.getTargetAmount());
            goal.setCurrentAmount(goalDetails.getCurrentAmount());
            goal.setTargetDate(goalDetails.getTargetDate());
            return goalRepository.save(goal);
        }
        return null;
    }

    public boolean deleteGoal(Long id, String username) {
        Goal goal = findByIdAndUserUsername(id, username);
        if (goal != null) {
            goalRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Goal save(Goal goal) {
        return goalRepository.save(goal);
    }

    public void deleteById(Long id) {
        goalRepository.deleteById(id);
    }
}