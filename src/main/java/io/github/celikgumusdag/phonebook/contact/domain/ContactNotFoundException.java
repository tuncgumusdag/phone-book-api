package io.github.celikgumusdag.phonebook.contact.domain;

import java.util.UUID;

public class ContactNotFoundException extends RuntimeException {

    public ContactNotFoundException(UUID id) {
        super("No contact with id " + id);
    }
}
