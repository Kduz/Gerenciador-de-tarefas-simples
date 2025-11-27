package com.kduinc.service.TarefaEntity;

import java.util.ArrayList;
import java.util.List;

import com.kduinc.model.Tarefa;

class SalvarTarefa {
    private static List<Tarefa> tarefasSalvas = new ArrayList<>();
    protected SalvarTarefa(){
        
    }

    protected List<Tarefa> getTarefaSalva(){
        return tarefasSalvas;
    }

    protected void setTarefaSalva(List<Tarefa> listaNova){
        tarefasSalvas = listaNova;
    }

}
