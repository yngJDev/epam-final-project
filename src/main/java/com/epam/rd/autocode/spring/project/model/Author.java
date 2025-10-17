package com.epam.rd.autocode.spring.project.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "AUTHORS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Author {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(length = 2000)
    private String bio;

    @Column(name = "photo_path")
    private String photoPath;
}