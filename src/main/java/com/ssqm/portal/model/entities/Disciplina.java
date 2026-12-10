package com.ssqm.portal.model.entities;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;

public final class Disciplina extends EntidadeRaiz implements Inativavel, Lecionavel {

    private final String nome;
    private final String departamentoId;
    private final AreaConhecimento area;
    private final int creditos;
    private final Duration cargaHoraria;
    private final String ementaResumo;
    private boolean ativo;
    private final List<Assunto> assuntos;
    private final TipoSistemaAvaliacao sistemaAvaliacao;

    public Disciplina(
            String codigo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            TipoSistemaAvaliacao sistemaAvaliacao
    ) {
        this(codigo, nome, departamentoId, area, creditos, cargaHoraria, ementaResumo, true, List.of(), sistemaAvaliacao);
    }

    private Disciplina(
            String id,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            boolean ativo,
            List<Assunto> assuntos,
            TipoSistemaAvaliacao sistemaAvaliacao
        ) {
        super(normalizarCodigo(id));
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (departamentoId == null || departamentoId.isBlank()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        Objects.requireNonNull(area, "A área de conhecimento não pode ser nula.");
        Objects.requireNonNull(cargaHoraria, "A carga horária não pode ser nula.");
        Objects.requireNonNull(ementaResumo, "A ementa resumida não pode ser nula.");
        Objects.requireNonNull(sistemaAvaliacao, "O sistema de avaliação não pode ser nulo.");
        if (creditos < 0 || cargaHoraria.isNegative() || cargaHoraria.isZero()) {
            throw new IllegalArgumentException("Créditos e carga horária devem ser válidos.");
        }

        this.nome = nome.trim();
        this.departamentoId = departamentoId.trim();
        this.area = area;
        this.creditos = creditos;
        this.cargaHoraria = cargaHoraria;
        this.ementaResumo = ementaResumo.trim();
        this.ativo = ativo;
        this.assuntos = new ArrayList<>(assuntos);
        this.sistemaAvaliacao = sistemaAvaliacao;
    }

    public static Disciplina recriar(
            String id,
            boolean ativo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            List<Assunto> assuntos,
            TipoSistemaAvaliacao sistemaAvaliacao
    ) {
        if (assuntos == null) {
            throw new IllegalArgumentException("A lista de assuntos não pode ser nula.");
        }

        List<Assunto> copia = new ArrayList<>(assuntos);
        ordenarAssuntos(copia);

        return new Disciplina(
                id,
                nome,
                departamentoId,
                area,
                creditos,
                cargaHoraria,
                ementaResumo,
                ativo,
                copia,
                sistemaAvaliacao
        );
    }

    public void addAssunto(Assunto assunto) {
        Objects.requireNonNull(assunto, "O assunto não pode ser nulo.");
        for (Assunto assuntoAtual : assuntos) {
            if (assuntoAtual.ordem() == assunto.ordem()) {
                throw new IllegalArgumentException("Já existe assunto com essa ordem.");
            }
        }
        assuntos.add(assunto);
        ordenarAssuntos(assuntos);
    }

    public void removeAssunto(int ordem) {
        boolean removido = false;
        for (int i = 0; i < assuntos.size(); i++) {
            if (assuntos.get(i).ordem() == ordem) {
                assuntos.remove(i);
                removido = true;
                break;
            }
        }
        if (!removido) {
            throw new IllegalArgumentException("Não existe assunto com a ordem informada.");
        }
    }

    public Duration getCargaHorariaAssuntos() {
        Duration total = Duration.ZERO;
        for (Assunto assunto : assuntos) {
            total = total.plus(assunto.cargaHorariaEstimada());
        }
        return total;
    }

    private static void ordenarAssuntos(List<Assunto> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(i).ordem() > lista.get(j).ordem()) {
                    Assunto temporario = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temporario);
                }
            }
        }
    }

    private static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        String valor = codigo.trim().toUpperCase();
        if (!valor.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código deve ter de 2 a 10 caracteres alfanuméricos.");
        }
        return valor;
    }

    public String getNome() {
        return nome;
    }

    public String getDepartamentoId() {
        return departamentoId;
    }

    public AreaConhecimento getArea() {
        return area;
    }

    public int getCreditos() {
        return creditos;
    }

    public Duration getCargaHoraria() {
        return cargaHoraria;
    }

    public String getEmentaResumo() {
        return ementaResumo;
    }

    public List<Assunto> getAssuntos() {
        return List.copyOf(assuntos);
    }

    public TipoSistemaAvaliacao getSistemaAvaliacao() {
        return sistemaAvaliacao;
    }

    public String getCodigo() {
        return getId();
    }

    @Override
    public String identificador() {
        return getId();
    }

    @Override
    public AreaConhecimento areaConhecimento() {
        return area;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }
}