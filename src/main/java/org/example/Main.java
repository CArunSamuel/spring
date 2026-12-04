package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

//      Parrot p = context.getBean("parrot1",Parrot.class);
        Parrot p = context.getBean("Koko",Parrot.class);
        System.out.println(p.getName());

//      Parrot p2 = context.getBean("parrot2",Parrot.class);
        Parrot p2 = context.getBean("Miki",Parrot.class);
        System.out.println(p2.getName());

//        Parrot p3 = context.getBean("parrot3",Parrot.class);
        Parrot p3 = context.getBean("Riki",Parrot.class);
        System.out.println(p3.getName());

        String s =  context.getBean(String.class);
        System.out.println(s);

        Integer num = context.getBean(Integer.class);
        System.out.println(num);
    }
}
