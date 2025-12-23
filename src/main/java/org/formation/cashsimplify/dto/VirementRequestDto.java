package org.formation.cashsimplify.dto;

import java.math.BigDecimal;

public record VirementRequestDto(
        Long sourceId,
        Long destinationId,
        BigDecimal montant
) {}
