package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.LancamentoNotasNav;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasController implements ControllerParametrizado<LancamentoNotasNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId, codigoTurma;

    public LancamentoNotasController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public List<Object[]> getRelacaoNotas() {
        return Arrays.asList(
                new Object[]{"V", 4.6, 1.23, 9.7},
                new Object[]{"W", 4.7, 5.8, 6.9},
                new Object[]{"X", 10.0, 9.54, 10.0},
                new Object[]{"Y", 4.0, 100.0, -3.0},
                new Object[]{"Z", 0.77, 9.23, -10.0}
        );
    }

    public void avisarErroPapel() {
        exibidor.exibirAviso("Samantha, como que você chegou aqui?", "É só para docentes aqui, sabia decisão em cancelar!!");
        encerrar();
    }

    public void avisarDesvioFuncao() {
        exibidor.exibirAviso("Querida Samantha, isso é um desvio de função!", "Só quem pode lançar notas são docentes, e você não é uma...");
        encerrar();
    }

    public void avisarDocenteAusenciaPreenchimento() {
        exibidor.exibirInfo("Caríssimo(a) docente, deseja mesmo sair sem alterar nada?", "Para isso, basta clicar no botão \"cancelar\" ao lado.");
    }

    private void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.LANCAMENTO_NOTAS);
    }

    @Override
    public Class<LancamentoNotasNav> tipoParametro() {
        return LancamentoNotasNav.class;
    }

    @Override
    public void aoReceberParametro(LancamentoNotasNav parametro) {
        turmaId = parametro.turmaId();
        codigoTurma = parametro.codigoTurma();
    }
}
