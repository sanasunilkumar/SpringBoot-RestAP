package com.sana.sunil.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sana.sunil.UserService.UserServiceClas;
import com.sana.sunil.entites.user;

@RestController
public class HomeController {

	@Autowired
	private UserServiceClas us;
	public UserServiceClas getUs() {
		return us;
	}
	public void setUs(UserServiceClas us) {
		this.us = us;
	}
	@GetMapping("/user")
	public List<user> findallusers()
	{
		List<user> u=us.findbyall();
		return u;
	}
	
	@PostMapping("/user")
	public user insertuser(@RequestBody user u)
	{
		user uu=us.insertser(u);
		return uu;
	}
	
	@GetMapping("/user/{id}")
	public user getoneuser(@PathVariable("id") int id)
	{
		user u=us.findById(id);
		return u;
	}
	
	@DeleteMapping("/user/{id}")
	public void deleteuserdata(@PathVariable("id") int id)
	{
		user u=us.findById(id);
		us.deleteuser(u);
	}
	
	@PutMapping("/user")
	public user updatedatauser(@RequestBody user u)
	{
		user ua=us.updateuser(u);
		return ua;
	}
	
	@PatchMapping("/user/{id}")
	public user updatepartialluser(@PathVariable("id") int id,@RequestBody user  u)
	{
		user aa=us.findById(id);
		String username=u.getUsername();
		String password=u.getPassword();
		if(username!=null && username.length()>0)
		{
			aa.setUsername(username);
		}
		if(password!=null && password.length()>0)
		{
			aa.setPassword(password);
		}
		user bb=us.updateuser(aa);
		return bb;
	}
}
