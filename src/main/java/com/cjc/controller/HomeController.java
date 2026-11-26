package com.cjc.controller;
import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import com.cjc.model.Student;
import com.cjc.service.StudentService;
@Controller
public class HomeController {
    StudentService si;
    // Constructor Dependency Injection
    public HomeController(StudentService si) {
        this.si = si;
    }
    @RequestMapping("/")
    public String homePage() {
        return "home";
    }
    @RequestMapping("/login")
    public String loginPage() {
        return "login";
    }
    @RequestMapping("/register")
    public String registerPage() {
        return "register";
    }
    @RequestMapping("/save")
    public String save(@ModelAttribute Student s) {
        System.out.println("In controller : " + s.getName());
        si.saveData(s);
        return "login";
    }
    @RequestMapping("/loginsuccess")
    public String loginSuccess(Model m) {
        List<Student> list = si.getAllData();
        if (list == null) {
            list = new ArrayList<>();
        }
        list.forEach(s -> System.out.println(s.getName()));
        m.addAttribute("data", list);
        return "loginsuccess";
    }
}