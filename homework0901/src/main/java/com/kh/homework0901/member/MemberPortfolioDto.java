// com/kh/homework0901/member/MemberPortfolioDto.java
package com.kh.homework0901.member;

import com.kh.homework0901.career.CareerDto;
import com.kh.homework0901.certificate.CertificateDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MemberPortfolioDto {
    private MemberDto member;
    private List<CareerDto> careers;
    private List<CertificateDto> certificates;

    public static MemberPortfolioDto of(MemberDto m, List<CareerDto> careers, List<CertificateDto> certs) {
        MemberPortfolioDto p = new MemberPortfolioDto();
        p.member = m;
        p.careers = careers;
        p.certificates = certs;
        return p;
    }
}
