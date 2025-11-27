package com.kduinc.service.TarefaEntity;

import java.util.List;

import com.kduinc.model.Tarefa;
import com.kduinc.service.Comando;
import com.kduinc.service.Response;

public class CriarTarefa implements Comando {

    private static Boolean verificarTarefa(String titulo,Tarefa novaTarefa){
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> listaTarefa = salvar.getTarefaSalva();

        for(int i = 0;i <= listaTarefa.size();i++){
            try {
                if(String.valueOf(listaTarefa.get(i).getTitulo()).equals(novaTarefa.getTitulo())){
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                continue;
            }
        }
        return true;
    }

   public static int novoId(){
        int id = 0;
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> listaTarefa = salvar.getTarefaSalva();

        if (listaTarefa.size() == 0){
            id = 0;
        }else{
            for (Tarefa cada : listaTarefa){
                System.out.println((cada.getId() < id) + " " + id);
              if(cada.getId() >= id) {
                id = cada.getId() + 1;
              }
            }
            return id;
        }
        return id;
    }


    @Override
    public void execute(String[] split,Integer prioridade){
        String titulo = split[1];
        String descricao = split[2];
        SalvarTarefa salvar = new SalvarTarefa();
        List<Tarefa> listaTarefa = salvar.getTarefaSalva();
        int id = novoId();
        Tarefa novaTarefa = new Tarefa(false, prioridade, descricao,titulo,id);
        if (verificarTarefa(titulo, novaTarefa)){
            listaTarefa.add(novaTarefa);
            ListarTarefas.listarTarefas();
        }else{
            Response.avisoResponse("A tarefa: " + titulo +  " ja existe!");
        }
    }
}
