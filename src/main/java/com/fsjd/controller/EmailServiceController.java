package com.fsjd.controller;

import com.fsjd.model.EmailModel;
import com.fsjd.service.IEmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class EmailServiceController {

    private final IEmailService iEmailService;

    @PostMapping("/send")
    ResponseEntity<?> SendMail(@RequestBody EmailModel  emailModel){
        iEmailService.sendEmail(emailModel);
        return ResponseEntity.ok(HttpStatus.OK);
    }
}
