package br.pucrs.fds.acmetech;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.SpringApplication;

import static org.junit.jupiter.api.Assertions.*;

class AcmetechApplicationMainTest {

    @Test
    void mainStartsAndStopsContext() {
        SpringApplication app = new SpringApplication(AcmetechApplication.class);
        // avoid starting embedded web server during tests
        app.setWebApplicationType(WebApplicationType.NONE);

        ConfigurableApplicationContext ctx = app.run();
        try {
            assertTrue(ctx.isActive() || ctx.isRunning());
        } finally {
            ctx.close();
        }
    }
}
