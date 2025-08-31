package com.kh.homework0901.career;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CareerRepository {

    private final EntityManager em;

    public void insert(CareerEntity e) { em.persist(e); }

    public CareerEntity findCareerByNo(Long no) { return em.find(CareerEntity.class, no); }

    public List<CareerEntity> findCareerAllByMember(Long memberNo) {
        String jpql = """
            SELECT c FROM CareerEntity c
            WHERE c.delYn = 'N' AND c.member.no = :memberNo
            ORDER BY c.no DESC
        """;
        return em.createQuery(jpql, CareerEntity.class)
                .setParameter("memberNo", memberNo)
                .getResultList();
    }
}