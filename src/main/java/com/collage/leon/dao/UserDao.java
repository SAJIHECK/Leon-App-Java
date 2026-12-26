package com.collage.leon.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collage.leon.domain.MyUser;

public interface UserDao extends JpaRepository<MyUser, Integer> {
	Optional<MyUser> findByphoneno(String phoneno);

	Boolean existsByphoneno(String phoneno);
}
