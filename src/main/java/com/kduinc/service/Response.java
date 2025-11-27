package com.kduinc.service;

import java.util.List;

import com.kduinc.model.Tarefa;
import com.kduinc.view.Main;

public class Response {
    public Response(List<Tarefa> listaResponse){
        Main.responseTarefas(listaResponse);
    }

    public static void avisoResponse(String aviso){
        Main.avisoResponse(aviso);
    }
}
