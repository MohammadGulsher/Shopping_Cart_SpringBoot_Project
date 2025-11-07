package com.example.ecom.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecom.Dto.User;

import jakarta.persistence.criteria.CriteriaBuilder.In;

public interface UserRepository extends JpaRepository<User, Integer>{

	public User findByEmail(String email);
}
