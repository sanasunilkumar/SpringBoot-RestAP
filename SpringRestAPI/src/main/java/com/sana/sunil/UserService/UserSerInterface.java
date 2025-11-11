package com.sana.sunil.UserService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sana.sunil.entites.user;

@Service
public interface UserSerInterface {

	public user insertser(user us);
	public user updateuser(user us);
	public void deleteuser(user us);
	public user findById(int id);
	public List<user> findbyall();
	public user findbyusername(String username);
}
