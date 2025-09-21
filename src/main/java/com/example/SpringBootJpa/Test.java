package com.example.SpringBootJpa;
import com.example.SpringBootJpa.dao.UserRepository;
import com.example.SpringBootJpa.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class Test {
    public static void main(String[] args) {
        ApplicationContext context  =SpringApplication.run(Test.class, args);
       UserRepository userRepository=context.getBean(UserRepository.class);

       List<User> user= userRepository.findByName("Sneha");
        System.out.println(user);

        List<User> user1= userRepository.findByCity("Mumbai");
        System.out.println(user1);

        List<User> user2= userRepository.getAllUser();
        System.out.println(user2);

        List<User> user3= userRepository.getUserByName("Sneha");
        System.out.println(user3);

    }

}
