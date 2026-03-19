package com.fsjd.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailModel {

    private String to;

    private String cc;

    private String bcc;

    private String subject;

    private String body;

    private String attachment;


}
