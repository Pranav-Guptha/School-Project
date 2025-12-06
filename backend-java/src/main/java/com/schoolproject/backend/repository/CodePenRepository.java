package com.schoolproject.backend.repository;

import com.schoolproject.backend.entity.CodePen;
import com.schoolproject.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CodePenRepository extends JpaRepository<CodePen, Long> {
    Optional<CodePen> findByUser(User user);
}
