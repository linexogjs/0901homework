// com/kh/app08/career/CareerApiController.java
package com.kh.homework0901.career;

import com.kh.homework0901.member.MemberDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/career")
@RequiredArgsConstructor
public class CareerApiController {

    private final CareerService careerService;

    @PostMapping
    public Long insert(@RequestBody CareerDto dto, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        return careerService.insert(dto, login.getNo());
    }

    @PostMapping("{no}")
    public CareerDto findCareerByNo(@PathVariable Long no) {
        return careerService.findCareerByNo(no);
    }

    @GetMapping
    public List<CareerDto> findCareerAll(HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        return careerService.findCareerAllByLogin(login.getNo());
    }

    @PutMapping
    public void updateCareer(@RequestBody CareerDto dto, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        careerService.updateCareer(dto, login.getNo());
    }

    @DeleteMapping("{no}")
    public void deleteCareer(@PathVariable Long no, HttpSession session) {
        MemberDto login = (MemberDto) session.getAttribute("loginMemberDto");
        careerService.deleteCareerByNo(no, login.getNo());
    }
}
