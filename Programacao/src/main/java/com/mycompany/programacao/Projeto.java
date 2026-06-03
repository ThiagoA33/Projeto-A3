/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programacao;

/**
 *
 * @author Works
 */
public class Projeto {
    
    private String nomeProjeto;
    private String descricao;
    private String datainicio;
    private String dataTerminoprev;
    private String status;
    private Usuario gerente;

    public String getNomeProjeto() {
        return nomeProjeto;
    }

    public void setNomeProjeto(String NomeProjeto) {
        this.nomeProjeto = NomeProjeto;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDatainicio() {
        return datainicio;
    }

    public void setDatainicio(String datainicio) {
        this.datainicio = datainicio;
    }

    public String getDataTerminoprev() {
        return dataTerminoprev;
    }

    public void setDataTerminoprev(String dataterminoprev) {
        this.dataTerminoprev = dataterminoprev;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Usuario getGerente() {
        return gerente;
    }

    public void setGerente(Usuario gerente) {
        this.gerente = gerente;
    } 
    
}

 