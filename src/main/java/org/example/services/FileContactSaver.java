package org.example.services;

import org.example.model.Contact;
import org.example.repositories.ContactRepository;
import org.springframework.beans.factory.annotation.Value;

import java.io.FileWriter;

public class FileContactSaver {

    @Value("${app.file-for-save}")
    private String fileName;

    private final ContactRepository repository;

    public FileContactSaver(ContactRepository repository) {
        this.repository = repository;
    }

    public void saveToFile() {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Contact contact : repository.findAll()) {
                writer.write(contact.toFileString() + "\n");
            }
        } catch (Exception e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}

