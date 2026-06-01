package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Course;
import com.nit.exception.CourseNotFoundException;
import com.nit.exception.MentorNotFound;
import com.nit.service.CourseService;

 


@RestController
@RequestMapping("/course")
public class CourseController {
	
	@Autowired
	private CourseService service;
	
	@PostMapping("/add")
	public ResponseEntity<Course> addCourse(@RequestBody Course course){
		Course course2 = service.addCourse(course);
		return new ResponseEntity<Course>(course2,HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Course>> getAllCourse(){
		
		List<Course> allCourse = service.findAllCourse();
		if(allCourse.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return new ResponseEntity<List<Course>>(allCourse, HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) throws CourseNotFoundException{
		Course updateCourse = service.updateCourse(id, course);
		return  ResponseEntity.ok(updateCourse);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Course> getMethodName(@PathVariable Long id) throws CourseNotFoundException {
		return  ResponseEntity.ok(service.getCourseById(id));
	}
	
	
	@GetMapping("/findByMentorId/{mentorId}")
	public ResponseEntity<List<Course>> findByMentorId(@PathVariable Long mentorId) throws MentorNotFound {
		
		return ResponseEntity.ok(service.getCourseByMentorId(mentorId));
	 
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteCoruseById(@PathVariable Long id) throws CourseNotFoundException{
		
		return ResponseEntity.ok(service.deleteCourse(id));
	}
	

}
