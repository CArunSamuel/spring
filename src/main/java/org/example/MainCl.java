package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainCl {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        Person person = context.getBean(Person.class);

        Parrot parrot = context.getBean(Parrot.class);

        System.out.println("Person name: " + person.getName());
        System.out.println("Parrot name: " + parrot.getName());

//        System.out.println("Before Setting Person's parrot:" + person.getParrot());
//        Spring Context-la Person and Parrot rendu beans-um irukku. But Person bean-kulla Parrot reference innum illa

        System.out.println("Person's parrot: " + person.getParrot());
    }
}
















//Spring Context-la two separate beans create pannom.
//person() method-kulla parrot() method call pannom.
//Returned Parrot reference-ah Person object-kulla store pannom.
// person.getParrot() moolama same Parrot object-ah access pannom.