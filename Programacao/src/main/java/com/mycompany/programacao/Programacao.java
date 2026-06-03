/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programacao;

/**
 *
 * @author Works
 */
public class Programacao {

    public static void main(String[] args) {
        
        // CRIAÇÃO USUÁRIOS    
        Usuario gerente = new Usuario();
        gerente.setNomeCompleto("Thiago Santos");
        gerente.setCpf("48745921211");
        gerente.setEmail("thiagosantosa@gmail.com");
        gerente.setCargo("Gerente geral");
        gerente.setPerfil("Gerente");
        gerente.setLogin("Thiago");
        gerente.setSenha("123456789");
        
        Usuario colaborador = new Usuario();
        colaborador.setNomeCompleto("Joao Pedro");
        colaborador.setCpf("48795123565");
        colaborador.setEmail("joaopedro@gmail.com");
        colaborador.setCargo("TI");
        colaborador.setPerfil("Colaborador");
        colaborador.setLogin("Joao");
        colaborador.setSenha("987654321");
        
        // CRIAÇÃO PROJETO   
        Projeto projeto = new Projeto();
        projeto.setNomeProjeto("Sistema Oracle");
        projeto.setDescricao("Sistema de gestao de projetos");
        projeto.setDatainicio("01/06/2026");
        projeto.setDataTerminoprev("30/06/2026");
        projeto.setStatus("Em andamento");
        projeto.setGerente(gerente);
        
        //CRIANDO EQUIPE
        Equipe equipe = new Equipe();
        equipe.setNomeEquipe("Equipe 1");
        equipe.setDescricao("Equipe de suporte");
        
        //ADD MEMBROS
        equipe.getMembros().add(gerente);
        equipe.getMembros().add(colaborador);
        
        //ADD PROJETO
        equipe.getProjetos().add(projeto);
        
        System.out.println("Nome: " + equipe.getNomeEquipe());
        System.out.println("Descricao: " + equipe.getDescricao());
        
        for (Usuario u : equipe.getMembros()) {
            System.out.println("- " + u.getNomeCompleto() + " (" + u.getPerfil() + ")");
        }
        
        for (Projeto p : equipe.getProjetos()) {
            System.out.println("- " + p.getNomeProjeto() + " | Gerente: " + p.getGerente().getNomeCompleto());
        }
        
        
    }
    }





