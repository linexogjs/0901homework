package com.kh.homework0901.certificate;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CertificateRepository {

    private final EntityManager em;

    public void insert(CertificateEntity e) { em.persist(e); }

    public CertificateEntity findCertificateByNo(Long no) { return em.find(CertificateEntity.class, no); }

    public List<CertificateEntity> findCertificateAllByMember(Long memberNo) {
        String jpql = """
            SELECT c FROM CertificateEntity c
            WHERE c.delYn = 'N' AND c.member.no = :memberNo
            ORDER BY c.no DESC
        """;
        return em.createQuery(jpql, CertificateEntity.class)
                .setParameter("memberNo", memberNo)
                .getResultList();
    }
}