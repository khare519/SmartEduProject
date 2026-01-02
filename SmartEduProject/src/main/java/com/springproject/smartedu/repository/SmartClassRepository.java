package com.springproject.smartedu.repository;

import com.springproject.smartedu.model.SmartClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmartClassRepository extends JpaRepository<SmartClass, Integer> {

}
