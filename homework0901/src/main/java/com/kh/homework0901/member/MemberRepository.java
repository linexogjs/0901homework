package com.kh.homework0901.member;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MemberRepository {

    private final EntityManager em;

    public void insert(MemberEntity e) {
        em.persist(e);
    }

    public MemberEntity findByNo(Long no) {
        return em.find(MemberEntity.class, no);
    }

    public MemberEntity findByUserId(String userId) {
        String jpql = "SELECT m FROM MemberEntity m WHERE m.userId = :userId AND m.delYn = 'N'";
        List<MemberEntity> list = em.createQuery(jpql, MemberEntity.class)
                .setParameter("userId", userId)
                .getResultList();
        return list.isEmpty() ? null : list.get(0);
    }

    public List<MemberEntity> findMemberAll() {
        String jpql = "SELECT m FROM MemberEntity m WHERE m.delYn = 'N' ORDER BY m.no DESC";
        return em.createQuery(jpql, MemberEntity.class).getResultList();
    }
}