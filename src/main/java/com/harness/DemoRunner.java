package com.harness;

import com.harness.agent.Agent;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!test")
public class DemoRunner implements CommandLineRunner {

    private final Agent agent;

    public DemoRunner(Agent agent) {
        this.agent = agent;
    }

    @Override
    public void run(String... args) {
        //System.out.println(agent.run("Кто ты? Ответь одним предложением"));
        //System.out.println(agent.run("Повтори что ты сказал"));
        System.out.println(agent.run("какая версия Java указана в проекте. Ответь одним предложением"));
    }
}
