package com.api.firstAPI.service;

import com.api.firstAPI.repo.StudentData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentData studentData;

    public String getData()
    {
        return studentData.getStudentData();
    }


}
