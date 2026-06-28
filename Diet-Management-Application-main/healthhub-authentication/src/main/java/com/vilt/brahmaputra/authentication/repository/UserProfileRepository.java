package com.vilt.brahmaputra.authentication.repository;

import com.vilt.brahmaputra.authentication.entity.UserProfile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}