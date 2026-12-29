package io.github.celikgumusdag.phonebook.contact.domain;

import java.time.LocalDate;
import java.util.List;

/** What a client may set on a contact. */
public record ContactDetails(
        String firstName,
        String lastName,
        List<String> phoneNumbers,
        List<String> emails,
        LocalDate birthday) {
}
