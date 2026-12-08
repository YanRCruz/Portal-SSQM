package com.ssqm.portal.service;

import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.controller.session.SnapshotSessao;
import com.ssqm.portal.dao.DAOs;
import com.ssqm.portal.exception.infrastructure.AutenticacaoException;
import com.ssqm.portal.model.dto.AlteracaoSenhaDTO;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.dto.CredenciaisLoginDTO;
import com.ssqm.portal.model.entities.*;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.model.enums.TipoSetor;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.TimeUtils;
import com.ssqm.portal.util.ValidadorSenhaUtil;

import java.time.Clock;
import java.time.LocalDate;
import java.util.*;

public class AutenticacaoService {
    private final DAOs daos;
    private final SessaoUsuario sessaoUsuario;
    private final Clock clock;

    public AutenticacaoService(DAOs daos, SessaoUsuario sessaoUsuario, Clock clock) {
        if (daos == null) {
            throw new IllegalArgumentException("objeto DAOs não pode ser null.");
        }

        if (sessaoUsuario == null) {
            throw new IllegalArgumentException("objeto SessaoUsuario não pode ser null.");
        }

        if (clock == null) {
            throw new IllegalArgumentException("objeto Clock não pode ser null.");
        }

        this.daos = daos;
        this.sessaoUsuario = sessaoUsuario;
        this.clock = clock;
    }

    public SnapshotSessao autenticar(CredenciaisLoginDTO credenciais) {
        if (credenciais == null) {
            throw new IllegalArgumentException("As credenciais não podem ser nulas.");
        }

        char[] copiaDaSenha = credenciais.senha().clone();
        try {
            Usuario usuario = buscarUsuarioPorIdentificador(credenciais.identificador())
                    .orElseThrow(() -> new AutenticacaoException("Identificador ou senha inválidos."));

            if (!SecurityUtil.verificarSenha(copiaDaSenha, usuario.getSenhaHash())) {
                throw new AutenticacaoException("Identificador ou senha inválidos.");
            }

            if (!usuario.isAtivo()) {
                throw new AutenticacaoException("Cadastro inativo. Procure a Secretaria para mais informações.");
            }

            List<ContextoAcessoDTO> contextos = encontrarContextos(usuario);
            if (contextos.isEmpty()) {
                throw new AutenticacaoException("Nenhum vínculo encontrado para esse usuário.");
            }

            String nomeExibicao = usuario.getNomeExibir();

            this.sessaoUsuario.iniciarSessaoAutenticada(usuario.getCpf(), nomeExibicao, usuario.isTrocaSenhaPendente(),
                    contextos);

            return this.sessaoUsuario.getSnapshotSessao();
        } finally {
            SecurityUtil.limparSenha(copiaDaSenha);
            credenciais.limparSenha();
        }
    }

    public ContextoAcessoDTO selecionarContexto(ContextoAcessoDTO escolhido) {
        if (escolhido == null) {
            throw new IllegalArgumentException("Contexto escolhido inválido.");
        }

        try {
            sessaoUsuario.selecionarContexto(escolhido);
            return escolhido;
        } catch (IllegalArgumentException e) {
            throw new AutenticacaoException("O contexto escolhido não é compatível com o usuário autenticado.", e);
        }
    }

    public List<ContextoAcessoDTO> selecionarTrocaContexto() {
        try {
            sessaoUsuario.reabrirSelecaoContexto();
            return sessaoUsuario.getSnapshotSessao().contextosDisponiveis();
        } catch (IllegalArgumentException e) {
            throw new AutenticacaoException(e.getMessage(), e);
        }
    }

