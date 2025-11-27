package com.kduinc.service.TarefaEntity;

import com.kduinc.service.Comando;
import com.kduinc.service.Response;

import java.util.List;

import com.kduinc.model.Tarefa;
public class ListarTarefas implements Comando {
    
    public static void listarTarefas(){
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> tarefasSalvas = salvar.getTarefaSalva();
        System.out.println((tarefasSalvas.size() > 0) + " " + tarefasSalvas.size());
        if(tarefasSalvas.size() > 0){
            Response response = new Response(tarefasSalvas);
        }
    }

    @Override
    public void execute(String[] argumento, Integer prioridade) {
        listarTarefas();
    }
}
