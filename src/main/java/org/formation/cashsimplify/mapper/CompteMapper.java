package org.formation.cashsimplify.mapper;

import org.formation.cashsimplify.dto.CompteDto;
import org.formation.cashsimplify.entity.Compte;
import org.formation.cashsimplify.entity.CompteCourant;


// Mapper pour convertir une entité Compte en DTO CompteDto
public class CompteMapper {
    public static CompteDto toDto(Compte compte) {
        return new CompteDto(
                compte.getId(),
                compte.getNumeroCompte(),
                compte.getSolde(),
                compte.getDateOuverture(),
                compte instanceof CompteCourant ? "COURANT" : "EPARGNE"

                );
    }
}
