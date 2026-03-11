package com.shoutouthub.global.auth.controller;

import com.shoutouthub.global.auth.jwt.JwtTokenProvider;
import com.shoutouthub.global.auth.jwt.TokenResponse;
import com.shoutouthub.global.common.ApiResponse;
import com.shoutouthub.global.exception.BusinessException;
import com.shoutouthub.global.exception.ErrorCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Auth", description = "인증 API")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenProvider jwtTokenProvider;

    @Operation(summary = "토큰 갱신")
    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refresh(@RequestBody RefreshRequest request) {
        if (!jwtTokenProvider.validateToken(request.getRefreshToken())) {
            throw new BusinessException(ErrorCode.INVALID_TOKEN);
        }

        Long memberId = jwtTokenProvider.getMemberIdFromToken(request.getRefreshToken());
        String newAccessToken = jwtTokenProvider.createAccessToken(memberId);
        String newRefreshToken = jwtTokenProvider.createRefreshToken(memberId);

        return ApiResponse.ok(new TokenResponse(newAccessToken, newRefreshToken));
    }

    @Getter
    @NoArgsConstructor
    static class RefreshRequest {
        private String refreshToken;
    }
}
