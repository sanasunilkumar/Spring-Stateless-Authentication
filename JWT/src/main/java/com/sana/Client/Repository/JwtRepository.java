package com.sana.Client.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sana.Client.Entities.diaryusers;

public interface JwtRepository extends JpaRepository<diaryusers,Integer> {

	public diaryusers findByUsername(String username);
}
