package de.dmitrij.patuk.mytinydms.web;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {
        "de.dmitrij.patuk.mytinydms.persistencejpa"
})
@EntityScan(basePackages = {
        "de.dmitrij.patuk.mytinydms.persistencejpa.entity"
})
@ComponentScan(basePackages = {
        "de.dmitrij.patuk.mytinydms.service",
        "de.dmitrij.patuk.mytinydms.web"
})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
