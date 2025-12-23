package org.formation.cashsimplify.controller;

import lombok.RequiredArgsConstructor;
import org.formation.cashsimplify.dto.VirementRequestDto;
import org.formation.cashsimplify.service.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/virements")
@RequiredArgsConstructor
public class VirementController {

    private final CompteService compteService;

    // transferer de l'argent d'un compte a un autre
    @PostMapping
    public ResponseEntity<String> effectuerVirement(@RequestBody VirementRequestDto  dto) {
        compteService.effectuerVirement(dto.sourceId(), dto.destinationId(), dto.montant());
        return ResponseEntity.ok("Virement effectué avec succès");
    }
}
