package com.example.SpringBootJpa;

import com.example.SpringBootJpa.dao.UserRepository;
import com.example.SpringBootJpa.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringBootJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootJpaApplication.class, args);

		UserRepository userRepository = context.getBean(UserRepository.class);

		//For sing user save
/*		User user = new User();
		user.setName("Nikita");
		user.setCity("Pune");
		user.setStatus("Java Developer");

		User user1 = userRepository.save(user);
		System.out.println(user1);*/

		//for multiple user save

		/*User u1 = new User();
		u1.setName("Ruchita");
		u1.setCity("Mumbai");
		u1.setStatus("Python");

		User u2 = new User();
		u2.setName("Sneha");
		u2.setCity("Kolkata");
		u2.setStatus("Civil");

		List<User> list = List.of(u1,u2);

		Iterable<User> itr =userRepository.saveAll(list);
		itr.forEach(e-> System.out.println(e));
*/

		// get record
	/*	Optional<User>optional= userRepository.findById(1);
		System.out.println(optional);
		//or
		Iterable<User> itrt = userRepository.findAll();
		itrt.forEach(e-> System.out.println(e));*/


		// update

		/*Optional<User> us = userRepository.findById(1);
		User user =us.get();
		user.setCity("Delhi");
		User up = userRepository.save(user);
		System.out.println(up);*/

		//Delete

		Optional<User> ud = userRepository.findById(1);
		userRepository.delete(ud.get());

	}

}
