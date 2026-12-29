package io.github.celikgumusdag.phonebook;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "io.github.celikgumusdag.phonebook", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    @ArchTest
    static final ArchRule domainStandsAlone = noClasses()
            .that().resideInAPackage("..contact.domain..")
            .should().dependOnClassesThat()
            .resideInAnyPackage("..contact.api..", "..contact.persistence..", "..web..", "..config..",
                    "jakarta.persistence..", "org.springframework.web..", "org.springframework.data..");

    @ArchTest
    static final ArchRule apiDoesNotReachStorage = noClasses()
            .that().resideInAPackage("..contact.api..")
            .should().dependOnClassesThat().resideInAPackage("..contact.persistence..");
}
