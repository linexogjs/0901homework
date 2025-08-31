package com.kh.homework0901.member;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "MEMBER")
@Getter
public class MemberEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;

    @Column(nullable = false, unique = true, length = 100)
    private String userId;

    @Column(nullable = false, length = 100)
    private String userPwd;

    @Column(nullable = false, length = 50)
    private String userNick;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public MemberEntity() {
        this.delYn = "N";
        this.createdAt = LocalDateTime.now();
    }

    public static MemberEntity from(MemberDto dto) {
        MemberEntity e = new MemberEntity();
        e.userId = dto.getUserId();
        e.userPwd = dto.getUserPwd();
        e.userNick = dto.getUserNick();
        return e;
    }

    public void update(MemberDto dto) {
        if (dto.getUserPwd() != null) this.userPwd = dto.getUserPwd();
        if (dto.getUserNick() != null) this.userNick = dto.getUserNick();
        this.updatedAt = LocalDateTime.now();
    }

    public void delete() {
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }
}