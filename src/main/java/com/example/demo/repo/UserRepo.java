package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Dto.User;
import com.example.demo.Dto.studentDto;
@Repository
public interface UserRepo extends CrudRepository<studentDto, Integer>{

//	void save(studentDto student);

}
