package com.kduinc.model;

import com.kduinc.service.Manager;

public class Tarefa extends Manager{
    private String titulo;
    private String descricao;
    private int prioridade;
    private int id;
    private boolean concluida;

    public Tarefa(Boolean concluida,int prioridade,String descricao,String titulo,int id){
        this.concluida = concluida;
        this.prioridade = prioridade;
        this.descricao = descricao;
        this.titulo = titulo;
        this.id = id;
    } 

    public String getTitulo(){
        return titulo;
    }

    public String getDescricao(){
        return descricao;
    }

    public Boolean getConcluida(){
        return concluida;
    }

    public void setConcluida(Boolean concluida){
        this.concluida = concluida;
    }

    public Integer getPrioridade(){
        return prioridade;
    }
    public Integer getId(){
        return id;
    }
}
