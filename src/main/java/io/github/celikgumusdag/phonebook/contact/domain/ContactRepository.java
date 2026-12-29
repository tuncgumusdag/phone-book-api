package io.github.celikgumusdag.phonebook.contact.domain;

import java.util.Optional;
import java.util.UUID;

/** Storage the domain needs. The persistence package implements it. */
public interface ContactRepository {

    PageResult<Contact> search(String query, int page, int size);

    Optional<Contact> findById(UUID id);

    Contact save(Contact contact);

    boolean deleteById(UUID id);

    long count();
}
