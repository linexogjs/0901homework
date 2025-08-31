package com.kh.homework0901.certificate;

import com.kh.homework0901.member.MemberEntity;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Entity
@Table(name = "CERTIFICATE")
@Getter
public class CertificateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "memberNo", nullable = false)
    private MemberEntity member;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 100)
    private String issuer;

    private LocalDate acquiredDate;
    private String delYn;

    public CertificateEntity() { this.delYn = "N"; }

    public static CertificateEntity from(CertificateDto dto, MemberEntity member) {
        CertificateEntity e = new CertificateEntity();
        e.member = member;
        e.name = dto.getName();
        e.issuer = dto.getIssuer();
        e.acquiredDate = dto.getAcquiredDate();
        return e;
    }

    public void update(CertificateDto dto) {
        if (dto.getName() != null) this.name = dto.getName();
        if (dto.getIssuer() != null) this.issuer = dto.getIssuer();
        if (dto.getAcquiredDate() != null) this.acquiredDate = dto.getAcquiredDate();
    }

    public void delete() { this.delYn = "Y"; }
}