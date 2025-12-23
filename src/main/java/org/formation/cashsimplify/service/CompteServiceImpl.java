package org.formation.cashsimplify.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.formation.cashsimplify.dto.CompteDto;
import org.formation.cashsimplify.entity.Compte;
import org.formation.cashsimplify.entity.CompteCourant;
import org.formation.cashsimplify.entity.CompteEpargne;
import org.formation.cashsimplify.mapper.CompteMapper;
import org.formation.cashsimplify.repository.ClientRepository;
import org.formation.cashsimplify.repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;
    private final ClientService clientService;

    @Override
    public List<CompteDto> findAll() {
        return compteRepository.findAll().stream().map(CompteMapper::toDto).toList();
    }

    @Override
    public Optional<CompteDto> findById(Long id) {
        return compteRepository.findById(id).map(CompteMapper::toDto);
    }

    /*@Override
    public Compte save(Compte compte) {
        return compteRepository.save(compte);
    }*/
    @Override
    @Transactional
    public CompteDto creerCompteCourant(Long clientId, BigDecimal soldeInitial) {
        var client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        CompteCourant compteCourant = new CompteCourant();
        compteCourant.setNumeroCompte(UUID.randomUUID().toString());

        compteCourant.setSolde(soldeInitial != null ? soldeInitial : BigDecimal.ZERO);

        client.ajouterCompte(compteCourant);
        compteRepository.save(compteCourant);
        return CompteMapper.toDto(compteCourant);
    }
    @Override
    @Transactional
    public CompteDto creerCompteEpargne(Long clientId, BigDecimal soldeInitial) {
        var client = clientRepository.findById(clientId).orElseThrow(
                ()-> new IllegalArgumentException("Client introuvable"));
        CompteEpargne compteEpargne = new CompteEpargne();
        compteEpargne.setNumeroCompte(UUID.randomUUID().toString());
        compteEpargne.setSolde(soldeInitial != null ? soldeInitial : BigDecimal.ZERO);

        client.ajouterCompte(compteEpargne);
        compteRepository.save(compteEpargne);
        return CompteMapper.toDto(compteEpargne);

    }

    @Override
    @Transactional
    public List<CompteDto> getComptesByClientId(Long clientId) {
        var client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));
        return client.getComptes().stream().map(CompteMapper ::toDto).toList();
    }

    @Override
    @Transactional
    public void effectuerVirement(Long idSource, Long idDestination, BigDecimal montant) {

        if (montant == null || montant.signum() <= 0) {
            throw new IllegalArgumentException("Le montant du virement doit être positif");
        }

        Compte source = compteRepository.findById(idSource)
                .orElseThrow(() -> new IllegalArgumentException("Compte source introuvable"));

        Compte destination = compteRepository.findById(idDestination)
                .orElseThrow(() -> new IllegalArgumentException("Compte destination introuvable"));

        boolean debite = source.debiter(montant);
        if (!debite) {
            throw new IllegalStateException("Solde insuffisant ou découvert dépassé");
        }
        destination.crediter(montant);

    }
}
