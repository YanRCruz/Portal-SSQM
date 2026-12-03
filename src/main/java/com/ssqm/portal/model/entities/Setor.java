package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.TipoSetor;

public class Setor extends EntidadeRaiz {

    private final String campusId;
    private final TipoSetor tipoSetor;

    public Setor(String codigo, String campusId, TipoSetor tipoSetor) {
        super(montarId(codigo, campusId, tipoSetor));

        this.campusId = campusId.trim();
        this.tipoSetor = tipoSetor;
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
