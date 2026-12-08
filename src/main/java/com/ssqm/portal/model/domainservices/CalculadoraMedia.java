package com.ssqm.portal.model.domainservices;

import java.util.List;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;

public interface CalculadoraMedia {
    Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra);
    Nota calcularMediaUnidade(List<NotaAvaliada> notas, int unidade, RegraRecuperacao regra);
}
