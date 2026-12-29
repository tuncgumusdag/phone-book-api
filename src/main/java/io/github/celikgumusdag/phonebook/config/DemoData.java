package io.github.celikgumusdag.phonebook.config;

import java.time.LocalDate;
import java.util.List;

import io.github.celikgumusdag.phonebook.contact.domain.ContactDetails;
import io.github.celikgumusdag.phonebook.contact.domain.ContactRepository;
import io.github.celikgumusdag.phonebook.contact.domain.ContactService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** A few made-up contacts, so a fresh start has something to show. */
@Configuration
@ConditionalOnBooleanProperty("phonebook.demo-data")
class DemoData {

    @Bean
    ApplicationRunner addDemoContacts(ContactService service, ContactRepository repository) {
        return arguments -> {
            if (repository.count() > 0) {
                return;
            }
            service.create(new ContactDetails("Ahmet", "Veli", List.of("+31600000001"),
                    List.of("ahmet.veli@example.com"), LocalDate.of(1968, 1, 25)));
            service.create(new ContactDetails("Mehmet", "Arda", List.of("+31600000002"),
                    List.of("mehmet.arda@example.com", "arda@example.org"), LocalDate.of(1982, 11, 8)));
        };
    }
}
