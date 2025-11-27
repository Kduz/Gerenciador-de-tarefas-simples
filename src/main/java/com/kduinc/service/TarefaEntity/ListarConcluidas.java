package com.kduinc.service.TarefaEntity;

import java.util.ArrayList;
import java.util.List;

import com.kduinc.model.Tarefa;
import com.kduinc.service.Comando;
import com.kduinc.service.Response;

public class ListarConcluidas implements Comando {
      private static void listarConcluidas(){
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> tarefasSalvas = salvar.getTarefaSalva();
        List<Tarefa> listaConcluida = new ArrayList<>();
        tarefasSalvas.forEach(cada -> {
            if (cada.getConcluida()){
                listaConcluida.add(cada);
            }

        });

        Response response = new Response(listaConcluida);
        listaConcluida.clear();
    }
    @Override
    public void execute(String[] argumento, Integer prioridade) {
       listarConcluidas();
    }
}
