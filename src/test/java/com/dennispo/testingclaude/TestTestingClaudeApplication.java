package com.dennispo.testingclaude;

import org.springframework.boot.SpringApplication;

public class TestTestingClaudeApplication {

    public static void main(String[] args) {
        SpringApplication.from(TestingClaudeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
