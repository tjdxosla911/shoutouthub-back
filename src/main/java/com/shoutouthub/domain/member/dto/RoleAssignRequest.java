package com.shoutouthub.domain.member.dto;

import com.shoutouthub.domain.member.entity.MemberRole;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RoleAssignRequest {

    @NotNull(message = "역할을 선택해주세요.")
    private MemberRole role;
}
