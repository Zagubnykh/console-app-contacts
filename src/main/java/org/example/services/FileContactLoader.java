package org.example.services;

import jakarta.annotation.PostConstruct;
import org.example.model.Contact;
import org.example.repositories.ContactRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Profile("init")
public class FileContactLoader {

    @Value("${app.default-contacts-path}")
    private String path;

    private final ContactRepository repository;

    public FileContactLoader(ContactRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void load() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream(path)))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    repository.save(new Contact(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim()
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка загрузки контактов: " + e.getMessage());
        }
    }
}

