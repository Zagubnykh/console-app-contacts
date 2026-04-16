package org.example.config;

import org.example.ConsoleApplication;
import org.example.ApplicationInterface;
import org.example.repositories.ContactRepository;
import org.example.services.ContactService;
import org.example.services.FileContactLoader;
import org.example.services.FileContactSaver;
import org.springframework.context.annotation.*;

@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan("org.example")
public class AppConfig {

    @Bean
    public ContactRepository repository() {
        return new ContactRepository();
    }

    @Bean
    public ContactService contactService(ContactRepository repository) {
        return new ContactService(repository);
    }

    @Bean
    public FileContactSaver fileContactSaver(ContactRepository repository) {
        return new FileContactSaver(repository);
    }

    @Bean
    public ApplicationInterface application(ContactService service, FileContactSaver saver) {
        return new ConsoleApplication(service, saver);
    }

    @Bean
    @Profile("init")
    public FileContactLoader loader(ContactRepository repository) {
        return new FileContactLoader(repository);
    }
}
