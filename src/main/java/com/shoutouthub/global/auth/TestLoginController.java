package com.shoutouthub.global.auth;

import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.repository.MemberRepository;
import com.shoutouthub.global.auth.jwt.JwtTokenProvider;
import com.shoutouthub.global.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Profile("local")
@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestLoginController {

    private final MemberRepository memberRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, String>>> testLogin(@RequestBody Map<String, Long> request) {
        Long memberId = request.get("memberId");
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found: " + memberId));

        String accessToken = jwtTokenProvider.createAccessToken(member.getId());
        String refreshToken = jwtTokenProvider.createRefreshToken(member.getId());

        return ResponseEntity.ok(ApiResponse.ok(Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken,
                "nickname", member.getNickname(),
                "role", member.getRole() != null ? member.getRole().name() : "NONE"
        )));
    }
}
