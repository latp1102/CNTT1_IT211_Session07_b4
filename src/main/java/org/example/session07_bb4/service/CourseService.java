package org.example.session07_bb4.service;

import org.example.session07_bb4.Exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    public String getCourseById(Long id) {
        if (id == null) {
            throw new ResourceNotFoundException("ko tìm thấy khóa học");
        }
        return "dữ liệu khóa học";
    }
}
