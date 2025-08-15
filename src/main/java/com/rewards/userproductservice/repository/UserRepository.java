package com.rewards.userproductservice.repository;

import com.rewards.userproductservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
