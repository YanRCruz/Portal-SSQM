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

public class Usuario implements SenhaAlteravel, Inativavel {
    private final String nomeCompleto;
    private String nomeSocial;
    private final LocalDate dataNascimento;
    private String senhaHash;
    private final DadosCivis dadosCivis;
    private final CPF cpf;
    private final Email email;
    private final Telefone telefone;
    private final Endereco endereco;
    private boolean ativo = true;

    public Usuario(String nomeCompleto, String nomeSocial, LocalDate dataNascimento, String senhaHash, DadosCivis dadosCivis, CPF cpf, Email email, Telefone telefone, Endereco endereco)  throws IllegalArgumentException{

        this.nomeCompleto = nomeCompleto;
        this.nomeSocial = nomeSocial;
        this.dataNascimento = dataNascimento;
        this.senhaHash = senhaHash;
        this.dadosCivis = dadosCivis;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public DadosCivis getDadosCivis() {
        return dadosCivis;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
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

    public static Usuario recriar(boolean ativo, String nomeCompleto, String nomeSocial, LocalDate dataNascimento, String senhaHash, DadosCivis dadosCivis, CPF cpf, Email email, Telefone telefone, Endereco endereco ){
        Usuario u = new Usuario(nomeCompleto, nomeSocial, dataNascimento, senhaHash, dadosCivis, cpf, email, telefone, endereco);
        if(!ativo) u.Inativar();
        return u;
    }

    public boolean possuiCIN(){
        return dadosCivis.identidadeCorrespondenteAo(getCpf());
    }

    public Optional<String> getnomeSocial(){
        return Optional.ofNullable(nomeSocial); //????
    }

    public void atualizarNomeSocial(String novoNome){
        if (novoNome != null && novoNome.isBlank()) {
            this.nomeSocial = novoNome;
        }

        throw new IllegalArgumentException("O novo nome deve ser diferente de vazio.");
    }

    public void removerNomeSocial() {
        this.nomeSocial = null;
    }

    @Override
    public void ativar() {
        this.ativo = true;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    @Override
    public void Inativar() {
        this.ativo = false;
    }

    @Override
    public void alterarSenha(String novaSenhaHash) {
        this.senhaHash = novaSenhaHash;
    }

    @Override
    public boolean isAtivo() {
        return this.ativo;
    }
}