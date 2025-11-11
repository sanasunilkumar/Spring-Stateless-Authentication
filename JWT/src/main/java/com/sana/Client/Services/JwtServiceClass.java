package com.sana.Client.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sana.Client.Entities.diaryusers;
import com.sana.Client.Repository.JwtRepository;

@Service
public class JwtServiceClass implements JwtServiceInterface {

	@Autowired
	private JwtRepository re;
	@Override
	public diaryusers insertuser(diaryusers us) {
		// TODO Auto-generated method stub
		return re.save(us);
	}

	@Override
	public void deleteuser(diaryusers us) {
		// TODO Auto-generated method stub
		re.delete(us);
		
	}

	@Override
	public diaryusers updateuser(diaryusers us) {
		// TODO Auto-generated method stub
		return re.save(us);
	}

	@Override
	public diaryusers findByUser(int id) {
		// TODO Auto-generated method stub
		return re.findById(id).get();
	}

	@Override
	public diaryusers findByUsername(String name) {
		// TODO Auto-generated method stub
		return re.findByUsername(name);
	}

	@Override
	public List<diaryusers> findall() {
		// TODO Auto-generated method stub
		List<diaryusers> as=re.findAll();
		return as;
	}


}
