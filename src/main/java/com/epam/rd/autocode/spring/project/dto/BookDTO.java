package com.epam.rd.autocode.spring.project.dto;


import com.epam.rd.autocode.spring.project.model.enums.AgeGroup;
import com.epam.rd.autocode.spring.project.model.enums.Language;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Year;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO{

    private String id;
    private String name;
    private String genre;
    private String ageGroup;
    private BigDecimal price;
    private Year publicationYear;
    private String author;
    private Integer pages;
    private String characteristics;
    private String description;
    private String language;
    private String coverPath;
}
