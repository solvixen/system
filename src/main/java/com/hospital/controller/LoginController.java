package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.service.UserService;
import com.hospital.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public JsonResult login(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("currentUser", user);
            return JsonResult.success("登录成功", "/" + user.getRole() + "/dashboard");
        }
        return JsonResult.error("用户名或密码错误");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}