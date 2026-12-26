package com.collage.leon.model;

import java.io.Serializable;

import com.collage.leon.enums.Role;
/*
 * Used for Authetication Response
 */
public class AuthenticationResponse implements Serializable {

    private static final long serialVersionUID = 1L;
	private final String jwt;
	private Role role;
	private Integer userId;

	public AuthenticationResponse(String jwt, Role role, Integer userId) {
		super();
		this.jwt = jwt;
		this.role = role;
		this.userId = userId;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getJwt() {
		return jwt;
	}
    
}
