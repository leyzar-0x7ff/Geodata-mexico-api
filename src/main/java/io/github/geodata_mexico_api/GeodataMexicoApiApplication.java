package io.github.geodata_mexico_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GeodataMexicoApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeodataMexicoApiApplication.class, args);
    }

}
