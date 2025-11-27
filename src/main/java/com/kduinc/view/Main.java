package com.kduinc.view;
import java.util.Scanner;

import com.kduinc.model.Tarefa;
//import com.kduinc.service.Manager;
import com.kduinc.service.Validate;
import java.util.List;

public class Main {
    static Boolean close = false;
    public static void main( String[] args ){
        menuInicio();
        Scanner scanner = new Scanner(System.in);
       while (close == false) {
            String comando = scanner.nextLine();
            Validate validate = new Validate();
            System.out.println(validate.validarComando(comando));
       }
        scanner.close();
    }

    public static void menuInicio(){
        criarLinhas(10);
        System.out.println("\t".repeat(9) + " Bem vindo, ao [ListaTarefa3000]");
        System.out.println("\t".repeat(5) + "Escolha as opções: " + "[v] para ver as tarefas" + " [f] fechar o programa" + " [c] criar tarefa nova" + "[r] remover tarefa");
        System.out.println("\t".repeat(5) + "comando [vc] ver todas as tarefas concluidas, comando [vp] ver pro prioridade, Concluir tarefa [ct]");
        criarLinhas(5);
    }

    public static void criarLinhas(int num){
        for(int i =0;i < num;i++){
            System.out.println(" ");
        }
    }

    public static void avisoResponse(String aviso){
        System.out.println(aviso);
    }

    public static void responseTarefas(List<Tarefa> listaTarefas){
        int i = 0;
        for(i = 0;i <= listaTarefas.size() - 1;i++){
            try {
             System.out.println("\t".repeat(5) + "Nome: " + listaTarefas.get(i).getTitulo() + " descrição: "+ listaTarefas.get(i).getDescricao() + " Prioridade: " + listaTarefas.get(i).getPrioridade() + " Completa: " + listaTarefas.get(i).getConcluida()+ " " + listaTarefas.get(i).getId());   
            } catch (IndexOutOfBoundsException e) {
                 System.out.println("\t".repeat(5) + "Nome: " + listaTarefas.get(1-i).getTitulo() + " descrição: "+ listaTarefas.get(1-i).getDescricao() + " Prioridade: " + listaTarefas.get(1-i).getPrioridade() + " Completa: " + listaTarefas.get(1-i).getConcluida() + " " + listaTarefas.get(1-i).getId());   
            }
        }
    }
}
