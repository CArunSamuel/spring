package org.example;

import org.springframework.stereotype.Component;

@Component
public class ParrotV4 {

    private String name = "Koko";

    private final PersonV4 person;

    public ParrotV4(PersonV4 person) {
        this.person = person;
    }

    public String getName() {
        return name;
    }
}
