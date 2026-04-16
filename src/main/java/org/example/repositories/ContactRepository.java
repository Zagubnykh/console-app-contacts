package org.example.repositories;

import org.example.model.Contact;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ContactRepository {

    private final Map<String, Contact> contacts = new HashMap<>();

    public void save(Contact contact) {
        contacts.put(contact.getEmail(), contact);
    }

    public Contact removeByEmail(String email) {
        return contacts.remove(email);
    }

    public Collection<Contact> findAll() {
        return contacts.values();
    }

    public boolean existsByEmail(String email) {
        return contacts.containsKey(email);
    }
}

