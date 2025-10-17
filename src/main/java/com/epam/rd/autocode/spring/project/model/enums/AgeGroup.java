package com.epam.rd.autocode.spring.project.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AgeGroup {
    CHILD("child"),
    TEEN("teen"),
    ADULT("adult"),
    OTHER("othet");

    private final String ageGroup;
}



