package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Course;
import com.nit.exception.CourseNotFoundException;
import com.nit.exception.MentorNotFound;
import com.nit.repository.CourseRepository;

@Service
public class CourseService {

	@Autowired
	private CourseRepository repository;

	public Course addCourse(Course course) {
		return repository.save(course);
	}

	public List<Course> getCourseByMentorId(Long mentorId) throws MentorNotFound {

		if (repository.existsById(mentorId)) {
			return repository.findByMentorId(mentorId);
		}

		throw new MentorNotFound("Mentor is not Found With " + mentorId + "");

	}

	public List<Course> findAllCourse() {
		return repository.findAll();
	}

	public Course getCourseById(Long id) throws CourseNotFoundException {
		return repository.findById(id)
				.orElseThrow(() -> new CourseNotFoundException("This Course is not Found with This : " + id));
	}

	public Course updateCourse(Long id, Course course) throws CourseNotFoundException {

		if (repository.existsById(id)) {
			Course course2 = getCourseById(id);
			course2.setMentorId(course.getMentorId());
			course2.setTitle(course.getTitle());

			return repository.save(course2);

		}

		throw new CourseNotFoundException("This Course is not Found with This : " + id);
	}

	public String deleteCourse(Long id) throws CourseNotFoundException {
		if (repository.existsById(id)) {
			repository.deleteById(id);
			return "Course Deleted Successfully";
		} else {
			throw new CourseNotFoundException("This Course is not Found with This : " + id);
		}

	}

}
