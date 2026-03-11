package com.shoutouthub.domain.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ApplicationCreateRequest {

    @NotBlank(message = "신청 메시지를 입력해주세요.")
    private String message;
}
