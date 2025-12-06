package com.schoolproject.backend.repository;

import com.schoolproject.backend.entity.Code;
import com.schoolproject.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {
    List<Code> findByUser(User user);

    List<Code> findByUserAndLanguage(User user, String language);
}
