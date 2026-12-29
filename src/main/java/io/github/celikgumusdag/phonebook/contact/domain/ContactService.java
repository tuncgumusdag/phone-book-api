package io.github.celikgumusdag.phonebook.contact.domain;

import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ContactService {

    private static final Pattern PHONE_SEPARATORS = Pattern.compile("[ ()-]");
    private static final Pattern PHONE_QUERY = Pattern.compile("\\+?[0-9 ()-]+");

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public PageResult<Contact> search(String query, int page, int size) {
        String term = query == null ? "" : query.strip();
        if (PHONE_QUERY.matcher(term).matches()) {
            term = withoutSeparators(term);
        }
        return repository.search(term, page, size);
    }

    @Transactional(readOnly = true)
    public Contact get(UUID id) {
        return repository.findById(id).orElseThrow(() -> new ContactNotFoundException(id));
    }

    public Contact create(ContactDetails details) {
        return repository.save(toContact(UUID.randomUUID(), details));
    }

    public Contact replace(UUID id, ContactDetails details) {
        get(id);
        return repository.save(toContact(id, details));
    }

    public void delete(UUID id) {
        if (!repository.deleteById(id)) {
            throw new ContactNotFoundException(id);
        }
    }

    private static Contact toContact(UUID id, ContactDetails details) {
        List<String> phones = details.phoneNumbers().stream()
                .map(ContactService::withoutSeparators)
                .distinct()
                .toList();
        List<String> emails = details.emails() == null
                ? List.of()
                : details.emails().stream().map(String::strip).distinct().toList();
        return new Contact(id, details.firstName().strip(), details.lastName().strip(),
                phones, emails, details.birthday());
    }

    private static String withoutSeparators(String phone) {
        return PHONE_SEPARATORS.matcher(phone).replaceAll("");
    }
}
