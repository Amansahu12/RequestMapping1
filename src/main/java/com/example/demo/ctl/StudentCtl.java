package com.example.demo.ctl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.studentDto;
import com.example.demo.repo.UserRepo;
import com.example.demo.repo.userRepo2;

@RestController
@RequestMapping("/student")
public class StudentCtl {

	@Autowired
	UserRepo u;
	@Autowired
	userRepo2 u2;

// save method
	@PostMapping("/save")
	public String save(@RequestBody studentDto student) {
		u.save(student);
		return "data save";
	}

//	update method
	@PostMapping("/update")
	public String update(@RequestBody studentDto student) {
		u.save(student);
		return "data updated successful";
	}

//	update2 method
	@PostMapping("/updateStudent/{Sid}")
	public String updateStudent(@PathVariable int Sid, @RequestBody studentDto student) {
		studentDto s = u.findById(Sid).orElse(null);

		if (s == null) {
			return "Id not found";
		}

		s.setFname(student.getFname());
		s.setLname(student.getLname());
		s.setPhysics(student.getPhysics());
		s.setChemistry(student.getChemistry());
		s.setMaths(student.getMaths());
		u.save(s);
		return "updated successful";
	}

//	search method
	@GetMapping("/searchAll")
	public List<studentDto> searchAll(@RequestBody studentDto student) {

		List<studentDto> list = (List<studentDto>) u.findAll();
		return list;
	}
	@GetMapping("/searchByID/{Sid}")
	public Object searchById(@PathVariable int Sid) {
		studentDto student1 = u.findById(Sid).orElse(null);
		
	if (student1 == null) {
		return "id not found";
	}
		return student1 ;
	}
	@GetMapping("/delete/{Sid}")
	public String deleteUser(@PathVariable (name = "Sid") int Sid) {
		u.deleteById(Sid);
		return "delete user";
		
	}
	@PostMapping("/searchByFname")
	public List<studentDto> searchByFname(@RequestParam ("fn") String fName){
		List<studentDto> st = u2.findByFname(fName);
		return st;
	}
	@PostMapping("/searchByLname")
	public List<studentDto> searchByLname(@RequestParam("ln") String lname){
		List<studentDto> st2 = u2.findByLname(lname);
		return st2;
	}
	
	@PostMapping("/searchByPhysics")
	public List<studentDto> searchByPhysics(@RequestParam("phy") int physics){
		List<studentDto> st3 = u2.findByphysics(physics);
		return st3;
	}
	
	@PostMapping("/searchByMaths")
	public List<studentDto> searchByMaths(@RequestParam("Maths") int maths){
		List<studentDto> st3 = u2.findByMaths(maths);
		return st3;
	}
	
	@PostMapping("/searchByChemistry")
	public List<studentDto> searchByChemistry(@RequestParam("che") int chemistry){
		List<studentDto> st3 = u2.findByChemistry(chemistry);
		return st3;
	}
	
	@PostMapping("/searchBymathAndChemistry")
	public List<studentDto> searchBymathAndChemistry(@RequestParam("math") int math ,@RequestParam("chemistry") int chemistry){
		List<studentDto> st3 = u2.findByMathsAndChemistry(math, chemistry);
		return st3;
	}
	
	@PostMapping("/searchBymathOrChemistry")
	public List<studentDto> searchBymathOrChemistry(@RequestParam("math") int math ,@RequestParam("chemistry") int chemistry){
		List<studentDto> st3 = u2.findByMathsOrChemistry(math, chemistry);
		return st3;
	}
	
	@PostMapping("/existsByFname")
	public boolean existsByFname(@RequestParam (name ="fname") String Fname){
		boolean b = u2.existsByFname(Fname);
		return b;
	}
	
	@PostMapping("/findByFnameLike")
	public List<studentDto> findByfnameLike(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameLike(fname);
		return st3;
	}
	
	@PostMapping("/findByFnamestartsWith")
	public List<studentDto> findByFnamestartsWith(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameStartsWith(fname);
		return st3;
	}
	@PostMapping("/findByFnameEndsWith")
	public List<studentDto> findByFnameEndsWith(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameEndsWith(fname);
		return st3;
	}
	
	@PostMapping("/findByFnameContains")
	public List<studentDto> findByFnameContains(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameContains(fname);
		return st3;
	}

	@PostMapping("/findByFnameIgnoreCase")
	public List<studentDto> findByFnameIgnoreCase(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameIgnoreCase(fname);
		return st3;
	}
	
	@PostMapping("/findByPhysicsLessThan")
	public List<studentDto> findByPhysicsLessThan(@RequestParam("physics") int physics){
		List<studentDto> st3 = u2.findByPhysicsLessThan(physics);
		return st3;
	}
	
	@PostMapping("/findByPhysicsGreaterThan")
	public List<studentDto> findByPhysicsGreaterThan(@RequestParam("maths") int maths){
		List<studentDto> st3 = u2.findByPhysicsGreaterThan(maths);
		return st3;
	}
	
	@PostMapping("/findByFnameNot")
	public List<studentDto> findByFnameNot(@RequestParam("fname") String fname){
		List<studentDto> st3 = u2.findByFnameNot(fname);
		return st3;
	}
	
	@PostMapping("/findByFnameIn")
	public List<studentDto> findByFnameIn(@RequestParam("fname") List<String> fname){
		List<studentDto> st3 = u2.findByFnameIn(fname);
		return st3;
	}
	
	@PostMapping("/findByFnameNotIn")
	public List<studentDto> findByFnameNotIn(@RequestParam("fname") List<String> fname){
		List<studentDto> st3 = u2.findByFnameNotIn(fname);
		return st3;
	}
	
	@PostMapping("/countByfname")
	public long countByfname(@RequestParam("fname") String fname){
		long st3 = u2.countByfname(fname);
		return st3;
	}
	
	@PostMapping("/deleteByFname")
	public void deleteByFname(@RequestParam("fname") String fname){
		 u2.deleteByFname(fname);
//		return "";
	}
	
	@PostMapping("/getByFname")
	public List<studentDto> getByFname(@RequestParam("fname") String fname){
		List<studentDto> st4= u2.getByFname(fname);
		return st4;
	}
	
	@PostMapping("/findByFnameOrderByFnameAsc")
	public List<studentDto> findByFnameOrderByFnameAsc(@RequestParam("fname") String fname){
		List<studentDto> st4= u2.findByFnameOrderByFnameAsc(fname);
		return st4;
	}
	@PostMapping("/findByFnameOrderByfnameDesc")
	public List<studentDto> findByFnameOrderByfnameDesc(@RequestParam("fname") String fname){
		List<studentDto> st4= u2.findByFnameOrderByFnameDesc(fname);
		return st4;
	}
	
}
