package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;

public class RegistroAula extends Entidade {

    private String turmaId;
    private LocalDate data;
    private BlocoHorario blocoHorario;
    private String conteudo;
    private Map<String, RegistroPresenca> presencas;

    public RegistroAula(
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        super(UUID.randomUUID().toString());

        validarDados(turmaId, data, blocoHorario, conteudo);

        this.turmaId = turmaId;
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
        this.presencas = new HashMap<>();
    }

    private RegistroAula(
            String id,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo,
            Map<String, RegistroPresenca> presencas) {

        super(id);

        Objects.requireNonNull(turmaId, "O turmaId não pode ser nulo.");
        Objects.requireNonNull(data, "A data não pode ser nula.");
        Objects.requireNonNull(blocoHorario, "O bloco horário não pode ser nulo.");
        Objects.requireNonNull(conteudo, "O conteúdo não pode ser nulo.");
        Objects.requireNonNull(presencas, "O mapa de presenças não pode ser nulo.");

        this.turmaId = turmaId;
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
        this.presencas = new HashMap<>(presencas);
    }

    public static RegistroAula recriar(
            String id,
            Map<String, RegistroPresenca> presencas,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        Objects.requireNonNull(id, "O id não pode ser nulo.");
        Objects.requireNonNull(presencas, "O mapa de presenças não pode ser nulo.");
        Objects.requireNonNull(turmaId, "O turmaId não pode ser nulo.");
        Objects.requireNonNull(data, "A data não pode ser nula.");
        Objects.requireNonNull(blocoHorario, "O bloco horário não pode ser nulo.");
        Objects.requireNonNull(conteudo, "O conteúdo não pode ser nulo.");

        return new RegistroAula(
                id,
                turmaId,
                data,
                blocoHorario,
                conteudo,
                presencas
        );
    }

    private void validarDados(
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        Objects.requireNonNull(turmaId, "O turmaId não pode ser nulo.");
        Objects.requireNonNull(data, "A data não pode ser nula.");
        Objects.requireNonNull(blocoHorario, "O bloco horário não pode ser nulo.");
        Objects.requireNonNull(conteudo, "O conteúdo não pode ser nulo.");

        if (turmaId.isBlank()) {
            throw new IllegalArgumentException("O turmaId não pode ser vazio.");
        }

        if (conteudo.contains(";") || conteudo.contains(":")) {
            throw new IllegalArgumentException("O conteúdo não pode conter ';' ou ':' porque esses caracteres são reservados para a persistência."
            );
        }
    }

    public int getQtePresencas(String matriculaTurmaId) {

        RegistroPresenca registro = presencas.get(matriculaTurmaId);

        if (registro == null) {
            return 0;
        }

        return getQuantidadeAulas() - getQteFaltasComputaveis(matriculaTurmaId);
    }

    public int getQteFaltasTotais(String matriculaTurmaId) {

        RegistroPresenca registro = presencas.get(matriculaTurmaId);

        if (registro == null) {
            return 0;
        }

        return registro.getQuantidadeFaltas();
    }

    public int getQteFaltasJustificadas(String matriculaTurmaId) {

        RegistroPresenca registro = presencas.get(matriculaTurmaId);

        if (registro == null) {
            return 0;
        }

        if (registro.getTipo() == com.ssqm.portal.model.enums.TipoPresenca.FALTA_JUSTIFICADA) {
            return registro.getQuantidadeFaltas();
        }

        return 0;
    }

    public int getQteFaltasComputaveis(String matriculaTurmaId) {

        int faltasTotais = getQteFaltasTotais(matriculaTurmaId);
        int faltasJustificadas = getQteFaltasJustificadas(matriculaTurmaId);

        return faltasTotais - faltasJustificadas;
    }

    public int getQuantidadeAulas() {
        return blocoHorario.getQteAulas();
    }

    public void alterarBloco(BlocoHorario novoBloco) {

        Objects.requireNonNull(novoBloco, "O novo bloco horário não pode ser nulo.");

        int faltasRegistradas = getMaiorQuantidadeDeFaltas();

        if (novoBloco.getQteAulas() < faltasRegistradas) {
            throw new IllegalArgumentException("A quantidade de aulas do novo bloco não pode ser menor que as faltas já registradas.");
        }

        this.blocoHorario = novoBloco;
    }

    public void alterarData(LocalDate novaData) {

        Objects.requireNonNull(novaData, "A nova data não pode ser nula.");

        this.data = novaData;
    }

    public void alterarConteudo(String novoConteudo) {

        Objects.requireNonNull(novoConteudo, "O novo conteúdo não pode ser nulo.");

        if (novoConteudo.contains(";") || novoConteudo.contains(":")) {
            throw new IllegalArgumentException("O conteúdo não pode conter ';' ou ':' porque esses caracteres são reservados para a persistência.");
        }

        this.conteudo = novoConteudo;
    }

    public void registrarPresenca(String matriculaTurmaId, RegistroPresenca registro) {

        Objects.requireNonNull(matriculaTurmaId, "O id da matrícula da turma não pode ser nulo.");
        Objects.requireNonNull(registro, "O registro de presença não pode ser nulo.");
        presencas.put(matriculaTurmaId, registro);
    }

    public void adicionarChamada(Map<String, RegistroPresenca> chamada) {

        Objects.requireNonNull(chamada,"A chamada não pode ser nula.");

        for (Map.Entry<String, RegistroPresenca> entrada : chamada.entrySet()) {
            registrarPresenca(entrada.getKey(), entrada.getValue());
        }
    }

    public void removerPresenca(String matriculaTurmaId) {

        Objects.requireNonNull(matriculaTurmaId, "O id da matrícula da turma não pode ser nulo.");

        presencas.remove(matriculaTurmaId);
    }

    public BlocoHorario getBlocoHorario() {
        return blocoHorario;
    }

    public Optional<RegistroPresenca> getRegistroPresenca(
            String matriculaTurmaId) {

        Objects.requireNonNull(matriculaTurmaId, "O id da matrícula da turma não pode ser nulo.");

        return Optional.ofNullable(presencas.get(matriculaTurmaId));
    }

    public Map<String, RegistroPresenca> getPresencas() {
        return Collections.unmodifiableMap(presencas);
    }

    public String getTurmaId() {
        return turmaId;
    }

    public LocalDate getData() {
        return data;
    }

    public String getConteudo() {
        return conteudo;
    }

    private int getMaiorQuantidadeDeFaltas() {

        int maiorQuantidade = 0;

        for (RegistroPresenca registro : presencas.values()) {

            if (registro.getQuantidadeFaltas() > maiorQuantidade) {
                maiorQuantidade = registro.getQuantidadeFaltas();
            }
        }

        return maiorQuantidade;
    }
}