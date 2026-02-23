package com.ecowatch.runner;

import org.springframework.boot.SpringApplication;

public class TestRunnerApplication {

    public static void main(String[] args) {
        SpringApplication.from(RunnerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
