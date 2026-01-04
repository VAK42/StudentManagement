package com.vak.sm;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
@SpringBootApplication
@EnableCaching
public class SmApplication {
 public static void main(String[] args) {
  SpringApplication.run(SmApplication.class, args);
 }
}