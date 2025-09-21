package com.example.SpringBootJpa.dao;

import com.example.SpringBootJpa.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Integer> {

    public List<User> findByName(String name);

    public List<User> findByCity(String city);

    // jpql
    @Query("select u from User u")
    public List<User> getAllUser();

    @Query("select u from User u where u.name =:n")
    public List<User> getUserByName(@Param("n") String name);

    @Query(value = "select * from user", nativeQuery = true)
    public List<User> getUser();


}
