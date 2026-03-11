package com.shoutouthub.domain.brand.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class BrandProfileRequest {

    @NotBlank(message = "회사명을 입력해주세요.")
    private String companyName;

    private String businessNumber;
    private String description;
    private String websiteUrl;
    private String contactPhone;
}
