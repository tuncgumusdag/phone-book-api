package io.github.celikgumusdag.phonebook.contact.persistence;

import java.util.Optional;
import java.util.UUID;

import io.github.celikgumusdag.phonebook.contact.domain.Contact;
import io.github.celikgumusdag.phonebook.contact.domain.ContactRepository;
import io.github.celikgumusdag.phonebook.contact.domain.PageResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

@Repository
class JpaContactRepository implements ContactRepository {

    private static final Sort BY_NAME = Sort.by("lastName", "firstName", "id");

    private final SpringDataContactRepository jpa;

    JpaContactRepository(SpringDataContactRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public PageResult<Contact> search(String query, int page, int size) {
        PageRequest request = PageRequest.of(page, size, BY_NAME);
        Page<ContactEntity> found = query.isEmpty()
                ? jpa.findAll(request)
                : jpa.search("%" + escape(query) + "%", request);
        return new PageResult<>(found.map(ContactEntity::toDomain).getContent(),
                page, size, found.getTotalElements(), found.getTotalPages());
    }

    @Override
    public Optional<Contact> findById(UUID id) {
        return jpa.findById(id).map(ContactEntity::toDomain);
    }

    @Override
    public Contact save(Contact contact) {
        ContactEntity entity = jpa.findById(contact.id()).orElseGet(() -> new ContactEntity(contact.id()));
        entity.apply(contact);
        return jpa.save(entity).toDomain();
    }

    @Override
    public boolean deleteById(UUID id) {
        Optional<ContactEntity> entity = jpa.findById(id);
        entity.ifPresent(jpa::delete);
        return entity.isPresent();
    }

    @Override
    public long count() {
        return jpa.count();
    }

    private static String escape(String text) {
        return text.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }
}
