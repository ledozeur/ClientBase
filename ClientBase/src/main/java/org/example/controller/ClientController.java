package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.entity.Client;
import org.example.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Clients", description = "API для работы с клиентами")
public class ClientController {
    
    private final ClientService clientService;
    
    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }
    
    @GetMapping
    @Operation(summary = "Получить всех клиентов")
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }
    
    @GetMapping("/{clientId}")
    @Operation(summary = "Получить клиента по ID")
    public ResponseEntity<Client> getClientById(@PathVariable Long clientId) {
        Client client = clientService.read(clientId);
        return ResponseEntity.ok(client);
    }
    
    @PostMapping
    @Operation(summary = "Создать нового клиента")
    public ResponseEntity<Client> createClient(@Valid @RequestBody Client client) {
        Client createdClient = clientService.create(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdClient);
    }
    
    @PutMapping("/{clientId}")
    @Operation(summary = "Обновить клиента")
    public ResponseEntity<Client> updateClient(
            @PathVariable Long clientId,
            @Valid @RequestBody Client client) {
        Client updatedClient = clientService.update(clientId, client);
        return ResponseEntity.ok(updatedClient);
    }
    
    @DeleteMapping("/{clientId}")
    @Operation(summary = "Удалить клиента")
    public ResponseEntity<Void> deleteClient(@PathVariable Long clientId) {
        clientService.delete(clientId);
        return ResponseEntity.noContent().build();
    }
} 