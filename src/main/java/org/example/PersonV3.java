package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonV3 {

    private String name = "Ella";

    private final ParrotV2 parrot;

    @Autowired
    public PersonV3(ParrotV2 parrot) {
        this.parrot = parrot;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {}

    public String getParrot() {
        return parrot.toString();
    }
}
