package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.DiaSemana;
import com.ssqm.portal.model.enums.TipoPresenca;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;

public class RegistroAula extends EntidadeRaiz {

    private final String turmaId;
    private LocalDate data;
    private BlocoHorario blocoHorario;
    private String conteudo;
    private final Map<String, RegistroPresenca> presencas;

    public RegistroAula(String turmaId, LocalDate data, BlocoHorario blocoHorario, String conteudo) {
        super(UUID.randomUUID().toString());
        validarObrigatorios(turmaId, data, blocoHorario, conteudo);
        this.turmaId = turmaId.trim();
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
        this.presencas = new HashMap<>();
    }

    private RegistroAula(
            String id,
            Map<String, RegistroPresenca> presencas,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {
        super(id);
        validarObrigatorios(turmaId, data, blocoHorario, conteudo);
        Objects.requireNonNull(presencas, "As presenças não podem ser nulas.");
        validarPresencas(presencas, blocoHorario);
        this.presencas = new HashMap<>(presencas);
        this.turmaId = turmaId.trim();
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
    }

    public static RegistroAula recriar(
            String id,
            Map<String, RegistroPresenca> presencas,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {
        return new RegistroAula(id, presencas, turmaId, data, blocoHorario, conteudo);
    }

    public int getQtePresencas(String matriculaTurmaId) {
        return Math.max(0, getQuantidadeAulas() - getQteFaltasComputaveis(matriculaTurmaId));
    }

    public int getQteFaltasTotais(String matriculaTurmaId) {
        RegistroPresenca r = presencas.get(matriculaTurmaId);
        return r == null ? 0 : r.getQuantidadeFaltas();
    }

    public int getQteFaltasJustificadas(String matriculaTurmaId) {
        RegistroPresenca r = presencas.get(matriculaTurmaId);
        return r != null && r.getTipo() == TipoPresenca.FALTA_JUSTIFICADA ? r.getQuantidadeFaltas() : 0;
    }

    public int getQteFaltasComputaveis(String matriculaTurmaId) {
        return getQteFaltasTotais(matriculaTurmaId) - getQteFaltasJustificadas(matriculaTurmaId);
    }

    public int getQuantidadeAulas() {
        return blocoHorario.getQteAulas();
    }

    public void alterarBloco(BlocoHorario novoBloco) {
        Objects.requireNonNull(novoBloco);
        if (novoBloco.getQteAulas() < getMaiorQuantidadeDeFaltas()) {
            throw new IllegalArgumentException("O novo bloco não pode ter menos aulas que as faltas já registradas.");
        }
        blocoHorario = novoBloco;
    }

    public void alterarData(LocalDate novaData) {
        data = Objects.requireNonNull(novaData);
    }

    public void alterarConteudo(String novoConteudo) {
        conteudo = Objects.requireNonNull(novoConteudo);
    }

    public void registrarPresenca(String matriculaTurmaId, RegistroPresenca registro) {
        if (matriculaTurmaId == null || matriculaTurmaId.trim().isEmpty() || registro == null) {
            throw new IllegalArgumentException("Os dados da presença não podem ser nulos ou vazios.");
        }
        if (registro.getQuantidadeFaltas() > getQuantidadeAulas()) {
            throw new IllegalArgumentException("A quantidade de faltas não pode superar a quantidade de aulas do registro.");
        }
        presencas.put(matriculaTurmaId.trim(), registro);
    }

    public void adicionarChamada(Map<String, RegistroPresenca> chamada) {
        Objects.requireNonNull(chamada, "A chamada não pode ser nula.");
        for (Map.Entry<String, RegistroPresenca> entrada : chamada.entrySet()) {
            registrarPresenca(entrada.getKey(), entrada.getValue());
        }
    }

    public void removerPresenca(String matriculaTurmaId) {
        presencas.remove(matriculaTurmaId);
    }

    public BlocoHorario getBlocoHorario() {
        return blocoHorario;
    }

    public HorarioAula getHorarioAula() {
        return new HorarioAula(blocoHorario, DiaSemana.converterDoIngles(data.getDayOfWeek()));
    }

    public Optional<RegistroPresenca> getRegistroPresenca(String matriculaTurmaId) {
        return Optional.ofNullable(presencas.get(matriculaTurmaId));
    }

    public Map<String, RegistroPresenca> getPresencas() {
        return Map.copyOf(presencas);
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

    private static void validarObrigatorios(
            String turmaId, LocalDate data, BlocoHorario blocoHorario, String conteudo) {
        if (turmaId == null
                || turmaId.trim().isEmpty()
                || data == null
                || blocoHorario == null
                || conteudo == null) {
            throw new IllegalArgumentException("Os dados obrigatórios não podem ser nulos.");
        }
    }


    private static void validarPresencas(Map<String, RegistroPresenca> presencas, BlocoHorario blocoHorario) {
        for (Map.Entry<String, RegistroPresenca> entrada : presencas.entrySet()) {
            if (entrada.getKey() == null || entrada.getKey().trim().isEmpty() || entrada.getValue() == null) {
                throw new IllegalArgumentException("A chamada contém uma matrícula ou presença inválida.");
            }
            if (entrada.getValue().getQuantidadeFaltas() > blocoHorario.getQteAulas()) {
                throw new IllegalArgumentException("Uma presença contém mais faltas que a quantidade de aulas do bloco.");
            }
        }
    }

    private int getMaiorQuantidadeDeFaltas() {
        int maior = 0;
        for (RegistroPresenca r : presencas.values()) {
            if (r.getQuantidadeFaltas() > maior) {
                maior = r.getQuantidadeFaltas();
            }
        }
        return maior;
    }
}