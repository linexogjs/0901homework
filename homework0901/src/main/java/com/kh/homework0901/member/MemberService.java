package com.kh.homework0901.member;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public Long insert(MemberDto dto) {
        MemberEntity e = MemberEntity.from(dto);
        memberRepository.insert(e);
        return e.getNo();
    }

    public Long join(MemberDto dto) {
        MemberEntity exists = memberRepository.findByUserId(dto.getUserId());
        if (exists != null) {
            throw new MemberException("[MEMBER-409] 이미 사용 중인 아이디입니다.");
        }
        MemberEntity e = MemberEntity.from(dto);
        memberRepository.insert(e);
        return e.getNo();
    }

    @Transactional(readOnly = true)
    public MemberDto login(MemberDto dto) {
        MemberEntity e = memberRepository.findByUserId(dto.getUserId());
        if (e == null || "Y".equals(e.getDelYn())) {
            throw new MemberException("[MEMBER-404] 회원을 찾을 수 없습니다.");
        }
        if (!e.getUserPwd().equals(dto.getUserPwd())) {
            throw new MemberException("[MEMBER-401] 비밀번호가 일치하지 않습니다.");
        }
        return MemberDto.from(e);
    }

    @Transactional(readOnly = true)
    public MemberDto findMemberByNo(Long no) {
        MemberEntity e = memberRepository.findByNo(no);
        if (e == null || "Y".equals(e.getDelYn())) {
            throw new MemberException("[MEMBER-404] 회원을 찾을 수 없습니다.");
        }
        return MemberDto.from(e);
    }

    @Transactional(readOnly = true)
    public List<MemberDto> findMemberAll() {
        return memberRepository.findMemberAll().stream().map(MemberDto::from).toList();
    }

    public void update(MemberDto dto, Long loginNo) {
        if (!dto.getNo().equals(loginNo)) {
            throw new MemberException("[MEMBER-403] 수정 권한이 없습니다.");
        }
        MemberEntity e = memberRepository.findByNo(dto.getNo());
        if (e == null || "Y".equals(e.getDelYn())) {
            throw new MemberException("[MEMBER-404] 회원을 찾을 수 없습니다.");
        }
        e.update(dto);
    }

    public void delete(Long no, Long loginNo) {
        if (!no.equals(loginNo)) {
            throw new MemberException("[MEMBER-403] 삭제 권한이 없습니다.");
        }
        MemberEntity e = memberRepository.findByNo(no);
        if (e == null) {
            throw new MemberException("[MEMBER-404] 회원을 찾을 수 없습니다.");
        }
        e.delete();
    }
}
