package com.hackerearth.fullstack.backend.dto.response;

public class JwtResponse {
	private String token;
	private String type = "Bearer";
	private long id;
	private String username;
	private String emailId;

	public JwtResponse(String accessToken, long id, String username, String emailId) {
		this.token = accessToken;
		this.id = id;
		this.emailId = emailId;
		this.username = username;
	}

	public JwtResponse() {
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
}
