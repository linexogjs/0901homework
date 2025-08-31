package com.kh.homework0901.career;


import com.kh.homework0901.member.MemberEntity;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Entity
@Table(name = "CAREER")
@Getter
public class CareerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "memberNo", nullable = false)
    private MemberEntity member;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 200)
    private String organization;

    private LocalDate startDate;
    private LocalDate endDate;

    @Column(length = 1000)
    private String description;

    private String delYn;

    public CareerEntity() { this.delYn = "N"; }

    public static CareerEntity from(CareerDto dto, MemberEntity member) {
        CareerEntity e = new CareerEntity();
        e.member = member;
        e.title = dto.getTitle();
        e.organization = dto.getOrganization();
        e.startDate = dto.getStartDate();
        e.endDate = dto.getEndDate();
        e.description = dto.getDescription();
        return e;
    }

    public void update(CareerDto dto) {
        if (dto.getTitle() != null) this.title = dto.getTitle();
        if (dto.getOrganization() != null) this.organization = dto.getOrganization();
        if (dto.getStartDate() != null) this.startDate = dto.getStartDate();
        if (dto.getEndDate() != null) this.endDate = dto.getEndDate();
        if (dto.getDescription() != null) this.description = dto.getDescription();
    }

    public void delete() { this.delYn = "Y"; }
}
