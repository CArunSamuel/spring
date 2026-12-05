package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonV4 {

    private final ParrotV4 parrot;

    @Autowired
    public PersonV4(ParrotV4 parrot) {
        this.parrot = parrot;
    }
}
