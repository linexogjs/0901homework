package com.kh.homework0901.career;

import com.kh.homework0901.member.MemberEntity;
import com.kh.homework0901.member.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CareerService {

    private final CareerRepository careerRepository;
    private final MemberRepository memberRepository;

    public Long insert(CareerDto dto, Long loginMemberNo) {
        MemberEntity member = memberRepository.findByNo(loginMemberNo);
        if (member == null)
            throw new CareerException("[CAREER-401] 로그인 후 이용 가능합니다.");
        CareerEntity e = CareerEntity.from(dto, member);
        careerRepository.insert(e);
        return e.getNo();
    }

    @Transactional(readOnly = true)
    public CareerDto findCareerByNo(Long no) {
        CareerEntity e = careerRepository.findCareerByNo(no);
        if (e == null || "Y".equals(e.getDelYn()))
            throw new CareerException("[CAREER-404] 경력 항목을 찾을 수 없습니다.");
        return CareerDto.from(e);
    }

    @Transactional(readOnly = true)
    public List<CareerDto> findCareerAllByLogin(Long loginMemberNo) {
        return careerRepository.findCareerAllByMember(loginMemberNo)
                .stream().map(CareerDto::from).toList();
    }


    public void updateCareer(CareerDto dto, Long loginMemberNo) {
        CareerEntity e = careerRepository.findCareerByNo(dto.getNo());
        if (e == null)
            throw new CareerException("[CAREER-404] 경력 항목을 찾을 수 없습니다.");
        if (!e.getMember().getNo().equals(loginMemberNo))
            throw new CareerException("[CAREER-403] 수정/삭제 권한이 없습니다.");
        e.update(dto);
    }

    public void deleteCareerByNo(Long no, Long loginMemberNo) {
        CareerEntity e = careerRepository.findCareerByNo(no);
        if (e == null)
            throw new CareerException("[CAREER-404] 경력 항목을 찾을 수 없습니다.");
        if (!e.getMember().getNo().equals(loginMemberNo))
            throw new CareerException("[CAREER-403] 수정/삭제 권한이 없습니다.");
        e.delete();
    }
    // 읽기용 메서드 1개만 추가
    @Transactional(readOnly = true)
    public List<CareerDto> findCareerAllByMemberNo(Long memberNo) {
        return careerRepository.findCareerAllByMember(memberNo)
                .stream().map(CareerDto::from).toList();
    }




}
