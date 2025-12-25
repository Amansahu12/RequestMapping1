package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Dto.User;
import com.example.demo.Dto.studentDto;

import jakarta.transaction.Transactional;

@Repository
public interface userRepo2 extends JpaRepository<studentDto, Integer> {

	/*
	 * findBy jo likha he usne main work kiya he vo predefine he or fname apan ne
	 * likha he (user define)
	 */

	List<studentDto> findByFname(String fname);
	List<studentDto> findByLname(String lname);
	List<studentDto> findByphysics(int physics);
	List<studentDto> findByChemistry(int chemistry);
	List<studentDto> findByMaths(int maths);
//	List<User> findByAmount(double amount);

	/*
	 * (And &&) or (or || ) wali querys banana he query banana he
	 */
	List<studentDto> findByMathsAndChemistry(int math, int chemistry);
	List<studentDto> findByMathsOrChemistry(int math, int chemistry);

//	List<User> findByFnameorLname(String fname, String lname);

	/*
	 * return true / false existby is used to check login or validation eski query
	 * check karna he
	 */
	
	boolean existsByFname(String fname);

//	 slect * from user where fnasme where like% fname %
	
	List<studentDto> findByFnameLike(String fname);
//
//	List<User> findByLnameLike(String lname);
//
	List<studentDto> findByFnameStartsWith(String fname);
//
	List<studentDto> findByFnameEndsWith(String fname);
	// hona chahiye
	
	List<studentDto> findByFnameContains(String fname); 
//jisko find karna he usko ignore karta he 
	
	List<studentDto> findByFnameIgnoreCase(String fname);

//	Relational
	
	List<studentDto> findByPhysicsLessThan(int physics);

	List<studentDto> findByPhysicsGreaterThan(int maths);
//
//	List<User> findByAgeLessThenEqual(int age);
//
//	List<User> findByAgeGreaterThenEqual(int age);
//	
	List<studentDto> findByFnameNot(String fname);
//	
	List<studentDto> findByFnameIn(List<String> fname);
//	
	List<studentDto> findByFnameNotIn(List<String> fname);
//
//	List<User> findByFnameIsNull(String fname);
//	
//	List<User> findByFnameIsNotNull(String fname);
	
	long countByfname(String fname);
	
//	deleteBy
	@Transactional
	void deleteByFname(String fname);
	
	List<studentDto> getByFname(String fname);
	
	List<studentDto> findByFnameOrderByFnameAsc(String fname);
	
	List<studentDto> findByFnameOrderByFnameDesc(String fname);
	
	
	
	
	
	
	
	
	
	
}
