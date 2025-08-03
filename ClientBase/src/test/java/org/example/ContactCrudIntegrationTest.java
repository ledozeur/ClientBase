package org.example;

import org.example.entity.Contact;
import org.example.repository.ContactRepository;
import org.example.service.ContactService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ContactCrudIntegrationTest {

    @Autowired
    private ContactService contactService;

    @Autowired
    private ContactRepository contactRepository;

    @BeforeEach
    void setUp() {

        contactRepository.deleteAll();
    }


    @Test
    void createContact_ShouldSaveToDatabase() {
        // Arrange
        Contact contact = new Contact();
        contact.setPhone("+79315851646");
        contact.setEmail("test@example.com");

        // Act
        Contact savedContact = contactService.createContact(contact);

        // Assert
        assertNotNull(savedContact);
        assertNotNull(savedContact.getId());
        assertEquals("+79315851646", savedContact.getPhone());
        assertEquals("medvedev.art@inbox.ru", savedContact.getEmail());


    }


    @Test
    void readContact_WhenExists_ShouldReturnContact() {
        // Arrange
        Contact contact = new Contact();
        contact.setPhone("+79315851646");
        contact.setEmail("medvedev.art@inbox.ru");
        Contact savedContact = contactService.createContact(contact);

        // Act
        Contact foundContact = contactService.getContactById(savedContact.getId());

        // Assert
        assertNotNull(foundContact);
        assertEquals(savedContact.getId(), foundContact.getId());
        assertEquals("+1234567890", foundContact.getPhone());
        assertEquals("medvedev.art@inbox.ru", foundContact.getEmail());
    }


    @Test
    void updateContact_WhenExists_ShouldUpdateInDatabase() {
        // Arrange
        Contact contact = new Contact();
        contact.setPhone("+79315851646");
        contact.setEmail("medvedev.art@inbox.ru");
        Contact savedContact = contactService.createContact(contact);

        Contact updateData = new Contact();
        updateData.setPhone("+9876543210");
        updateData.setEmail("newmail@inbox.ru");

        // Act
        Contact updatedContact = contactService.updateContact(savedContact.getId(), updateData);

        // Assert
        assertNotNull(updatedContact);
        assertEquals(savedContact.getId(), updatedContact.getId());
        assertEquals("+9876543210", updatedContact.getPhone());
        assertEquals("newmail@inbox.ru", updatedContact.getEmail());


    }

    @Test
    void deleteContact_WhenExists_ShouldRemoveFromDatabase() {
        // Arrange
        Contact contact = new Contact();
        contact.setPhone("+79315851646");
        contact.setEmail("medvedev.art@inbox.ru");
        Contact savedContact = contactService.createContact(contact);

        Long contactId = savedContact.getId();
        assertTrue(contactRepository.existsById(contactId));

        // Act
        contactService.deleteContact(contactId);

        // Assert
        assertFalse(contactRepository.existsById(contactId));
        assertEquals(0, contactRepository.count());
    }

}