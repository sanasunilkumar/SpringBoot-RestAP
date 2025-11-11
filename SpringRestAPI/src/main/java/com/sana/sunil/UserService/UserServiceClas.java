package com.sana.sunil.UserService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.sana.sunil.UserRepos.UserRepoInterface;
import com.sana.sunil.entites.user;

@Service
@Component
public class UserServiceClas implements UserSerInterface {

	@Autowired
	private UserRepoInterface ur;
	public UserRepoInterface getUr() {
		return ur;
	}

	public void setUr(UserRepoInterface ur) {
		this.ur = ur;
	}

	@Override
	public user insertser(user us) {
		// TODO Auto-generated method stub
		user u=ur.save(us);
		return u;
	}

	@Override
	public user updateuser(user us) {
		// TODO Auto-generated method stub
		user u=ur.save(us);
		return u;
	}

	@Override
	public void deleteuser(user us) {
		// TODO Auto-generated method stub
		ur.delete(us);

	}

	@Override
	public user findById(int id) {
		// TODO Auto-generated method stub
		user u=ur.findById(id).get();
		return u;
	}

	@Override
	public List<user> findbyall() {
		// TODO Auto-generated method stub
		List<user> u=ur.findAll();
		return u;
	}

	@Override
	public user findbyusername(String username) {
		// TODO Auto-generated method stub
		user u=ur.findByusername(username);
		return u;
	}

}
