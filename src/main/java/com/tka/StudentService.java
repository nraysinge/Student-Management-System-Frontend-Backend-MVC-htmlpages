package com.tka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

	@Autowired
	StudentDao studentDao;
	
	public boolean addStudent(Student student) {
		Student saveStd = studentDao.save(student);
		if(saveStd != null)
			return true;
		return false;
	}
	
}
