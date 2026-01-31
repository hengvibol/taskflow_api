package com.chetraseng.taskflow_api.repositories;

import com.chetraseng.taskflow_api.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel,Long> {
    Boolean existsByEmail(String username);

    Optional<UserModel> findByEmail(String email);
}
