package com.sana.sunil.UserRepos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sana.sunil.entites.user;

@Repository
public interface UserRepoInterface extends JpaRepository<user,Integer> {

	public user findByusername(String username);
}
