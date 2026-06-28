
package com.vilt.brahmaputra.authentication.service;

import com.vilt.brahmaputra.authentication.dto.UserProfileDto;
import com.vilt.brahmaputra.authentication.entity.User;
import com.vilt.brahmaputra.authentication.entity.UserProfile;
import com.vilt.brahmaputra.authentication.repository.UserProfileRepository;
import com.vilt.brahmaputra.authentication.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;

    @Autowired
    public UserService(UserRepository userRepository, UserProfileRepository userProfileRepository) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
    }

    public List<UserProfileDto> getAllUsersWithProfiles() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::mapUserToProfileDto)
                .collect(Collectors.toList());
    }

    public UserProfileDto getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + email));

        if (user.getUserProfile() == null) {
            return new UserProfileDto();
        }

        return mapUserProfileToDto(user.getUserProfile());
    }

    @Transactional
    public UserProfileDto updateUserProfile(String email, UserProfileDto profileDto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + email));

        UserProfile profile = user.getUserProfile();
        if (profile == null) {
            profile = new UserProfile();
            profile.setUser(user);
        }

      
        if (profileDto.getAge() != null) {
            profile.setAge(profileDto.getAge());
        }
        if (profileDto.getHeight_cm() != null) {
            profile.setHeight_cm(profileDto.getHeight_cm());
        }
        if (profileDto.getWeight_kg() != null) {
            profile.setWeight_kg(profileDto.getWeight_kg());
        }
        if (profileDto.getBlood_type() != null) {
            profile.setBlood_type(profileDto.getBlood_type());
        }
        if (profileDto.getHealth_goals_text() != null) {
            profile.setHealth_goals_text(profileDto.getHealth_goals_text());
        }

       
        user.setUserProfile(profile);
        User savedUser = userRepository.save(user);

        return mapUserProfileToDto(savedUser.getUserProfile());
    }

   
    public Long getUserIdByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
        return user.getId();
    }

    private UserProfileDto mapUserProfileToDto(UserProfile userProfile) {
        if (userProfile == null) {
            return new UserProfileDto();
        }
        UserProfileDto dto = new UserProfileDto();
        dto.setId(userProfile.getId());
        dto.setAge(userProfile.getAge());
        dto.setHeight_cm(userProfile.getHeight_cm());
        dto.setWeight_kg(userProfile.getWeight_kg());
        dto.setBlood_type(userProfile.getBlood_type());
        dto.setHealth_goals_text(userProfile.getHealth_goals_text());
        return dto;
    }

    private UserProfileDto mapUserToProfileDto(User user) {
        UserProfileDto dto = new UserProfileDto();
        dto.setId(user.getId()); 
        dto.setHealth_goals_text(user.getUserProfile() != null ? user.getUserProfile().getHealth_goals_text() : "N/A");
      
        return dto;
    }
}
