package com.ssqm.portal.model.entities;

    import java.time.LocalDate;
    import java.util.Optional;
    
    import com.ssqm.portal.model.interfaces.Inativavel;
    import com.ssqm.portal.model.interfaces.SenhaAlteravel;
    import com.ssqm.portal.model.valueobjects.CPF;
    import com.ssqm.portal.model.valueobjects.DadosCivis;
    import com.ssqm.portal.model.valueobjects.Email;
    import com.ssqm.portal.model.valueobjects.Endereco;
    import com.ssqm.portal.model.valueobjects.Telefone;
    
    public class Usuario extends EntidadeRaiz implements SenhaAlteravel, Inativavel {
    
        private final String nomeCompleto;
        private String nomeSocial;
        private final LocalDate dataNascimento;
        private String senhaHash;
        private final DadosCivis dadosCivis;
        private final CPF cpf;
        private final Email email;
        private final Telefone telefone;
        private final Endereco endereco;
        private boolean ativo;
        private boolean trocaSenhaPendente;
    
        public Usuario(
                String nomeCompleto,
                String nomeSocial,
                LocalDate dataNascimento,
                String senhaHash,
                Email email,
                CPF cpf,
                Telefone telefone,
                Endereco endereco,
                DadosCivis dadosCivis) {
            super(cpf.numero());
            validarTexto(nomeCompleto, "nomeCompleto");
            if (dataNascimento == null
                    || senhaHash == null
                    || email == null
                    || telefone == null
                    || endereco == null) {
                throw new IllegalArgumentException("Os dados obrigatórios do usuário não podem ser nulos.");
            }
    
            this.nomeCompleto = nomeCompleto.trim();
            this.nomeSocial = normalizarNomeSocial(nomeSocial);
            this.dataNascimento = dataNascimento;
            this.senhaHash = senhaHash;
            this.email = email;
            this.cpf = cpf;
            this.telefone = telefone;
            this.endereco = endereco;
            this.dadosCivis = dadosCivis;
            this.ativo = true;
            this.trocaSenhaPendente = false;
        }
    
        private Usuario(
                boolean ativo,
                String nomeCompleto,
                String nomeSocial,
                LocalDate dataNascimento,
                String senhaHash,
                Email email,
                CPF cpf,
                Telefone telefone,
                Endereco endereco,
                DadosCivis dadosCivis) {
            super(cpf.numero());
            if (nomeCompleto == null
                    || dataNascimento == null
                    || senhaHash == null
                    || email == null
                    || telefone == null
                    || endereco == null) {
                throw new IllegalArgumentException("Os dados não podem ser nulos.");
            }
            this.ativo = ativo;
            this.trocaSenhaPendente = false;
            this.nomeCompleto = nomeCompleto;
            this.nomeSocial = nomeSocial;
            this.dataNascimento = dataNascimento;
            this.senhaHash = senhaHash;
            this.email = email;
            this.cpf = cpf;
            this.telefone = telefone;
            this.endereco = endereco;
            this.dadosCivis = dadosCivis;
        }
    
        public static Usuario recriar(
                boolean ativo,
                String nomeCompleto,
                String nomeSocial,
                LocalDate dataNascimento,
                String senhaHash,
                Email email,
                CPF cpf,
                Telefone telefone,
                Endereco endereco,
                DadosCivis dadosCivis) {
            return new Usuario(
                    ativo,
                    nomeCompleto,
                    nomeSocial,
                    dataNascimento,
                    senhaHash,
                    email,
                    cpf,
                    telefone,
                    endereco,
                    dadosCivis);
        }
    
        public String getNomeCompleto() {
            return nomeCompleto;
        }
    
        public String getNomeExibir() {
            return nomeSocial == null ? nomeCompleto : nomeSocial;
        }
    
        public Optional<String> getNomeSocial() {
            return Optional.ofNullable(nomeSocial);
        }
    
        public LocalDate getDataNascimento() {
            return dataNascimento;
        }
    
        public String getSenhaHash() {
            return senhaHash;
        }
    
        public boolean isTrocaSenhaPendente() {
            return trocaSenhaPendente;
        }
    
        public void setTrocaSenhaPendente(boolean trocaSenhaPendente) {
            this.trocaSenhaPendente = trocaSenhaPendente;
        }
    
        public DadosCivis getDadosCivis() {
            return dadosCivis;
        }
        public CPF getCpf() {
            return cpf;
        }
    
        public Email getEmail() {
            return email;
        }
    
        public Telefone getTelefone() {
            return telefone;
        }
    
        public Endereco getEndereco() {
            return endereco;
        }
    
        public boolean possuiCIN() {
            return dadosCivis != null && dadosCivis.identidadeCorrespondenteAo(cpf);
        }
    
        public void atualizarNomeSocial(String novoNome) {
            validarTexto(novoNome, "novo nome social");
            nomeSocial = novoNome.trim();
        }
    
        @Override
        public void ativar() {
            ativo = true;
        }
    
        @Override
        public void inativar() {
            ativo = false;
        }
    
        @Override
        public void alterarSenha(String novaSenhaHash) {
            if (novaSenhaHash == null) {
                throw new IllegalArgumentException("A nova senha não pode ser nula.");
            }
            senhaHash = novaSenhaHash;
        }
    
        @Override
        public boolean isAtivo() {
            return ativo;
        }
    
        private static void validarTexto(String valor, String campo) {
            if (valor == null || valor.trim().isEmpty()) {
                throw new IllegalArgumentException("O " + campo + " não pode ser vazio.");
            }
        }
    
        private static String normalizarNomeSocial(String valor) {
            return valor == null || valor.trim().isEmpty() ? null : valor.trim();
        }
    }