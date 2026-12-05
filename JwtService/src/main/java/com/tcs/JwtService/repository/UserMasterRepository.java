package com.tcs.JwtService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.JwtService.entity.UserMaster;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMaster, Long> {
	Optional<UserMaster> findByUsername(String username);
}
