package com.app.quizsystem.service;

import com.app.quizsystem.dto.UserDTO;
import com.app.quizsystem.model.NinjaRank;
import com.app.quizsystem.model.User;
import com.app.quizsystem.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Directory: backend/src/main/java/com/app/quizsystem/service/
 * Defines: UserService — profile lookup, Chakra Ryo (XP) awards, and non-regressing ninja rank promotions.
 * Calls: repository/UserRepository, model/{User, NinjaRank}, dto/UserDTO.
 * Called by: controller/AuthController, service/SubmissionService.
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public UserDTO getCurrentUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        return UserDTO.fromEntity(user);
    }

    @Transactional(readOnly = true)
    public UserDTO getCurrentUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User '" + username + "' not found."));
        return UserDTO.fromEntity(user);
    }

    @Transactional
    public void awardChakraRyo(UUID userId, int ryoEarned) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setXp(user.getXp() + ryoEarned);
            userRepository.save(user);
        });
    }

    @Transactional
    public void updateNinjaRank(UUID userId, String rank) {
        userRepository.findById(userId).ifPresent(user -> {
            try {
                NinjaRank current = user.getRank() != null ? NinjaRank.valueOf(user.getRank()) : NinjaRank.D;
                NinjaRank earned = NinjaRank.valueOf(rank);
                if (earned.ordinal() > current.ordinal()) {
                    user.setRank(earned.name());
                    userRepository.save(user);
                }
            } catch (IllegalArgumentException ignored) {
                // Ignore unknown rank strings to avoid corrupting user profile
            }
        });
    }
}
