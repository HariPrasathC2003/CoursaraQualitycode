package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer>{
	@Query("select c from User c where c.UserName=?1")
	User getUserName(String username);
 
}