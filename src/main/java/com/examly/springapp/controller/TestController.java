package com.examly.springapp.controller;

import com.examly.springapp.entity.Team;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Project";
    }

    @GetMapping("/team")
    public List<Team> getTeam() {
        Team team = new Team(1L, "MI", 1000.0);
        return List.of(team);
    }
}
