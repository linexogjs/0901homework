package com.kh.homework0901.certificate;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class CertificateDto {
    private Long no;
    private Long memberNo;
    private String name;
    private String issuer;
    private LocalDate acquiredDate;
    private String delYn;

    public static CertificateDto from(CertificateEntity e) {
        CertificateDto d = new CertificateDto();
        d.no = e.getNo();
        d.memberNo = e.getMember().getNo();
        d.name = e.getName();
        d.issuer = e.getIssuer();
        d.acquiredDate = e.getAcquiredDate();
        d.delYn = e.getDelYn();
        return d;
    }
}