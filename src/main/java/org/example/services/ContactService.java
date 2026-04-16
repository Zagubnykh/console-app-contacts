package org.example.services;

import org.example.model.Contact;
import org.example.repositories.ContactRepository;

import java.util.Collection;

public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public void add(String input) {
        String[] parts = input.split(";");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Неверный формат ввода");
        }

        String fullName = parts[0].trim();
        String phone = parts[1].trim();
        String email = parts[2].trim();

        if (repository.existsByEmail(email)) {
            throw new IllegalArgumentException("Контакт с таким email уже существует");
        }

        repository.save(new Contact(fullName, phone, email));
    }

    public void remove(String email) {
        if (repository.removeByEmail(email) == null) {
            throw new IllegalArgumentException("Контакт не найден");
        }
    }

    public Collection<Contact> getAll() {
        return repository.findAll();
    }
}

