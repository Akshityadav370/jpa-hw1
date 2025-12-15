package com.learn_jpa.homework1.controller;

import com.learn_jpa.homework1.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/author")
public class AuthController {

    private final AuthorService authorService;
}
