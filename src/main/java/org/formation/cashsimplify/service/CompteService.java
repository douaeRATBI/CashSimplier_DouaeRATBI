package org.formation.cashsimplify.service;

import org.formation.cashsimplify.dto.CompteDto;
import org.formation.cashsimplify.entity.Compte;
import org.formation.cashsimplify.entity.CompteCourant;
import org.formation.cashsimplify.entity.CompteEpargne;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CompteService {
    List<CompteDto> findAll();
    Optional<CompteDto> findById(Long id);
    //Compte save(Compte compte);
    void effectuerVirement(Long idSource, Long idDestination, BigDecimal montant);
    public CompteDto creerCompteCourant(Long clientId, BigDecimal soldeInitial) ;
    public CompteDto creerCompteEpargne(Long clientId, BigDecimal soldeInitial) ;
    List<CompteDto> getComptesByClientId(Long clientId);
    }
