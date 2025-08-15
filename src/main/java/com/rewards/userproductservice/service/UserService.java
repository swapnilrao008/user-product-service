package com.rewards.userproductservice.service;

import com.rewards.userproductservice.entity.User;
import com.rewards.userproductservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    public User getUserById(long id)
    {
        return userRepository.findById(id).orElse(null);
    }
    public User createUser(User user1)
    {
        return userRepository.save(user1);
    }
}
