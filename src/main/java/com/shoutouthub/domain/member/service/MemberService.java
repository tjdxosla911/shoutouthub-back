package com.shoutouthub.domain.member.service;

import com.shoutouthub.domain.member.dto.MemberResponse;
import com.shoutouthub.domain.member.dto.RoleAssignRequest;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.entity.MemberRole;
import com.shoutouthub.domain.member.repository.MemberRepository;
import com.shoutouthub.global.exception.BusinessException;
import com.shoutouthub.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberResponse getMyInfo(Long memberId) {
        Member member = findMemberById(memberId);
        return MemberResponse.from(member);
    }

    @Transactional
    public MemberResponse assignRole(Long memberId, RoleAssignRequest request) {
        Member member = findMemberById(memberId);

        if (member.hasRole()) {
            throw new BusinessException(ErrorCode.ROLE_ALREADY_ASSIGNED);
        }

        if (request.getRole() == MemberRole.ADMIN) {
            throw new BusinessException(ErrorCode.ACCESS_DENIED, "관리자 역할은 직접 선택할 수 없습니다.");
        }

        member.assignRole(request.getRole());
        return MemberResponse.from(member);
    }

    public Member findMemberById(Long memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));
    }
}
