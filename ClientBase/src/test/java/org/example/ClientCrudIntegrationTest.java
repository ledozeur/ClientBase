package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entity.Client;
import org.example.entity.Contact;
import org.example.repository.ClientRepository;
import org.example.repository.ContactRepository;
import org.example.service.ClientService;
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
class ClientCrudIntegrationTest {

    @Autowired
    private ClientService clientService;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {

        clientRepository.deleteAll();
        contactRepository.deleteAll();
    }


    @Test
    void createClient_ShouldSaveToDatabase() {
        // Arrange
        Client client = new Client();
        client.setName("Артём");
        client.setLastName("Медведев");

        Contact contact = new Contact();
        contact.setPhone("+79315851646");
        contact.setEmail("medvedev.art@inbox.ru");
        client.setContact(contact);

        // Act
        Client savedClient = clientService.create(client);

        // Assert
        assertNotNull(savedClient);
        assertNotNull(savedClient.getClientId());
        assertEquals("Артём", savedClient.getName());
        assertEquals("Медведев", savedClient.getLastName());
        assertNotNull(savedClient.getContact());
        assertEquals("+79315851646", savedClient.getContact().getPhone());
        assertEquals("medvedev.art@inbox.ru\"", savedClient.getContact().getEmail());


    }


    @Test
    void readClient_WhenExists_ShouldReturnClient() {
        // Arrange
        Client client = new Client("Артём", "Медведев");
        Client savedClient = clientService.create(client);

        // Act
        Client foundClient = clientService.read(savedClient.getClientId());

        // Assert
        assertNotNull(foundClient);
        assertEquals(savedClient.getClientId(), foundClient.getClientId());
        assertEquals("Артём", foundClient.getName());
        assertEquals("Медведев", foundClient.getLastName());
    }



    @Test
    void getAllClients_ShouldReturnAllClients() {
        // Arrange
        Client client1 = clientService.create(new Client("Иван", "Иванов"));
        Client client2 = clientService.create(new Client("Пётр", "Петров"));
        Client client3 = clientService.create(new Client("Алексей", "Алексеев"));

        // Act
        List<Client> allClients = clientService.getAllClients();

        // Assert
        assertEquals(3, allClients.size());
        assertTrue(allClients.stream().anyMatch(c -> c.getName().equals("Иван")));
        assertTrue(allClients.stream().anyMatch(c -> c.getName().equals("Пётр")));
        assertTrue(allClients.stream().anyMatch(c -> c.getName().equals("Алексей")));
    }



    // UPDATE operations
    @Test
    void updateClient_WhenExists_ShouldUpdateInDatabase() {
        // Arrange
        Client client = new Client("Артём", "Медведев");
        Client savedClient = clientService.create(client);

        Client updateData = new Client();
        updateData.setName("Алексей");
        updateData.setLastName("Алексеев");

        Contact contact = new Contact();
        contact.setPhone("+1234567890");
        contact.setEmail("alexey@mail.ru");
        updateData.setContact(contact);

        // Act
        Client updatedClient = clientService.update(savedClient.getClientId(), updateData);

        // Assert
        assertNotNull(updatedClient);
        assertEquals(savedClient.getClientId(), updatedClient.getClientId());
        assertEquals("Алексей", updatedClient.getName());
        assertEquals("Алексеев", updatedClient.getLastName());
        assertNotNull(updatedClient.getContact());
        assertEquals("+1234567890", updatedClient.getContact().getPhone());
        assertEquals("alexey@mail.ru", updatedClient.getContact().getEmail());


    }



    // DELETE operations
    @Test
    void deleteClient_WhenExists_ShouldRemoveFromDatabase() {
        // Arrange
        Client client = new Client("Артём", "Медведев");
        Client savedClient = clientService.create(client);

        Long clientId = savedClient.getClientId();
        assertTrue(clientRepository.existsById(clientId));

        // Act
        clientService.delete(clientId);

        // Assert
        assertFalse(clientRepository.existsById(clientId));
        assertEquals(0, clientRepository.count());
    }


    }




