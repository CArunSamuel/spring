package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.function.Supplier;

public class MainClass {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);


        Parrot p1 = new  Parrot();  //Retrieve by type
        p1.setName("kiki");

//      Supplier<Parrot> parrotSupplier1 = new Supplier<>() {
//            @Override
//            public Parrot get() {
//                return p1;
//
//            }
//        };

        Supplier<Parrot> parrotSupplier1 = () -> p1;
        context.registerBean(
                "parrot1", Parrot.class, parrotSupplier1, bc -> bc.setPrimary(true));


        Parrot p2 = new  Parrot();  //Retrieve by bean ID
        p2.setName("Miki");
        Supplier<Parrot> parrotSupplier2 = () -> p2;
        context.registerBean("parrot2", Parrot.class,parrotSupplier2);

        Parrot parrot2 =  context.getBean("parrot2",Parrot.class);

        Parrot pt = context.getBean(Parrot.class);
        System.out.println("Selected Parrot: " + pt.getName());

        System.out.println("Specific Parrot: " + parrot2.getName());
        context.close();
    }
}
