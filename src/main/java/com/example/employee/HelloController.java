package com.example.employee;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HelloController {

    @GetMapping("/hello")
    public String hello(Model model) {
        List<String> names = new ArrayList<>();
        names.add("田中太郎");
        names.add("佐藤花子");
        names.add("鈴木一郎");



        model.addAttribute("names", names);
        


        return "hello";
    }
}

