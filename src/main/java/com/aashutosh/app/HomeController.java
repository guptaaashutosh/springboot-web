package com.aashutosh.app;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
        System.out.println("home controller method.");
        return "index"; // or "index.jsp"
    }

    @RequestMapping("/alien")
    public String alien(){
        return "alien_view"; // or "index.jsp"
    }

//    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session){
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));
//        int result = num1 + num2;
//        System.out.println("in add");
//        session.setAttribute("result", result);
//        return "result.jsp";
//    }

    // getting data from request params directly
//    @RequestMapping("add")
//    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model){
//        int result = num1 + num2;
//        System.out.println("in add");
//        model.addAttribute("result", result);
//        return "result"; // or "result.jsp"
//    }

    // using ModelAndView
//    @RequestMapping("add")
//    public ModelAndView add(@RequestParam("num1") int num1, int num2, ModelAndView mv){
//        int result = num1 + num2;
//        System.out.println("in add");
//        mv.addObject("result", result);
//        mv.setViewName("result");
//        return mv;
//    }

    // using ModelAttribute
    @ModelAttribute("course")
    public String courseName(){
        return "Java";
    }
    @RequestMapping("addAlien")
    public String addAlien(@ModelAttribute("alien1") Alien alien){
        return "alien";
    }


}
