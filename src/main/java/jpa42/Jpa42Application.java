package jpa42;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Jpa42Application {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Jpa42Application.class, args);
        OneToMany test = context.getBean(OneToMany.class);
        test.find();
    }

}
