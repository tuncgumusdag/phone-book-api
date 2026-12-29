package io.github.celikgumusdag.phonebook.contact.api;

import java.time.LocalDate;
import java.util.List;

import io.github.celikgumusdag.phonebook.contact.domain.ContactDetails;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ContactRequest(
        @Schema(example = "Ada") @NotBlank @Size(max = 100) String firstName,
        @Schema(example = "Lovelace") @NotBlank @Size(max = 100) String lastName,
        @ArraySchema(schema = @Schema(example = "+31 6 0000 0003"))
        @NotEmpty @Size(max = 10) List<@NotNull @Size(max = 40) @Pattern(
                regexp = "\\+[1-9](?:[ ()-]*[0-9]){6,14}",
                message = "must be an international number, such as +31 6 0000 0003") String> phoneNumbers,
        @ArraySchema(schema = @Schema(example = "ada@example.com"))
        @Size(max = 10) List<@NotBlank @Email @Size(max = 254) String> emails,
        @Schema(example = "1990-12-10") @PastOrPresent LocalDate birthday) {

    ContactDetails toDetails() {
        return new ContactDetails(firstName, lastName, phoneNumbers, emails, birthday);
    }
}
