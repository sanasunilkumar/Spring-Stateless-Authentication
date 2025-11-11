package com.sana.Client.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sana.Client.Entities.diaryusers;
import com.sana.Client.JwtApplication;
import com.sana.Client.Model.GenerateToken;
import com.sana.Client.Model.loginmodel;
import com.sana.Client.Services.JwtServiceClass;

@RestController
public class HomeController
{
	@Autowired
	private JwtServiceClass sr;
	@GetMapping("/users")
	public List<diaryusers> getall(@RequestParam("token") String token)
	{
		boolean valid=false;
		GenerateToken got=new GenerateToken();
		valid=got.isValid(token);
		if(valid==true)
		{
			return sr.findall();
		}
		else
		{
			return null;
		}
	}
	
	@GetMapping("/users/{id}")
	public diaryusers getbyid(@PathVariable("id") int id)
	{
		return sr.findByUser(id);
	}
	
	@DeleteMapping("/users/{id}")
	public void delete(@PathVariable("id") int id)
	{
		diaryusers ab=sr.findByUser(id);
		sr.deleteuser(ab);
	}
	
	@PostMapping("/users")
	public diaryusers insertuser(@RequestBody diaryusers u)
	{
		diaryusers ab=sr.insertuser(u);
		return ab;
		
	}
	
	@PostMapping("/login")
	public String GT(loginmodel lm)
	{
		String Token="";
		GenerateToken got=new GenerateToken();
		Token=got.Token(lm);
		return Token;
	}
}
