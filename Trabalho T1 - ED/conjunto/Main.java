
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
ArvoreBinaria arvore = new ArvoreBinaria();

Scanner keyboard = new Scanner(System.in);

String choise = "x";
while (choise != "d") {
    System.out.print("Cadastrar Tarefa - a\nRemover Tarefa - b\nListar todas as tarefas - c \nSair - d\nEscolha: ");
    choise = keyboard.next();
      switch (choise) {
        case "a":
    
        Task.cadastrarTask(keyboard, arvore);
   
            break;

        case "b":
        Task.removerTask(keyboard, arvore);
        break;

        case "c":
        Task.listarTarefas(arvore);
         break;

        case "d":
        choise = "e";
        System.out.print("Programa Finalizado");
        break;

}
}
}
}
