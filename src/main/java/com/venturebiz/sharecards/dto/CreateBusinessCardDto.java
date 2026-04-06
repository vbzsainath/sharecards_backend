package com.venturebiz.sharecards.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateBusinessCardDto {

    private String designation;
    private String address;
    private String companyName;
    private String businessDescription;
    private String keywords;

    private Long businessCategoryId;
    private Long subBusinessCategoryId;

    private String companyWebsite;
    private String whatsApp;
    private String linkedIn;
    private String instagram;
    private String facebook;
    private String youTube;
    private String twitter;

    private String templateName;
    private String templateId;
}