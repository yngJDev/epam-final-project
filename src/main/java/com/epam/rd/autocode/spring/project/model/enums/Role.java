
package com.epam.rd.autocode.spring.project.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Set;



@AllArgsConstructor
@Getter
public enum Role {

    ADMIN(Set.of(
            Permission.CREATE,
            Permission.UPDATE,
            Permission.READ,
            Permission.DELETE
            )),

    EMPLOYEE(Set.of(
            Permission.READ,
            Permission.UPDATE
    )),

    CUSTOMER(Set.of(
            Permission.READ
    ));

    private final Set<Permission> permissions;
}

