package vn.codegym.demojpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import vn.codegym.demojpa.model.Teacher;
import vn.codegym.demojpa.repository.StudentRepository;
import vn.codegym.demojpa.repository.TeacherRepository;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherRepository.findAll());
        return "teachers/list";
    }
}
