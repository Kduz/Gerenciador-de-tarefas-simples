package com.kduinc.service.TarefaEntity;

import java.util.List;

import com.kduinc.model.Tarefa;
import com.kduinc.service.Comando;
import com.kduinc.service.Response;
import com.kduinc.model.Tarefa;

public class RemoverTarefa implements Comando {
    private static String removerTarefa(Integer id){
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> tarefasSalvas = salvar.getTarefaSalva();
        Boolean resu = tarefasSalvas.removeIf(cada -> Integer.valueOf(cada.getId()) == Integer.valueOf(id) );
        if(resu){
            ListarTarefas.listarTarefas();
            return "Sucesso! Indice removido.";
        }else{
            ListarTarefas.listarTarefas();
            return "Tarefa não existe!";
        }
    } 

    @Override
    public void execute(String[] split, Integer prioridade) {
        try {
            removerTarefa(Integer.parseInt(split[1]));
        } catch (Exception e) {
            Response.avisoResponse("[ERRO] o ID precisa ser numero");
        }
    }
}
