package com.kh.homework0901.member;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
public class MemberDto {
    private Long no;
    private String userId;
    private String userPwd;
    private String userNick;
    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static MemberDto from(MemberEntity e) {
        MemberDto d = new MemberDto();
        d.no = e.getNo();
        d.userId = e.getUserId();
        d.userPwd = e.getUserPwd();
        d.userNick = e.getUserNick();
        d.delYn = e.getDelYn();
        d.createdAt = e.getCreatedAt();
        d.updatedAt = e.getUpdatedAt();
        return d;
    }
}