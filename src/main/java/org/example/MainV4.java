package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainV4 {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfigv3.class);

//        PersonV2 pv2 =  context.getBean(PersonV2.class);
//        System.out.println("Person's name: " + pv2.getName());
//        System.out.println("Person's parrot: " + pv2.getParrot());


        PersonV3 pV3 =  context.getBean(PersonV3.class);
        System.out.println("Person's name: " + pV3.getName());
        System.out.println("Person's parrot: " + pV3.getParrot());
    }
}
