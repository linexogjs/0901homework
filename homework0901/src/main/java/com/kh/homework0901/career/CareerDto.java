package com.kh.homework0901.career;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class CareerDto {
    private Long no;
    private Long memberNo;
    private String title;
    private String organization;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private String delYn;

    public static CareerDto from(CareerEntity e) {
        CareerDto d = new CareerDto();
        d.no = e.getNo();
        d.memberNo = e.getMember().getNo();
        d.title = e.getTitle();
        d.organization = e.getOrganization();
        d.startDate = e.getStartDate();
        d.endDate = e.getEndDate();
        d.description = e.getDescription();
        d.delYn = e.getDelYn();
        return d;
    }
}
