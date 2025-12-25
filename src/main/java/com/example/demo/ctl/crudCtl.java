package com.example.demo.ctl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.User;
import com.example.demo.repo.UserRepo;
import com.example.demo.repo.userRepo2;

@RestController
@RequestMapping("/user")
public class crudCtl {

	@Autowired
	UserRepo u;
	@Autowired
	userRepo2 u2;

//	@PostMapping("/save")
//	public String saveUser(@RequestBody User user) {
//		u.save(user);
//		return "User data save";
//	}
//
//	@PostMapping("/update")
//	public String updateUser(@RequestBody User user) {
//		u.save(user);
//		return "User data updated";
//	}
//
//	@GetMapping(value = "/searchById/{id}")
//	public Optional<User> searchById(@PathVariable(name = "id") Long id) {
//		Optional<User> user1 = u.findById(id);
//		return user1;
//	}
//
//	@GetMapping(value = "/searchAll")
//	public List<User> searchAll(@RequestBody User user) {
//		List<User> list = (List<User>) u.findAll();
//		return list;
//	}
//
//	@PostMapping(value = "/searchByfname")
//	public List<User> SearchByfname(@RequestParam("fname") String fname) {
//		List<User> user = (List<User>) u2.findByFname(fname);
//		return user;
//	}
//
//	@PostMapping(value = "/searchBylname")
//	public List<User> SearchBylname(@RequestParam("lname") String lname) {
//		List<User> user1 = u2.findByLname(lname);
//		return user1;
//	}
	
//	public List<User> findByfnameLike(@RequestBody User user){
//		List<User> user = u2.findByfnameLike();
//	}

//	@PostMapping(value ="/existByfname")
//	public boolean existsByFname(@RequestParam("fname") String fn) {
//		boolean res = u2.existsByFname(fn);
//		return res;
//		
//	}

//	@GetMapping(value = "/searchAll")
//	public List<User> searchAll() {
//
//	    List<User> list = new ArrayList<>();
//
//	    u.findAll().forEach(list::add);
//
//	    return list;
//	}

//	@GetMapping(value = "/delete/{id}")
//	public String deleteUser(@PathVariable(name = "id") Long id) {
//		u.deleteById(id);
//		return "delete user";
//
//	}

}
