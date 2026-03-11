package com.shoutouthub.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // Common
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "잘못된 입력값입니다."),
    ENTITY_NOT_FOUND(HttpStatus.NOT_FOUND, "대상을 찾을 수 없습니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "접근 권한이 없습니다."),

    // Auth
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "유효하지 않은 토큰입니다."),
    EXPIRED_TOKEN(HttpStatus.UNAUTHORIZED, "만료된 토큰입니다."),
    UNSUPPORTED_OAUTH_PROVIDER(HttpStatus.BAD_REQUEST, "지원하지 않는 소셜 로그인 제공자입니다."),

    // Member
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."),
    ROLE_ALREADY_ASSIGNED(HttpStatus.BAD_REQUEST, "이미 역할이 지정된 회원입니다."),
    ROLE_NOT_ASSIGNED(HttpStatus.BAD_REQUEST, "역할이 아직 지정되지 않은 회원입니다."),

    // Brand
    BRAND_PROFILE_NOT_FOUND(HttpStatus.NOT_FOUND, "브랜드 프로필을 찾을 수 없습니다."),

    // Influencer
    INFLUENCER_PROFILE_NOT_FOUND(HttpStatus.NOT_FOUND, "인플루언서 프로필을 찾을 수 없습니다."),

    // Campaign
    CAMPAIGN_NOT_FOUND(HttpStatus.NOT_FOUND, "캠페인을 찾을 수 없습니다."),
    CAMPAIGN_NOT_RECRUITING(HttpStatus.BAD_REQUEST, "모집 중인 캠페인이 아닙니다."),
    CAMPAIGN_OWNER_MISMATCH(HttpStatus.FORBIDDEN, "캠페인 소유자만 수정할 수 있습니다."),

    // Application
    APPLICATION_NOT_FOUND(HttpStatus.NOT_FOUND, "신청 내역을 찾을 수 없습니다."),
    ALREADY_APPLIED(HttpStatus.BAD_REQUEST, "이미 신청한 캠페인입니다."),
    APPLICATION_NOT_PENDING(HttpStatus.BAD_REQUEST, "대기 중인 신청만 처리할 수 있습니다.");

    private final HttpStatus status;
    private final String message;

    ErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
}
