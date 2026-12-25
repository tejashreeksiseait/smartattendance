package com.example.smartattendance;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AttendanceController {
    private final StudentRepository repo;

    public AttendanceController(StudentRepository repo) { this.repo = repo; }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", repo.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam("name") String name) {
        repo.save(new Student(name));
        return "redirect:/";
    }

    @PostMapping("/mark")
    public String mark(@RequestParam("id") int id,
                       @RequestParam("present") boolean present) {
        Student s = repo.findById(id).orElseThrow();
        s.mark(present);
        repo.save(s);
        return "redirect:/";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}