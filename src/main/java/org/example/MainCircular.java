package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainCircular {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfigv3.class);

        ParrotV4 parrot = context.getBean(ParrotV4.class);

        System.out.println("Circular Dependency: ");
        System.out.println(parrot.getName());
    }
}
