package com.xaw.controller;

import com.xaw.service.ProjectService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class ConsumerController {

    @Resource
    private ProjectService projectService;

    @GetMapping("/consumer/{name}")
    public String consumer(@PathVariable String name) {
        return projectService.findProject(name);
    }
}
