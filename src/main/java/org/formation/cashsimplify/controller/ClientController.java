package org.formation.cashsimplify.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.cashsimplify.dto.ClientCreateDto;
import org.formation.cashsimplify.dto.ClientDto;
import org.formation.cashsimplify.dto.ClientUpdateDto;
import org.formation.cashsimplify.dto.CompteDto;
import org.formation.cashsimplify.entity.Compte;
import org.formation.cashsimplify.entity.CompteCourant;
import org.formation.cashsimplify.repository.ClientRepository;
import org.formation.cashsimplify.service.ClientService;
import org.formation.cashsimplify.service.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;
    private final CompteService compteService;
    private final ClientRepository clientRepository;

    // GET
    @GetMapping
    List<ClientDto> getClients() {
        return clientService.findAll();
    }

    // POST
    @PostMapping
    ClientDto save(@RequestBody @Valid ClientCreateDto dto) {
        return clientService.save(dto);
    }

    // GET
    @GetMapping("{id}")
    ResponseEntity<ClientDto> getClient(@PathVariable Long id) {
        return clientService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH
    @PatchMapping("{id}")
    ResponseEntity<ClientDto> updateClient(@PathVariable Long id,
                                           @RequestBody @Valid ClientUpdateDto dto) {
        return clientService.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
    // retourne une liste de comptes de client puisque un client peut avoir plusieurs comptes ( on peut apres limiter a une seul compte epargne et un seul compte courant par client )
    @GetMapping("{clientId}/comptes")
    ResponseEntity<List<CompteDto>> getComptesByClientId(@PathVariable Long clientId) {

        return ResponseEntity.ok(
                compteService.getComptesByClientId(clientId)
        );
    }
    // ici on cree un  compte courant a partir d'un dto d'entite client
    @PostMapping("{clientId}/comptes/courant")
    public ResponseEntity<CompteDto> creerCompteCourant(
            @PathVariable Long clientId,
            @RequestParam(required = false) BigDecimal soldeInitial
    ) {
        CompteDto compteCourant = compteService.creerCompteCourant(clientId, soldeInitial);
        return ResponseEntity.ok(compteCourant);
    }
    // pareil pour le compte epargne
    @PostMapping("{clientId}/comptes/epargne")
    public ResponseEntity<CompteDto> creerCompteEpargne(
            @PathVariable Long clientId,
            @RequestParam(required = false) BigDecimal soldeInitial
    ) {
        CompteDto compteEpargne = compteService.creerCompteEpargne(clientId, soldeInitial);
        return ResponseEntity.ok(compteEpargne);
    }
}

