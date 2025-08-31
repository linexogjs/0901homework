package com.kh.homework0901.member;

import com.kh.homework0901.career.CareerService;
import com.kh.homework0901.certificate.CertificateService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/members")
@RequiredArgsConstructor
public class MemberApiController {

    private final MemberService memberService;
    private final CareerService careerService;
    private final CertificateService certificateService;

    @PostMapping("join")
    public Long join(@RequestBody MemberDto dto) {
        return memberService.join(dto);
    }


    @PostMapping("login")
    public MemberDto login(@RequestBody MemberDto dto, HttpSession session) {
        MemberDto login = memberService.login(dto);
        session.setAttribute("loginMemberDto", login);
        return login;
    }


    @PostMapping("logout")
    public void logout(HttpSession session) {
        session.invalidate();
    }


    @PostMapping("{no}")
    public MemberDto findMemberByNo(@PathVariable Long no) {
        return memberService.findMemberByNo(no);
    }


    @GetMapping
    public List<MemberDto> findMemberAll() {
        return memberService.findMemberAll();
    }


    @PutMapping
    public void update(@RequestBody MemberDto dto, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        memberService.update(dto, login.getNo());
    }


    @DeleteMapping("{no}")
    public void delete(@PathVariable Long no, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        memberService.delete(no, login.getNo());
    }

    @GetMapping("portfolio")
    public MemberPortfolioDto myPortfolio(HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        if (login == null) throw new MemberException("[MEMBER-401] 로그인 후 이용 가능합니다.");
        return MemberPortfolioDto.of(
                login,
                careerService.findCareerAllByMemberNo(login.getNo()),
                certificateService.findCertificateAllByMemberNo(login.getNo())
        );
    }

    @PostMapping("portfolio/{no}")
    public MemberPortfolioDto portfolioByNo(@PathVariable Long no) {
        MemberDto member = memberService.findMemberByNo(no);
        return MemberPortfolioDto.of(
                member,
                careerService.findCareerAllByMemberNo(no),
                certificateService.findCertificateAllByMemberNo(no)
        );
    }

}
