package com.example.lms.common.repository;

import com.example.lms.common.model.Profile;
import com.example.lms.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUser(User user);
}


