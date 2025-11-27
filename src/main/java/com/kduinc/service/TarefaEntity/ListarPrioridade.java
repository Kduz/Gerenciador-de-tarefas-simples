package com.kduinc.service.TarefaEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.kduinc.model.Tarefa;
import com.kduinc.service.Comando;
import com.kduinc.service.Response;

public class ListarPrioridade implements Comando {
    public static void listarPrioridade(){
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> tarefasSalvas = salvar.getTarefaSalva();
        List<Tarefa> listaPrioritaria = new ArrayList<>();
        tarefasSalvas.forEach(cada -> {
            listaPrioritaria.add(cada) ;

        });
        var resu = listaPrioritaria.stream()
            .sorted((a,b) -> b.getPrioridade() - a.getPrioridade())
            .collect(Collectors.toList());
        Response response = new Response(resu);
        listaPrioritaria.clear();
    }

    @Override
    public void execute(String[] argumento, Integer prioridade) {
        listarPrioridade();
    }
}
