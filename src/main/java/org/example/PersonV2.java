package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonV2 {
    private String name = "Ella";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Autowired
    public ParrotV2 parrot;

    public ParrotV2 getParrot() {
        return parrot;
    }
    public void setParrot(ParrotV2 parrot) {
        this.parrot = parrot;
    }
}


//@Component tells Spring to manage the class as a bean.
//@Autowired tells Spring where to inject the dependency
//Why can we still access the Parrot?
//Because Spring has already injected the Parrot reference into the Person object's field
