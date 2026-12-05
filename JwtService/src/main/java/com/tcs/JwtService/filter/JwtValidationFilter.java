package com.tcs.JwtService.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.tcs.JwtService.dto.JwtAuthenticationToken;

public class JwtValidationFilter extends OncePerRequestFilter {

	private AuthenticationManager authenticationManager;

	public JwtValidationFilter(AuthenticationManager authenticationManager) {
		this.authenticationManager = authenticationManager;
	}

	public String extractJwt(String bearerToken) {
		if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7);
		}
		return null;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String token = extractJwt(request.getHeader("Authorization"));
		if (token != null) {
			JwtAuthenticationToken jwtToken = new JwtAuthenticationToken(token);
			Authentication authResult = authenticationManager.authenticate(jwtToken);
			if (authResult.isAuthenticated()) {
				SecurityContextHolder.getContext().setAuthentication(authResult);
			}
		}
		filterChain.doFilter(request, response);
	}

}