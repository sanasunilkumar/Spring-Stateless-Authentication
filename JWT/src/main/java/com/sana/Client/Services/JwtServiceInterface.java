package com.sana.Client.Services;

import java.util.List;

import com.sana.Client.Entities.diaryusers;

public interface JwtServiceInterface {

	
	public diaryusers insertuser(diaryusers us);
	public void deleteuser(diaryusers us);
	public diaryusers updateuser(diaryusers us);
	public diaryusers findByUser(int id);
	public diaryusers findByUsername(String name);
	public List<diaryusers> findall();
	
}
