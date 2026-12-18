package com.example.arquiteturaspring;

import com.example.arquiteturaspring.todos.MailSender;
import com.example.arquiteturaspring.todos.TodoRepository;
import com.example.arquiteturaspring.todos.TodoService;
import com.example.arquiteturaspring.todos.TodoValidator;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

public class ExemplooInjeccaoDependencia {

    public static void main(String[] args) {
        try (var context = new SpringApplicationBuilder(Application.class)
                .web(WebApplicationType.NONE)
                .profiles("teste")
                .run(args)) {
            TodoRepository repository = context.getBean(TodoRepository.class);

            // Montagem manual das dependências do serviço.
            TodoValidator validator = new TodoValidator(repository);
            MailSender mailSender = new MailSender();
            TodoService todoService = new TodoService(repository, validator, mailSender);
            System.out.println("Serviço criado: " + todoService.getClass().getSimpleName());
        }
    }
}