    public SnapshotSessao alterarSenha(AlteracaoSenhaDTO alteracaoSenhaDTO) {
        if (alteracaoSenhaDTO == null) {
            throw new IllegalArgumentException("O objeto de alteração não pode ser null.");
        }

        SnapshotSessao snapshotSessao = sessaoUsuario.getSnapshotSessao();
        if (snapshotSessao.estado() == EstadoSessao.DESLOGADO) {
            throw new AutenticacaoException("É necessário estar autenticado para trocar a senha.");
        }

        if (!alteracaoSenhaDTO.usuarioCpf().equals(snapshotSessao.usuarioCpf())) {
            throw new AutenticacaoException("Não é permitido alterar senha de outro usuário.");
        }

        char[] senhaAtualCopia = alteracaoSenhaDTO.senhaAtual().clone();
        char[] novaSenhaCopia = alteracaoSenhaDTO.novaSenha().clone();

        try {
            if (Arrays.equals(senhaAtualCopia, novaSenhaCopia)) {
                throw new AutenticacaoException("A nova senha deve ser diferente da atual.");
            }

            Usuario usuario = daos.usuarios().buscarPorCpf(alteracaoSenhaDTO.usuarioCpf().numero())
                    .orElseThrow(() -> new AutenticacaoException("Usuário não encontrado."));

            if (!usuario.isAtivo()) {
                throw new AutenticacaoException("Não é possível alterar a senha de uma conta inativa.");
            }

            if (!SecurityUtil.verificarSenha(senhaAtualCopia, usuario.getSenhaHash())) {
                throw new AutenticacaoException("Senha atual incorreta.");
            }

            try {
                ValidadorSenhaUtil.validar(novaSenhaCopia);
            } catch (IllegalArgumentException e) {
                throw new AutenticacaoException(e.getMessage());
            }

            String novoHash = SecurityUtil.gerarHash(novaSenhaCopia);
            usuario.alterarSenha(novoHash);
            usuario.setTrocaSenhaPendente(false);
            daos.usuarios().atualizar(usuario);

            if (snapshotSessao.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
                sessaoUsuario.concluirTrocaSenhaObrigatoria();
            }

            return sessaoUsuario.getSnapshotSessao();
        } finally {
            SecurityUtil.limparSenha(senhaAtualCopia, novaSenhaCopia);
            alteracaoSenhaDTO.limparSenhas();
        }
    }

    public void encerrarSessao() {
        sessaoUsuario.encerrar();
    }

