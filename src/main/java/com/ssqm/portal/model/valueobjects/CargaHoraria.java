package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.util.Objects;

public record CargaHoraria(
        Duration chObrigatoria,
        Duration chOptativa,
        Duration chEletiva,
        Duration chAtividadesComplementares,
        Duration chPraticaProfissional,
        Duration chEstagioSupervisionado,
        Duration chExtensao
) {
    public CargaHoraria {
        Objects.requireNonNull(chObrigatoria, "A carga obrigatória não pode ser nula.");
        Objects.requireNonNull(chOptativa, "A carga optativa não pode ser nula.");
        Objects.requireNonNull(chEletiva, "A carga eletiva não pode ser nula.");
        Objects.requireNonNull(chAtividadesComplementares, "A carga de atividades complementares não pode ser nula.");
        Objects.requireNonNull(chPraticaProfissional, "A carga de prática profissional não pode ser nula.");
        Objects.requireNonNull(chEstagioSupervisionado, "A carga de estágio não pode ser nula.");
        Objects.requireNonNull(chExtensao, "A carga de extensão não pode ser nula.");

        if (chObrigatoria.isNegative()
                || chOptativa.isNegative()
                || chEletiva.isNegative()
                || chAtividadesComplementares.isNegative()
                || chPraticaProfissional.isNegative()
                || chEstagioSupervisionado.isNegative()
                || chExtensao.isNegative()) {
            throw new IllegalArgumentException("As cargas horárias não podem ser negativas.");
        }
    }

    public Duration getTotal() {
        return chObrigatoria
                .plus(chOptativa)
                .plus(chEletiva)
                .plus(chAtividadesComplementares)
                .plus(chPraticaProfissional)
                .plus(chEstagioSupervisionado)
                .plus(chExtensao);
    }
}