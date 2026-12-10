
package com.ssqm.portal.controller.controllers.tae;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;

import com.ssqm.portal.dao.impl.file.MatrizCurricularDAOFileImpl;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.entities.Usuario;

import com.ssqm.portal.model.enums.*;

import com.ssqm.portal.model.valueobjects.*;

import com.ssqm.portal.service.EstruturaAcademicaService;
import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.UsuarioService;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.TimeUtils;
import net.fortuna.ical4j.model.Dur;

public class CadastroDiscenteController
        implements ControllerRedefinivel<EditarDiscenteNav> {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public record MatrizItem(String id, String cursoId) {

        @Override
        public String toString() {
            return "Matriz " + id + " - Curso " + cursoId;
        }
    }

    public record DiscenteRow(
            String matricula,
            String nome,
            String email
    ) {
    }

    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private final PapelInstitucionalService papelInstitucionalService;
    private final UsuarioService usuarioService;
    private final EstruturaAcademicaService estruturaAcademicaService;

    private String discenteId;
    private boolean somenteLeitura;

    public CadastroDiscenteController(
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            PapelInstitucionalService papelInstitucionalService,
            UsuarioService usuarioService,
            EstruturaAcademicaService estruturaAcademicaService) {

        if (navegadorJanelas == null
                || exibidor == null
                || papelInstitucionalService == null
                || usuarioService == null
                || estruturaAcademicaService == null) {

            throw new IllegalArgumentException(
                    "As dependências do cadastro discente devem ser informadas."
            );
        }

        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.papelInstitucionalService = papelInstitucionalService;
        this.usuarioService = usuarioService;
        this.estruturaAcademicaService = estruturaAcademicaService;
    }

    @Override
    public void redefinirEstado() {
        discenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDiscenteNav> tipoParametro() {
        return EditarDiscenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDiscenteNav parametro) {
        redefinirEstado();

        if (parametro == null) {
            return;
        }

        discenteId = parametro.discenteId();
        somenteLeitura = parametro.somenteLeitura();
    }

    public List<MatrizItem> listarMatrizesAtivas() {

        List<MatrizItem> itens = new ArrayList<>();

        try {
            List<MatrizCurricular> matrizes =
                    estruturaAcademicaService.listarMatrizesAtivas();

            for (MatrizCurricular matriz : matrizes) {
                itens.add(new MatrizItem(
                        matriz.getId(),
                        matriz.getCursoId()
                ));
            }

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Erro ao carregar matrizes",
                    "Não foi possível carregar as matrizes curriculares disponíveis.",
                    e
            );
        }

        return itens;
    }

    public List<DiscenteRow> listarDiscentes() {

        List<DiscenteRow> linhas = new ArrayList<>();

        try {
            List<Discente> discentes =
                    papelInstitucionalService.listarDiscentes();

            for (Discente discente : discentes) {

                String nome = "Usuário não encontrado";
                String email = "-";

                CPF cpf = new CPF(discente.getIdUsuario());

                Optional<Usuario> usuarioOpt =
                        usuarioService.buscarPorCpf(cpf);

                if (usuarioOpt.isPresent()) {
                    Usuario usuario = usuarioOpt.get();

                    nome = usuario.getNomeExibir();
                    email = usuario.getEmail().endereco();
                }

                linhas.add(new DiscenteRow(
                        discente.getNumMatricula(),
                        nome,
                        email
                ));
            }

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Erro ao listar discentes",
                    "Não foi possível carregar os discentes.",
                    e
            );
        }

        return linhas;
    }

    public boolean cadastrarDiscente(
            String cpfTexto,
            String matriculaTexto) {

        try {
            if (discenteId != null || somenteLeitura) {
                throw new IllegalStateException(
                        "Esta operação está disponível somente para novos cadastros."
                );
            }

            CPF cpf = new CPF(
                    textoObrigatorio(cpfTexto, "CPF")
            );

            String matricula = textoObrigatorio(
                    matriculaTexto,
                    "Matrícula"
            );

            Optional<Usuario> usuarioOpt =
                    usuarioService.buscarPorCpf(cpf);

            if (usuarioOpt.isEmpty()) {
                throw new IllegalArgumentException(
                        "Não existe um usuário cadastrado com esse CPF. "
                                + "Cadastre o usuário antes de criar o vínculo discente."
                );
            }

            Usuario usuario = usuarioOpt.get();

            if (!usuario.isAtivo()) {
                throw new IllegalStateException(
                        "O usuário informado está inativo. "
                                + "É necessário reativá-lo antes de criar o vínculo."
                );
            }

            List<MatrizCurricular> matrizes =
                    estruturaAcademicaService.listarMatrizesAtivas();

            if (matrizes == null || matrizes.isEmpty()) {
                estruturaAcademicaService.criarMatrizCurricular("jnnh", "VDC_Curso_AS12", new PeriodoLetivo(Year.of(TimeUtils.hoje().getYear()), SemestreLetivo.SEM_1),
                        false, RegimeEnsino.CREDITO, Periodicidade.SEMESTRAL, new CargaHoraria(Duration.ZERO, Duration.ZERO, Duration.ZERO, Duration.ZERO, Duration.ZERO,
                                Duration.ZERO, Duration.ZERO), new PrazoAnos(Period.of(2,3,4)), Period.of(2,3,4));
            }

            MatrizCurricular matrizTeste = matrizes.getFirst();

            FormaIngresso formaIngressoTeste =
                    FormaIngresso.values()[0];

            ModalidadeIngresso modalidadeTeste =
                    ModalidadeIngresso.values()[0];

            NivelEscolaridade escolaridadeTeste =
                    NivelEscolaridade.values()[0];

            PeriodoLetivo periodoTeste =
                    PeriodoLetivo.parsePeriodo("2026-2");

            Ingresso ingressoTeste = new Ingresso(
                    formaIngressoTeste,
                    modalidadeTeste,
                    periodoTeste,
                    null,
                    escolaridadeTeste
            );

            // 5. Criar o vínculo discente.
            papelInstitucionalService.vincularDiscente(
                    cpf,
                    matricula,
                    matrizTeste.getId(),
                    ingressoTeste
            );

            exibidor.exibirInfo(
                    "Cadastro realizado",
                    "Vínculo discente criado com sucesso!\n\n"
                            + "Matrícula: " + matricula + "\n"
                            + "Discente: " + usuario.getNomeExibir() + "\n"
                            + "Matriz utilizada: " + matrizTeste.getId() + "\n"
                            + "Período de ingresso: 2026-2\n\n"
                            + "Os dados de ingresso utilizados são temporários."
            );

            return true;

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Falha no cadastro",
                    e.getMessage() == null
                            ? "Não foi possível cadastrar o discente."
                            : e.getMessage(),
                    e
            );

            return false;
        }
    }

    public boolean cadastrarDiscente(
            String cpfTexto,
            String matriculaTexto,
            String nomeCompleto,
            String dataNascimentoTexto,
            String emailTexto,
            String telefoneTexto,
            String senhaTexto,
            String cep,
            String logradouro,
            String numero,
            String complemento,
            String bairro,
            String cidade,
            UF uf,
            MatrizItem matriz,
            FormaIngresso formaIngresso,
            ModalidadeIngresso modalidadeIngresso,
            String periodoIngressoTexto,
            String instituicaoOrigem,
            NivelEscolaridade escolaridadeAnterior) {

        boolean usuarioCriadoAgora = false;

        try {
            if (discenteId != null || somenteLeitura) {
                throw new IllegalStateException(
                        "Esta operação está disponível somente para novos cadastros."
                );
            }

            CPF cpf = new CPF(
                    textoObrigatorio(cpfTexto, "CPF")
            );

            String matricula = textoObrigatorio(
                    matriculaTexto,
                    "Matrícula"
            );

            if (matriz == null) {
                throw new IllegalArgumentException(
                        "Selecione uma matriz curricular."
                );
            }

            if (formaIngresso == null
                    || modalidadeIngresso == null
                    || escolaridadeAnterior == null) {

                throw new IllegalArgumentException(
                        "Preencha os dados de ingresso."
                );
            }

            PeriodoLetivo periodoIngresso;

            try {
                periodoIngresso =
                        PeriodoLetivo.parsePeriodo(periodoIngressoTexto);

            } catch (RuntimeException e) {
                throw new IllegalArgumentException(
                        "Período de ingresso inválido. "
                                + "Utilize o formato AAAA-código, "
                                + "por exemplo 2026-2.",
                        e
                );
            }

            Ingresso ingresso = new Ingresso(
                    formaIngresso,
                    modalidadeIngresso,
                    periodoIngresso,
                    textoOpcional(instituicaoOrigem),
                    escolaridadeAnterior
            );

            Optional<Usuario> usuarioExistente =
                    usuarioService.buscarPorCpf(cpf);

            if (usuarioExistente.isPresent()) {

                if (!usuarioExistente.get().isAtivo()) {
                    throw new IllegalStateException(
                            "O usuário informado está inativo. "
                                    + "É necessário reativá-lo antes de criar o vínculo."
                    );
                }

            } else {

                cadastrarNovoUsuario(
                        nomeCompleto,
                        dataNascimentoTexto,
                        emailTexto,
                        telefoneTexto,
                        senhaTexto,
                        cep,
                        logradouro,
                        numero,
                        complemento,
                        bairro,
                        cidade,
                        uf,
                        cpf
                );

                usuarioCriadoAgora = true;
            }

            try {
                papelInstitucionalService.vincularDiscente(
                        cpf,
                        matricula,
                        matriz.id(),
                        ingresso
                );

                String mensagem = usuarioCriadoAgora
                        ? "Usuário e vínculo discente cadastrados com sucesso."
                        : "Vínculo discente criado para o usuário já cadastrado.";

                exibidor.exibirInfo(
                        "Cadastro realizado",
                        mensagem
                );

                return true;

            } catch (RuntimeException erroVinculo) {

                if (usuarioCriadoAgora) {
                    try {
                        usuarioService.desativarUsuario(cpf);

                    } catch (RuntimeException erroRollback) {
                        erroVinculo.addSuppressed(erroRollback);
                    }
                }

                throw erroVinculo;
            }

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Falha no cadastro",
                    e.getMessage() == null
                            ? "Não foi possível cadastrar o discente."
                            : e.getMessage(),
                    e
            );

            return false;
        }
    }

    private void cadastrarNovoUsuario(
            String nomeCompleto,
            String dataNascimentoTexto,
            String emailTexto,
            String telefoneTexto,
            String senhaTexto,
            String cep,
            String logradouro,
            String numero,
            String complemento,
            String bairro,
            String cidade,
            UF uf,
            CPF cpf) {

        String nome = textoObrigatorio(
                nomeCompleto,
                "Nome completo"
        );

        String email = textoObrigatorio(
                emailTexto,
                "E-mail"
        );

        String telefone = textoObrigatorio(
                telefoneTexto,
                "Telefone"
        );

        String senha = textoObrigatorio(
                senhaTexto,
                "Senha inicial"
        );

        LocalDate dataNascimento;

        try {
            dataNascimento = LocalDate.parse(
                    textoObrigatorio(
                            dataNascimentoTexto,
                            "Data de nascimento"
                    ),
                    FORMATO_DATA
            );

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Data de nascimento inválida. "
                            + "Utilize o formato DD/MM/AAAA.",
                    e
            );
        }

        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "A data de nascimento não pode ser futura."
            );
        }

        if (uf == null) {
            throw new IllegalArgumentException(
                    "Selecione a unidade federativa."
            );
        }

        Endereco endereco = new Endereco(
                textoObrigatorio(cep, "CEP"),
                textoObrigatorio(logradouro, "Logradouro"),
                textoObrigatorio(numero, "Número"),
                textoOpcional(complemento),
                textoObrigatorio(cidade, "Cidade"),
                textoObrigatorio(bairro, "Bairro"),
                uf
        );

        char[] senhaInicial = senha.toCharArray();

        try {
            usuarioService.cadastrarUsuario(
                    nome,
                    null,
                    dataNascimento,
                    senhaInicial,
                    new Email(email),
                    cpf,
                    new Telefone(telefone, true),
                    endereco,
                    null
            );

        } finally {
            SecurityUtil.limparSenha(senhaInicial);
        }
    }

    public boolean inativarDiscente(DiscenteRow discente) {

        if (discente == null) {
            exibidor.exibirErro(
                    "Nenhum discente selecionado",
                    "Selecione um discente na tabela.",
                    null
            );

            return false;
        }

        try {
            papelInstitucionalService.trancarVinculo(
                    discente.matricula()
            );

            exibidor.exibirInfo(
                    "Operação realizada",
                    "O vínculo do discente foi trancado."
            );

            return true;

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Falha ao trancar vínculo",
                    e.getMessage(),
                    e
            );

            return false;
        }
    }

    private String textoObrigatorio(
            String valor,
            String campo) {

        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Informe o campo " + campo + "."
            );
        }

        return valor.trim();
    }

    private String textoOpcional(String valor) {

        if (valor == null || valor.trim().isEmpty()) {
            return null;
        }

        return valor.trim();
    }

    public void voltar() {
        navegadorJanelas.fecharJanela(
                JanelaDestino.CADASTRO_DISCENTE
        );
    }
}
