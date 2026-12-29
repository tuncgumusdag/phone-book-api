package io.github.celikgumusdag.phonebook.contact.persistence;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

interface SpringDataContactRepository extends JpaRepository<ContactEntity, UUID> {

    @Query("""
            select c from ContactEntity c
            where lower(concat(c.firstName, ' ', c.lastName)) like lower(:pattern) escape '!'
               or c.id in (select p.id from ContactEntity p join p.phoneNumbers n
                           where n like :pattern escape '!')
               or c.id in (select e.id from ContactEntity e join e.emails a
                           where lower(a) like lower(:pattern) escape '!')
            """)
    Page<ContactEntity> search(@Param("pattern") String pattern, Pageable pageable);
}
