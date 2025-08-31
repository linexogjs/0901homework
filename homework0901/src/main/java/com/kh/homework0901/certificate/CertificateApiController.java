// com/kh/app08/certificate/CertificateApiController.java
package com.kh.homework0901.certificate;

import com.kh.homework0901.member.MemberDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/certificate")
@RequiredArgsConstructor
public class CertificateApiController {

    private final CertificateService certificateService;

    @PostMapping
    public Long insert(@RequestBody CertificateDto dto, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        return certificateService.insert(dto, login.getNo());
    }

    @PostMapping("{no}")
    public CertificateDto findCertificateByNo(@PathVariable Long no) {
        return certificateService.findCertificateByNo(no);
    }

    @GetMapping
    public List<CertificateDto> findCertificateAll(HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        return certificateService.findCertificateAllByLogin(login.getNo());
    }

    @PutMapping
    public void updateCertificate(@RequestBody CertificateDto dto, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        certificateService.updateCertificate(dto, login.getNo());
    }

    @DeleteMapping("{no}")
    public void deleteCertificate(@PathVariable Long no, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        certificateService.deleteCertificateByNo(no, login.getNo());
    }
}
