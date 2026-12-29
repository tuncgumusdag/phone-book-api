package io.github.celikgumusdag.phonebook.contact.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** A phone book entry. Phone numbers are stored without separators, in E.164 form. */
public record Contact(
        UUID id,
        String firstName,
        String lastName,
        List<String> phoneNumbers,
        List<String> emails,
        LocalDate birthday) {

    public Contact {
        phoneNumbers = List.copyOf(phoneNumbers);
        emails = List.copyOf(emails);
    }
}
