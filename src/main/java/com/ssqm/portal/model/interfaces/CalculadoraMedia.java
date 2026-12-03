package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.valueobjects.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import java.util.List;

public interface CalculadoraMedia {
    Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra);

    Nota calcularMediaUnidade(List<NotaAvaliada> notas, int unidade, RegraRecuperacao regra);
}
