package com.colegio.bff.services;

import com.colegio.bff.client.AuthClient;
import com.colegio.bff.dto.AuthResponse;
import com.colegio.bff.dto.LoginRequest;
import com.colegio.bff.dto.RegisterRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	private final AuthClient authClient;

	public AuthService(AuthClient authClient) {
		this.authClient = authClient;
	}

	public AuthResponse login(LoginRequest request) {
		return authClient.login(request);
	}

	public AuthResponse register(RegisterRequest request) {
		return authClient.register(request);
	}
}
