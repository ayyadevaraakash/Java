package com.tcs.JwtService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tcs.JwtService.entity.UserMaster;
import com.tcs.JwtService.repository.UserMasterRepository;

@Service
public class UserMasterService implements UserDetailsService {

	@Autowired
	private UserMasterRepository userMasterRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userMasterRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
	}

	public UserMaster save(UserMaster userMaster) {
		return userMasterRepository.save(userMaster);
	}

}
