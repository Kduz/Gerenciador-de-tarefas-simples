package com.kduinc.service.TarefaEntity;

import java.util.List;

import com.kduinc.model.Tarefa;
import com.kduinc.service.Comando;
import com.kduinc.service.Response;

public class Concluir implements Comando {

    protected static String concluirTarefa(String id){
        System.out.println("aksdkas");
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> tarefasSalvas = salvar.getTarefaSalva();
       for(Tarefa cada : tarefasSalvas){
            if (String.valueOf(cada.getId()).equals(id) || cada.getTitulo().equals(id) ){
                if(!cada.getConcluida()){
                    cada.setConcluida(true);
                    ListarTarefas.listarTarefas();
                    return "Tarefa concluida com sucesso!";
                }else{
                    return "Tarefa já foi concluida!";
                }
            }
       }

        return "Tarefa não achada!";
    }
    @Override
    public void execute(String[] split, Integer prioridade) {
        String callback = concluirTarefa(split[1]);
        Response.avisoResponse(callback);
    }
}
