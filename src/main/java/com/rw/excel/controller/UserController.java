package com.rw.excel.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rw.excel.UserFileReaderService;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserFileReaderService fileReader;

    @GetMapping("/all-rows")
    public List<String[]> getAllRows() {
        return fileReader.readAllRows();
    }
    
}
