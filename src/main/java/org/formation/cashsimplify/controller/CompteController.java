package org.formation.cashsimplify.controller;

import lombok.RequiredArgsConstructor;
import org.formation.cashsimplify.dto.CompteDto;
import org.formation.cashsimplify.service.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/comptes")
@RequiredArgsConstructor
public class CompteController {

    public final CompteService compteService;

    // donne la liste de tous les comptes existants
    @GetMapping
    public List<CompteDto> gettAllComptes() {
        return compteService.findAll();
    }
    // donne un compte par son id
    @GetMapping("/{id}")
    public ResponseEntity<CompteDto> getCompteById(@PathVariable Long id) {
        CompteDto compteDto = compteService.findById(id).orElseThrow(() -> new IllegalArgumentException("Compte introuvable avec id " + id));
        return ResponseEntity.ok(compteDto);
    }


}
