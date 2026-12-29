package io.github.celikgumusdag.phonebook.contact.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private final ContactRepository repository = mock(ContactRepository.class);
    private final ContactService service = new ContactService(repository);

    @Test
    void createStripsSpacesAndDropsRepeatedNumbers() {
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        Contact created = service.create(new ContactDetails(" Ada ", "Lovelace",
                List.of("+31 6 0000 0003", "+31-600000003"), null, null));

        assertThat(created.firstName()).isEqualTo("Ada");
        assertThat(created.phoneNumbers()).containsExactly("+31600000003");
        assertThat(created.emails()).isEmpty();
    }

    @Test
    void searchNormalisesPhoneNumbersOnly() {
        service.search("+31 6 0000", 0, 20);
        service.search("van Dijk", 0, 20);

        verify(repository).search("+3160000", 0, 20);
        verify(repository).search("van Dijk", 0, 20);
    }

    @Test
    void deletingAnUnknownContactFails() {
        assertThatThrownBy(() -> service.delete(UUID.randomUUID()))
                .isInstanceOf(ContactNotFoundException.class);
    }
}
