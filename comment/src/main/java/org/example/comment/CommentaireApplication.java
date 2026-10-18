package org.example.comment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "org.example.comment.clientfeign")
public class CommentaireApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommentaireApplication.class, args);
    }

}
