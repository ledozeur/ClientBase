package org.example.service;

import org.example.entity.Client;
import org.example.entity.Contact;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClientService {
    
    private final ClientRepository clientRepository;
    
    @Autowired
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    
    public Client create(Client client) {
        return clientRepository.save(client);
    }
    
    public Client read(Long clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент с таким ID не найден: " + clientId));
    }
    
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
    
    public Client update(Long clientId, Client clientDetails) {
        Client existingClient = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент с таким ID не найден: " + clientId));
        
        existingClient.setName(clientDetails.getName());
        existingClient.setLastName(clientDetails.getLastName());
        
        if (clientDetails.getContact() != null) {
            Contact contact = existingClient.getContact();
            if (contact == null) {
                contact = new Contact();
                existingClient.setContact(contact);
            }
            contact.setPhone(clientDetails.getContact().getPhone());
            contact.setEmail(clientDetails.getContact().getEmail());
        }
        
        return clientRepository.save(existingClient);
    }
    
    public void delete(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new ResourceNotFoundException("Клиент с таким ID не найден: " + clientId);
        }
        clientRepository.deleteById(clientId);
    }
} 