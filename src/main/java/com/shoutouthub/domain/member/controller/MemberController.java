package com.shoutouthub.domain.member.controller;

import com.shoutouthub.domain.member.dto.MemberResponse;
import com.shoutouthub.domain.member.dto.RoleAssignRequest;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.service.MemberService;
import com.shoutouthub.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Member", description = "회원 API")
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @Operation(summary = "내 정보 조회")
    @GetMapping("/me")
    public ApiResponse<MemberResponse> getMyInfo(@AuthenticationPrincipal Member member) {
        return ApiResponse.ok(memberService.getMyInfo(member.getId()));
    }

    @Operation(summary = "역할 선택 (최초 1회)")
    @PostMapping("/role")
    public ApiResponse<MemberResponse> assignRole(@AuthenticationPrincipal Member member,
                                                   @Valid @RequestBody RoleAssignRequest request) {
        return ApiResponse.ok(memberService.assignRole(member.getId(), request));
    }
}
