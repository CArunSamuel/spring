package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean(name = "Koko")
    Parrot parrot1(){
        var p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean(value = "Miki")
    Parrot parrot2(){
        var p = new Parrot();
        p.setName("Miki");
        return p;
    }

    @Bean("Riki")
    Parrot parrot3(){
        var p = new Parrot();
        p.setName("Rocky");
        return p;
    }

    @Bean
    String helloWorld(){
        return "Hello World!";
    }

    @Bean
    Integer ten(){
        return 10;
    }
}

//@Bean → Spring registration instruction.
//Parrot	Return type
//parrot	Method name ()	No parameters