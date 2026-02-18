package com.cookies.controller;

import java.util.List;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calc")
public class TestController {

    // Average + Cookies
    @GetMapping("/avg")
    public int avg(@RequestParam List<Integer> n, HttpServletResponse resp) {

        // Creating Cookies
        Cookie cookie = new Cookie("a", "10");
        Cookie cookie1 = new Cookie("b", "20");
        Cookie cookie2 = new Cookie("c", "30");
        Cookie cookie3 = new Cookie("d", "40");

        // Adding Cookies to response
        resp.addCookie(cookie);
        resp.addCookie(cookie1);
        resp.addCookie(cookie2);
        resp.addCookie(cookie3);

        // Calculating average
        int sum = 0;

        for (int i : n) {
            sum = sum + i;
        }

        return sum / n.size();
    }

    // Get Cookie value
    @GetMapping("/cookie")
    public String getCookie(@CookieValue String a) {
        return a;
    }
}