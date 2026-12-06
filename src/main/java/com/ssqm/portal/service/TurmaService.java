
package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaService {

    private final TurmaDAO turmaDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final PresencaDAO presencaDAO;
    private final AutorizacaoService autorizacaoService;

    public TurmaService(
            TurmaDAO turmaDAO,
            DisciplinaDAO disciplinaDAO,
            PapelInstitucionalDAO papelInstitucionalDAO,
            PresencaDAO presencaDAO,
            AutorizacaoService autorizacaoService) {

        if (turmaDAO == null || disciplinaDAO == null || papelInstitucionalDAO == null
            || presencaDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Todos os DAOs e o serviço de autorização devem ser informados.");
        }

        this.turmaDAO = turmaDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.presencaDAO = presencaDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Turma criarTurma(
            TipoTurma tipoTurma,
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao) {

        autorizacaoService.exigirSessaoAtiva();

        if (tipoTurma == null || periodo == null || docentesId == null || horarios == null) {
            throw new IllegalArgumentException("Tipo, período, docentes e horários devem ser informados.");
        }

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da turma deve ser informado.");
        }

        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina deve ser informada.");
        }

        if (turmaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Já existe uma turma com o código informado.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível criar turma para uma disciplina inativa.");
        }

        if (horarios.isEmpty()) {
            throw new IllegalArgumentException("A turma deve possuir pelo menos um horário.");
        }

        validarHorariosDaTurma(horarios);

        Set<String> docentes = new HashSet<>(docentesId);

        for (String docenteId : docentes) {
            Docente docente = obterDocente(docenteId);

            validarDocenteParaDisciplina(docente, disciplina);
            validarChoqueHorario(docenteId, periodo, horarios, null);
        }
        Turma turma;

        if (tipoTurma == TipoTurma.TEORICA) {
            if (turmaPaiId != null && !turmaPaiId.trim().isEmpty()) {
                throw new IllegalArgumentException("Turma teórica não deve possuir turma-pai.");
            }

            turma = Turma.criarTeorica(
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios,
                    regraRecuperacao);

        } else if (tipoTurma == TipoTurma.PRATICA) {
            Turma turmaPai = obterTurma(turmaPaiId);
            turma = Turma.criarPratica(
                    turmaPai.getId(),
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios);

        } else {
            throw new IllegalArgumentException("Tipo de turma inválido.");
        }
        turmaDAO.salvar(turma);
        return turma;
    }

    public void alocarDocente(String turmaId, String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível alocar docente em uma turma encerrada ou cancelada.");
        }

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }

        String idNormalizado = docenteId.trim();

        if (turma.getDocentesId().contains(idNormalizado)) {
            throw new IllegalArgumentException("O docente já está alocado nesta turma.");
        }

        Docente docente = obterDocente(idNormalizado);
        Disciplina disciplina = obterDisciplina(turma.getDisciplinaId());

        validarDocenteParaDisciplina(docente, disciplina);
        validarChoqueHorario(idNormalizado, turma.getPeriodo(),turma.getHorarios(),turma.getId());

        turma.adicionarDocente(idNormalizado);
        turmaDAO.atualizar(turma);
    }

    public RegistroAula registrarAulaDiario(
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível registrar aula em uma turma encerrada ou cancelada.");
        }

        if (data == null || blocoHorario == null || conteudo == null) {
            throw new IllegalArgumentException("Data, bloco de horário e conteúdo devem ser informados.");
        }

        if (presencaDAO.buscarPorTurmaEData(turma.getId(), data).isPresent()) {
            throw new IllegalArgumentException("Já existe registro de aula para esta turma na data informada.");
        }

        RegistroAula registro = new RegistroAula(turma.getId(),data, blocoHorario, conteudo);

        HorarioAula horarioDoRegistro = registro.getHorarioAula();
        boolean horarioEncontrado = false;

        for (HorarioAula horario : turma.getHorarios()) {
            if (horario.equals(horarioDoRegistro)) {
                horarioEncontrado = true;
                break;
            }
        }

        if (!horarioEncontrado) {
            throw new IllegalArgumentException("O bloco informado não corresponde ao horário cadastrado para a turma.");
        }
        presencaDAO.salvar(registro);

        if (turma.getStatus() == StatusTurma.ABERTA) {
            turma.iniciarTurma();
            turmaDAO.atualizar(turma);
        }
        return registro;
    }

    public void encerrarTurma(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Uma turma cancelada não pode ser encerrada.");
        }

        if (turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A turma já está encerrada.");
        }
        turma.encerrarTurma();
        turmaDAO.atualizar(turma);
    }

    public List<Turma> listarTurmasPorDocente(String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }
        obterDocente(docenteId.trim());
        return new ArrayList<>(turmaDAO.listarPorDocente(docenteId.trim()));
    }

    public List<Turma> listarTurmasPorPeriodo(PeriodoLetivo periodo) {

        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo deve ser informado.");
        }

        return new ArrayList<>(turmaDAO.listarPorPeriodo(periodo));
    }

    private Turma obterTurma(String turmaId) {
        if (turmaId == null || turmaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador da turma deve ser informado.");
        }

        Optional<Turma> resultado = turmaDAO.buscarPorId(turmaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Turma não encontrada.");
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorId(disciplinaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada.");
        }

        return resultado.get();
    }

    private Docente obterDocente(String docenteId) {
        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do docente deve ser informado.");
        }

        List<Docente> docentes = papelInstitucionalDAO.listarApenasDocentes();

        for (Docente docente : docentes) {
            if (docente.getId().equals(docenteId.trim())) {

                if (!docente.isAtivo()) {
                    throw new IllegalArgumentException("O docente informado não está ativo.");
                }
                return docente;
            }
        }

        throw new IllegalArgumentException("Docente não encontrado.");
    }

    private void validarDocenteParaDisciplina(Docente docente, Disciplina disciplina) {
        if (!docente.isHabilitadoPara(disciplina)) {
            throw new IllegalArgumentException("O docente não possui habilitação ativa para lecionar esta disciplina.");
        }
    }

    private void validarChoqueHorario(
            String docenteId,
            PeriodoLetivo periodo,
            Set<HorarioAula> horariosNovos,
            String turmaIgnoradaId) {

        List<Turma> turmasDoDocente = turmaDAO.listarPorDocente(docenteId);

        for (Turma outraTurma : turmasDoDocente) {
            if (turmaIgnoradaId != null && outraTurma.getId().equals(turmaIgnoradaId)) {
                continue;
            }

            if (!outraTurma.getPeriodo().equals(periodo) || outraTurma.getStatus() == StatusTurma.CANCELADA || outraTurma.getStatus() == StatusTurma.CONCLUIDA) {
                continue;
            }

            for (HorarioAula horarioNovo : horariosNovos) {
                for (HorarioAula horarioExistente : outraTurma.getHorarios()) {
                    if (horarioNovo.isConflitante(horarioExistente)) {
                        throw new IllegalArgumentException("O docente já possui turma em horário conflitante neste período.");
                    }
                }
            }
        }
    }

    private void validarHorariosDaTurma(Set<HorarioAula> horarios) {
        List<HorarioAula> lista = new ArrayList<>(horarios);

        for (int i=0; i <lista.size(); i++) {
            for (int j= i+1; j <lista.size(); j++) {
                if (lista.get(i).isConflitante(lista.get(j))) {
                    throw new IllegalArgumentException("A turma possui horários conflitantes entre si.");
                }
            }
        }
    }
}
