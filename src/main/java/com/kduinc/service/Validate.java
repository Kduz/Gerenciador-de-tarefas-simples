package com.kduinc.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kduinc.service.TarefaEntity.Concluir;
import com.kduinc.service.TarefaEntity.CriarTarefa;
import com.kduinc.service.TarefaEntity.ListarConcluidas;
import com.kduinc.service.TarefaEntity.ListarPrioridade;
import com.kduinc.service.TarefaEntity.ListarTarefas;
import com.kduinc.service.TarefaEntity.RemoverTarefa;

public class Validate {
    static private Map<String,Comando> comandosDefinidos = new HashMap<>();
    
    public Validate(){
        comandosDefinidos.put("Criar", new CriarTarefa());
        comandosDefinidos.put("Listar", new ListarTarefas());
        comandosDefinidos.put("ListarPrioridade", new ListarPrioridade());
        comandosDefinidos.put("Remover", new RemoverTarefa());
        comandosDefinidos.put("ListarConcluidos", new ListarConcluidas());
        comandosDefinidos.put("Concluir", new Concluir());
    }

    private String acharComando(String[] split,Integer prioridade ){
        try {
            comandosDefinidos.get(split[0]).execute(split,prioridade);
            return "O comando foi executado!";
        } catch (NullPointerException e) {
            return "Não existe o comando: " + "[" + split[0] + "]";
        }
    }


    public String validarComando(String userInput){
       String[] split = userInput.split(" ");
       if (split.length <= 2 && split.length > 0){
            return acharComando(split,-1);
       }
       try {
            Integer prioridade =  Integer.valueOf(split[3]);
            return acharComando(split,prioridade);
       } catch (NumberFormatException e) {
            return "Sem sucesso, erro na sintaxe!";
       }
    }

    
}

