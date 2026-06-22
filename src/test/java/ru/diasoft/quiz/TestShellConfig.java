package ru.diasoft.quiz;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.io.IOException;

@TestConfiguration
public class TestShellConfig {

    @Bean
    @Primary
    public Terminal terminal() throws IOException {
        return TerminalBuilder.builder()
                .system(false)
                .dumb(true)
                .build();
    }
}
