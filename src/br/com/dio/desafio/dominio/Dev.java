package br.com.dio.desafio.dominio;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class Dev {
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public Dev(String nome){
        this.nome = nome;
    }

    // Getters

    public String getNome() {
        return nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    // Funções

    public void inscrever(Conteudo conteudo){
        this.conteudosInscritos.add(conteudo);
    }

    public boolean concluir(Conteudo conteudo){
        return this.conteudosInscritos.remove(conteudo) && this.conteudosConcluidos.add(conteudo);
    }

    public double calcularXp(){
        return this.conteudosConcluidos.stream().mapToDouble(Conteudo::calcularXp).sum();
    }

    @Override
    public String toString() {
        return "Dev{" + "\n" +
                "     nome='" + nome + '\'' +
                ","  + "\n" + "     conteudosInscritos=" + conteudosInscritos +
                ","  + "\n" + "     conteudosConcluidos=" + conteudosConcluidos + "\n" +
                '}';
    }
}

