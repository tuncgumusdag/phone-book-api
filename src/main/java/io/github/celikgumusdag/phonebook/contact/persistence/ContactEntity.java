package io.github.celikgumusdag.phonebook.contact.persistence;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import io.github.celikgumusdag.phonebook.contact.domain.Contact;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import org.hibernate.annotations.BatchSize;

@Entity
@Table(name = "contact")
class ContactEntity {

    @Id
    private UUID id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private LocalDate birthday;

    @ElementCollection
    @CollectionTable(name = "contact_phone", joinColumns = @JoinColumn(name = "contact_id"))
    @OrderColumn(name = "position")
    @Column(name = "number")
    @BatchSize(size = 100)
    private List<String> phoneNumbers = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "contact_email", joinColumns = @JoinColumn(name = "contact_id"))
    @OrderColumn(name = "position")
    @Column(name = "address")
    @BatchSize(size = 100)
    private List<String> emails = new ArrayList<>();

    protected ContactEntity() {
    }

    ContactEntity(UUID id) {
        this.id = id;
    }

    void apply(Contact contact) {
        firstName = contact.firstName();
        lastName = contact.lastName();
        birthday = contact.birthday();
        phoneNumbers.clear();
        phoneNumbers.addAll(contact.phoneNumbers());
        emails.clear();
        emails.addAll(contact.emails());
    }

    Contact toDomain() {
        return new Contact(id, firstName, lastName, phoneNumbers, emails, birthday);
    }
}
