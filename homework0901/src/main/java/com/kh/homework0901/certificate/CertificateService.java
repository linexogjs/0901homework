package com.kh.homework0901.certificate;

import com.kh.homework0901.member.MemberEntity;
import com.kh.homework0901.member.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CertificateService {

    private final CertificateRepository certificateRepository;
    private final MemberRepository memberRepository;

    public Long insert(CertificateDto dto, Long loginMemberNo) {
        MemberEntity member = memberRepository.findByNo(loginMemberNo);
        if (member == null)
            throw new CertificateException("[CERT-401] 로그인 후 이용 가능합니다.");
        CertificateEntity e = CertificateEntity.from(dto, member);
        certificateRepository.insert(e);
        return e.getNo();
    }

    @Transactional(readOnly = true)
    public CertificateDto findCertificateByNo(Long no) {
        CertificateEntity e = certificateRepository.findCertificateByNo(no);
        if (e == null || "Y".equals(e.getDelYn()))
            throw new CertificateException("[CERT-404] 자격증 항목을 찾을 수 없습니다.");
        return CertificateDto.from(e);
    }

    @Transactional(readOnly = true)
    public List<CertificateDto> findCertificateAllByLogin(Long loginMemberNo) {
        return certificateRepository.findCertificateAllByMember(loginMemberNo)
                .stream().map(CertificateDto::from).toList();
    }

    public void updateCertificate(CertificateDto dto, Long loginMemberNo) {
        CertificateEntity e = certificateRepository.findCertificateByNo(dto.getNo());
        if (e == null)
            throw new CertificateException("[CERT-404] 자격증 항목을 찾을 수 없습니다.");
        if (!e.getMember().getNo().equals(loginMemberNo))
            throw new CertificateException("[CERT-403] 수정/삭제 권한이 없습니다.");
        e.update(dto);
    }

    public void deleteCertificateByNo(Long no, Long loginMemberNo) {
        CertificateEntity e = certificateRepository.findCertificateByNo(no);
        if (e == null)
            throw new CertificateException("[CERT-404] 자격증 항목을 찾을 수 없습니다.");
        if (!e.getMember().getNo().equals(loginMemberNo))
            throw new CertificateException("[CERT-403] 수정/삭제 권한이 없습니다.");
        e.delete();
    }

    @Transactional(readOnly = true)
    public List<CertificateDto> findCertificateAllByMemberNo(Long memberNo) {
        return certificateRepository.findCertificateAllByMember(memberNo)
                .stream().map(CertificateDto::from).toList();
    }

}
