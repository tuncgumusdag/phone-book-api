package io.github.celikgumusdag.phonebook.contact.api;

import java.net.URI;
import java.util.UUID;

import io.github.celikgumusdag.phonebook.contact.domain.Contact;
import io.github.celikgumusdag.phonebook.contact.domain.ContactService;
import io.github.celikgumusdag.phonebook.contact.domain.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/contacts")
@Tag(name = "Contacts")
class ContactController {

    private final ContactService service;

    ContactController(ContactService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List contacts, or search them by name, phone number or email")
    PageResult<Contact> search(
            @RequestParam(name = "q", required = false) @Size(max = 100) String query,
            @RequestParam(name = "page", defaultValue = "0") @Min(0) @Max(100000) int page,
            @RequestParam(name = "size", defaultValue = "20") @Min(1) @Max(100) int size) {
        return service.search(query, page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one contact")
    Contact get(@PathVariable("id") UUID id) {
        return service.get(id);
    }

    @PostMapping
    @Operation(summary = "Add a contact")
    ResponseEntity<Contact> create(@Valid @RequestBody ContactRequest request) {
        Contact created = service.create(request.toDetails());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace a contact")
    Contact replace(@PathVariable("id") UUID id, @Valid @RequestBody ContactRequest request) {
        return service.replace(id, request.toDetails());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a contact")
    void delete(@PathVariable("id") UUID id) {
        service.delete(id);
    }
}
