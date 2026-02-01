package br.com.dio.desafio.dominio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashSet;
import java.util.Set;

public class Bootcamp {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Set<Conteudo> conteudos = new LinkedHashSet<>();
    private Set<Dev> devs = new LinkedHashSet<>();;

    public Bootcamp(String nome, String descricao, LocalDate dataInicio, LocalDate dataFim){
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    // Getters

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public Set<Conteudo> getConteudos() {
        return conteudos;
    }

    public Set<Dev> getDevs() {
        return devs;
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public void setConteudos(Set<Conteudo> conteudos) {
        this.conteudos = conteudos;
    }

    public void setDevs(Set<Dev> devs) {
        this.devs = devs;
    }

    // Funções

    public void addConteudos(Conteudo conteudo){
        this.conteudos.add(conteudo);
    }

    public boolean removeConteudo(Conteudo conteudo){
        return this.conteudos.remove(conteudo);
    }

    public void addDev(Dev dev){
        this.devs.add(dev);
    }

    public boolean removeDev(Dev dev){
        return this.devs.remove(dev);
    }

    @Override
    public String toString() {
        return "Bootcamp{" + "\n" +
                "     nome='" + nome + '\'' +
                "," + "\n" + "     descricao='" + descricao + '\'' +
                "," + "\n" + "     dataInicio=" + dataInicio.format(formatter) +
                "," + "\n" + "     dataFim=" + dataFim.format(formatter) +
                "," + "\n" + "     conteudos=" + conteudos +
                "," + "\n" + "     devs=" + devs + "\n" +
                '}';
    }
}
