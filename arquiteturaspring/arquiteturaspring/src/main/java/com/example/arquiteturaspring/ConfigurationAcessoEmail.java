package com.example.arquiteturaspring;

import com.example.arquiteturaspring.todos.MailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigurationAcessoEmail {
    @Autowired
    private AppProperties appProperties;

    public MailSender mailSender() {
        return null;
    }
}