    private Optional<Usuario> buscarUsuarioPorIdentificador(String identificador) {
        String limpo = identificador.trim();
        if (limpo.contains("@")) {
            return daos.usuarios().buscarPorEmail(limpo);
        }

        String digitos = limpo.replaceAll("\\D", "");
        if (digitos.length() != 11) {
            return Optional.empty();
        }

        try {
            return daos.usuarios().buscarPorCpf(digitos);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    private List<ContextoAcessoDTO> encontrarContextos(Usuario usuario) {
        List<PapelInstitucional> papeis = daos.papeis().listarPorUsuario(usuario.getCpf().numero());
        List<MandatoGestao> mandatos = daos.mandatos().listarTodos();
        LocalDate dataAtual = TimeUtils.hoje(clock);

        Set<ContextoAcessoDTO> contextosUnicos = new LinkedHashSet<>();

        for (PapelInstitucional papel : papeis) {
            if (!isPapelAtivo(papel)) {
                continue;
            }

            if (papel instanceof Servidor servidor) {
                adicionarContextosMandatosVigentes(servidor, mandatos, dataAtual, contextosUnicos);
            }

            contextosUnicos.add(converterParaContextoBase(papel));
        }

        return List.copyOf(contextosUnicos);
    }

    private void adicionarContextosMandatosVigentes(Servidor servidor, List<MandatoGestao> mandatos,
            LocalDate dataAtual, Set<ContextoAcessoDTO> contextosUnicos) {
        TipoPapel tipo = (servidor instanceof Docente) ? TipoPapel.DOCENTE : TipoPapel.TAE;
        String siape = servidor.getMatriculaSiape().valor();

        for (MandatoGestao mandato : mandatos) {
            if (!servidor.getId().equals(mandato.getServidorId()) || !mandato.isVigente(dataAtual)) {
                continue;
            }

            FuncaoGestao funcao = mandato.getFuncao();
            if (funcao.isSomenteDocente() && !(servidor instanceof Docente)) {
                continue;
            }

            if (mandato.getUnidade() == null || funcao.getEscopo() != mandato.getUnidade().escopo()) {
                throw new IllegalStateException(
                        "O escopo da unidade do mandato " + mandato.getId() + " não corresponde à função: " + funcao);
            }

            PerfilAcesso perfil = converterFuncaoParaPerfil(funcao, mandato.getUnidade());
            UnidadeResolvida unidade = resolverUnidadePorReferencia(mandato.getUnidade());
            String rotulo = formatarRotuloContexto(tipo, perfil, siape, unidade.nome()) + "-" + funcao.getDescricao();

            contextosUnicos
                    .add(new ContextoAcessoDTO(servidor.getId(), tipo, perfil, unidade.id(), unidade.nome(), rotulo));
        }
    }

    private PerfilAcesso converterFuncaoParaPerfil(FuncaoGestao funcao, UnidadeReferencia unidade) {
        return switch (funcao) {
            case COORDENADOR_CURSO, VICE_COORDENADOR_CURSO -> PerfilAcesso.COORDENADOR_CURSO;
            case CHEFE_SETOR -> {
                Setor setor = daos.setores().buscarPorId(unidade.unidadeId())
                        .orElseThrow(() -> new IllegalStateException(
                                "Setor " + unidade.unidadeId() + " não encontrado para o mandato."));
                // Só para retornar o valor entre as chaves desse tipo de switch
                yield (setor.getTipoSetor() == TipoSetor.RECURSOS_HUMANOS) ? PerfilAcesso.ADMIN_RH
                        : PerfilAcesso.ADMIN_ACADEMICO;
            }
            case CHEFE_DEPARTAMENTO, DIRETOR_ENSINO -> PerfilAcesso.ADMIN_ACADEMICO;
            case REITOR, PRO_REITOR, DIRETOR_GERAL -> PerfilAcesso.GESTOR_INSTITUCIONAL;
        };
    }

    private UnidadeResolvida resolverUnidadePorReferencia(UnidadeReferencia referencia) {
        if (referencia == null || referencia.escopo() == null || referencia.unidadeId() == null
                || referencia.unidadeId().isBlank()) {
            throw new IllegalStateException("Referência da unidade incompleta.");
        }

        String id = referencia.unidadeId().trim();
        return switch (referencia.escopo()) {
            case REITORIA -> {
                Campus reitoria = null;
                Optional<Campus> reitoriaOptional = daos.campi().buscarPorId(id);

                if (reitoriaOptional.isPresent() && reitoriaOptional.get().isReitoria()) {
                    reitoria = reitoriaOptional.get();
                } else {
                    for (Campus c : daos.campi().listarTodos()) {
                        if (c.isReitoria()) {
                            reitoria = c;
                            break;
                        }
                    }
                }

                if (reitoria == null) {
                    throw new IllegalStateException("Não foi encontrada uma unidade de Reitoria com o id: " + id);
                }

                yield new UnidadeResolvida(reitoria.getId(), reitoria.getNome());
            }
            case CAMPUS -> {
                Optional<Campus> campus = daos.campi().buscarPorId(id);

                if (campus.isPresent()) {
                    yield new UnidadeResolvida(campus.get().getId(), campus.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Campus com o id: " + id);
            }
            case SETOR -> {
                Optional<Setor> setor = daos.setores().buscarPorId(id);

                if (setor.isPresent()) {
                    yield new UnidadeResolvida(setor.get().getId(), setor.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Setor com o id: " + id);
            }
            case DEPARTAMENTO -> {
                Optional<Departamento> departamento = daos.departamentos().buscarPorId(id);

                if (departamento.isPresent()) {
                    yield new UnidadeResolvida(departamento.get().getId(), departamento.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Departamento com o id: " + id);
            }
            case CURSO -> {
                Optional<Curso> curso = daos.cursos().buscarPorId(id);

                if (curso.isPresent()) {
                    yield new UnidadeResolvida(curso.get().getId(), curso.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Curso com o id: " + id);
            }
        };
    }

    private ContextoAcessoDTO converterParaContextoBase(PapelInstitucional papel) {
        PerfilAcesso perfilAcesso = papel.getPerfilAcesso();

        switch (papel) {
            case Discente discente -> {
                UnidadeResolvida unidade = resolverUnidadeDiscente(discente);
                String rotulo = formatarRotuloContexto(TipoPapel.DISCENTE, perfilAcesso, discente.getId(),
                        unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.DISCENTE, perfilAcesso, unidade.id(),
                        unidade.nome(), rotulo);
            }

            case Docente docente -> {
                UnidadeResolvida unidade = resolverUnidadeDocente(docente);
                String rotulo = formatarRotuloContexto(TipoPapel.DOCENTE, perfilAcesso,
                        docente.getMatriculaSiape().valor(), unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.DOCENTE, perfilAcesso, unidade.id(),
                        unidade.nome(), rotulo);
            }

            case TAE tae -> {
                UnidadeResolvida unidade = resolverUnidadeTAE(tae);
                String rotulo = formatarRotuloContexto(TipoPapel.TAE, perfilAcesso, tae.getMatriculaSiape().valor(),
                        unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.TAE, perfilAcesso, unidade.id(), unidade.nome(),
                        rotulo);
            }

            default -> {
                throw new IllegalArgumentException(
                        "Instância de PapelInstitucional inválida: " + papel.getClass().getName());
            }
        }
    }

    private String formatarRotuloContexto(TipoPapel tipoPapel, PerfilAcesso perfilAcesso, String id, String nome) {
        return switch (tipoPapel) {
            case DISCENTE -> "Discente (" + id + ") / " + nome;
            case DOCENTE -> "Docente [SIAPE " + id + "] / " + nome;
            case TAE -> "TAE [SIAPE " + id + ", " + perfilAcesso.name() + "] / " + nome;
        };
    }

    private UnidadeResolvida resolverUnidadeDiscente(Discente discente) {
        String matrizId = discente.getMatrizCurricularId();
        Optional<MatrizCurricular> matrizOptional = daos.matrizes().buscarPorId(matrizId);

        if (matrizOptional.isPresent()) {
            String cursoId = matrizOptional.get().getCursoId();
            Optional<Curso> cursoOptional = daos.cursos().buscarPorId(cursoId);

            if (cursoOptional.isPresent()) {
                return new UnidadeResolvida(cursoOptional.get().getId(), cursoOptional.get().getNome());
            }
            return new UnidadeResolvida(cursoId, "Curso: " + cursoId);
        }

        throw new IllegalStateException("Matriz curricular " + matrizId + " sem curso.");
    }

    private UnidadeResolvida resolverUnidadeDocente(Docente docente) {
        String departamentoId = docente.getDepartamentoId();

        if (departamentoId != null && !departamentoId.isBlank()) {
            Optional<Departamento> departamentoOptional = daos.departamentos().buscarPorId(departamentoId);

            if (departamentoOptional.isPresent()) {
                return new UnidadeResolvida(departamentoOptional.get().getId(), departamentoOptional.get().getNome());
            }

            throw new IllegalStateException(
                    "Departamento " + departamentoId + " desconhecido referenciado pro docente.");
        }
        return new UnidadeResolvida("INSTITUIÇÂO", "Corpo Docente Institucional");
    }

    private UnidadeResolvida resolverUnidadeTAE(TAE tae) {
        if (tae.getCursoVinculadoId().isPresent()) {
            Optional<Curso> cursoOptional = daos.cursos().buscarPorId(tae.getCursoVinculadoId().get());

            if (cursoOptional.isPresent()) {
                return new UnidadeResolvida(cursoOptional.get().getId(), cursoOptional.get().getNome());
            }
        }

        String setorId = tae.getSetorId();

        if (setorId != null && !setorId.isBlank()) {
            Optional<Setor> setorOptional = daos.setores().buscarPorId(setorId);
            if (setorOptional.isPresent()) {
                return new UnidadeResolvida(setorOptional.get().getId(), setorOptional.get().getNome());
            }
        }

        return new UnidadeResolvida("INSTITUIÇÃO", "Administração Institucional");
    }

    private boolean isPapelAtivo(PapelInstitucional papel) {
        return switch (papel) {
            case Discente discente -> discente.isAtivo();
            case Docente docente -> docente.isAtivo();
            case TAE tae -> tae.isAtivo();
            default -> true;
        };
    }

    public void solicitarRecuperacaoSenha(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Informe a matrícula ou SIAPE.");
        }
    
        String valor = matricula.trim();
        Optional<String> usuarioIdOpt = Optional.empty();
    
        for (PapelInstitucional papel : daos.papeis().listarTodos()) {
            if (papel instanceof Discente discente && discente.getId().equalsIgnoreCase(valor)) {
                usuarioIdOpt = Optional.of(discente.getIdUsuario());
                break;
            } else if (papel instanceof Servidor servidor
                    && servidor.getMatriculaSiape().valor().equalsIgnoreCase(valor)) {
                usuarioIdOpt = Optional.of(servidor.getIdUsuario());
                break;
            }
        }
    
        if (usuarioIdOpt.isPresent()) {
            Optional<Usuario> usuarioOpt = daos.usuarios().buscarPorCpf(usuarioIdOpt.get());
            if (usuarioOpt.isPresent()) {
                Usuario usuario = usuarioOpt.get();
                if (!usuario.isAtivo()) {
                    throw new IllegalStateException("Usuário inativo. Procure a secretaria ou o RH.");
                }
                daos.usuarios().alterarTrocaSenhaPendente(usuario.getCpf().numero(), true);
            }
        }
    }
    public SnapshotSessao redefinirSenhaObrigatoria(CPF usuarioCpf, char[] novaSenha) {
        if (usuarioCpf == null || novaSenha == null || novaSenha.length == 0) {
            throw new IllegalArgumentException("O CPF do usuário e a nova senha são obrigatórios.");
        }

        SnapshotSessao snapshotSessao = sessaoUsuario.getSnapshotSessao();
        if (snapshotSessao.estado() != EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new AutenticacaoException("Não há troca obrigatória de senha pendente para esta sessão.");
        }

        if (!usuarioCpf.equals(snapshotSessao.usuarioCpf())) {
            throw new AutenticacaoException("Não é permitido alterar a senha de outro usuário.");
        }

        char[] novaSenhaCopia = novaSenha.clone();
        try {
            Usuario usuario = daos.usuarios().buscarPorCpf(usuarioCpf.numero())
                    .orElseThrow(() -> new AutenticacaoException("Usuário não encontrado."));

            if (!usuario.isAtivo()) {
                throw new AutenticacaoException("Não é possível alterar a senha de uma conta inativa.");
            }

            if (SecurityUtil.verificarSenha(novaSenhaCopia, usuario.getSenhaHash())) {
                throw new AutenticacaoException("A nova senha deve ser diferente da atual.");
            }

            try {
                ValidadorSenhaUtil.validar(novaSenhaCopia);
            } catch (IllegalArgumentException e) {
                throw new AutenticacaoException(e.getMessage());
            }

            String novoHash = SecurityUtil.gerarHash(novaSenhaCopia);
            usuario.alterarSenha(novoHash);
            usuario.setTrocaSenhaPendente(false);
            daos.usuarios().atualizar(usuario);

            sessaoUsuario.concluirTrocaSenhaObrigatoria();

            return sessaoUsuario.getSnapshotSessao();
        } finally {
            SecurityUtil.limparSenha(novaSenhaCopia);
        }
    }
}
