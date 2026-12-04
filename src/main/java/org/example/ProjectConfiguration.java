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

//    @Bean
//    public Person person(){
//        Person p = new Person();
//        p.setName("Ella");
//
//        p.setParrot(parrot());
//        return p;
//    }


//parrot() is directly called .
//The method returns a Parrot object reference.
//That reference is passed to setParrot()

    @Bean
    public Person person(Parrot parrot)   //Spring injects Parrot reference
    {
        Person p = new Person();
        p.setName("Ella");
        p.setParrot(parrot);
        return p;
    }
}

//Spring is not creating another Parrot just because the person() method has a parameter. It's supplying the existing bean reference here.