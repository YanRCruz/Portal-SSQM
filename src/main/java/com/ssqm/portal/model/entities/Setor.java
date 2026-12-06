package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.TipoSetor;

public final class Setor extends UnidadeInstitucional {

    private final String campusId;
    private final TipoSetor tipoSetor;

    public Setor(String codigo, String campusId, TipoSetor tipoSetor) {
        super(montarId(codigo, campusId, tipoSetor), tipoSetor.getNomeOficial(), codigo, true);

        this.campusId = campusId.trim();
        this.tipoSetor = tipoSetor;
    }

    public static Setor recriar(String id, String campusId, TipoSetor tipoSetor) {
        if (id == null || campusId == null || tipoSetor == null) {
            throw new IllegalArgumentException("Os dados do setor não podem ser nulos.");
        }
        String marcador = "_" + tipoSetor.name() + "_";
        int posicao = id.lastIndexOf(marcador);
        if (posicao < 0 || !id.substring(0, posicao).equals(campusId)) {
            throw new IllegalArgumentException("O identificador do setor é inválido.");
        }
        String codigo = id.substring(posicao + marcador.length());
        Setor setor = new Setor(codigo, campusId, tipoSetor);
        if (!setor.getId().equals(id)) {
            throw new IllegalArgumentException("O identificador do setor não corresponde aos dados.");
        }
        return setor;
    }

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.SETOR;
    }

    public String getCampusId() {
        return this.campusId;
    }

    public TipoSetor getTipoSetor() {
        return this.tipoSetor;
    }

    private static String montarId(String codigo, String campusId, TipoSetor tipoSetor) {
        if (codigo == null || campusId == null || campusId.trim().isEmpty() || tipoSetor == null) {
            throw new IllegalArgumentException("Os dados do setor nao podem ser nulos ou vazios.");
        }

        String codigoNormalizado = codigo.trim().toUpperCase();

        if (!codigoNormalizado.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O codigo deve ter de 2 a 10 caracteres alfanumericos.");
        }

        return campusId.trim() + "_" + tipoSetor.name() + "_" + codigoNormalizado;
    }
}
