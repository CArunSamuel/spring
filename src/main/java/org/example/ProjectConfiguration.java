package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfiguration {

    @Bean
    public Parrot parrot(){
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean
    public Person person(){
        Person p = new Person();
        p.setName("Ella");

        p.setParrot(parrot()); //using the p ref calling  the Person's object's setParrot()
        return p;
    }
}
