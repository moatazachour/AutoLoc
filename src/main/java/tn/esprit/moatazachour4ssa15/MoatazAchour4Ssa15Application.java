package tn.esprit.moatazachour4ssa15;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableScheduling
public class MoatazAchour4Ssa15Application {

    public static void main(String[] args) {
        SpringApplication.run(MoatazAchour4Ssa15Application.class, args);
    }

}
