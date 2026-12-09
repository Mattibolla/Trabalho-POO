

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Task {

    private int ID;
    private String name;
    private LocalDate date;
    private String priority;

    public Task(int ID, String name, LocalDate date, String priority) {
        this.ID = ID;
        this.name = name;
        this.date = date;
        this.priority = priority;
    }

    public int getID() {
        return ID;
    }

    public String getname() {
        return name;
    }

    public LocalDate getdate() {
        return date;
    }

    public String getpriority() {
        return priority;
    }

    public void exibir() {
        System.out.println("ID: " + ID);
        System.out.println("Nome: " + name);
        System.out.println("Entrega: " + date);
        System.out.println("Prioridade: " + priority);
    }

    public static void cadastrarTask(Scanner keyboard, ArvoreBinaria arvore) {

        DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
        limpar();
        System.out.println("\nCadastre a tarefa:");

        // ID
        System.out.print("ID: ");

        if (!keyboard.hasNextInt()) {
            System.out.println("ID inválido! Digite apenas números.");
            keyboard.nextLine();
            return;
        }

        int ID = keyboard.nextInt();
        keyboard.nextLine();

        if (ID <= 0) {
            System.out.println("O ID deve ser maior que zero!");
            return;
        }

        if (arvore.existeID(ID)) {
            System.out.println("Já existe uma tarefa cadastrada com esse ID!");
            return;
        }


        System.out.print("Nome: ");
        String name = keyboard.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("O nome da tarefa não pode ficar vazio!");
            return;
        }


        System.out.print("Data de entrega (dd/MM/yyyy): ");

        LocalDate date;

        try {
            date = LocalDate.parse(keyboard.nextLine(), formato);
        } catch (Exception e) {
            limpar();
            System.out.println("Data inválida! Utilize o formato dd/MM/yyyy.");
            return;
        }


        System.out.print("Alta, Média ou Baixa - Prioridade: ");
        String priority = keyboard.nextLine();

        if (!priority.equalsIgnoreCase("alta") &&
            !priority.equalsIgnoreCase("media") &&
            !priority.equalsIgnoreCase("média") &&
            !priority.equalsIgnoreCase("baixa")) {
            
            limpar();
            System.out.println("Prioridade inválida! Escolha alta, média ou baixa.");
            return;
        }


        Task Task = new Task(ID, name, date, priority);

        arvore.inserir(Task);
        limpar();
        System.out.println("\nTarefa cadastrada com sucesso!");
    }

    public static void listarTarefas(ArvoreBinaria arvore) {

        ArrayList<Task> tarefas = new ArrayList<>();

        arvore.copiarTarefas(tarefas);

        if (tarefas.isEmpty()) {
            limpar();
            System.out.println("Nenhuma tarefa cadastrada!");
            return;
        }

        limpar();
        MergeSort.ordenar(tarefas);


        for (Task tarefa : tarefas) {
            tarefa.exibir();
            System.out.println("----------------------");
        }
    }

    public static void removerTask(Scanner keyboard, ArvoreBinaria arvore) {

    limpar();
    System.out.print("Digite o ID da tarefa: ");

    if (!keyboard.hasNextInt()) {
        System.out.println("ID inválido! Digite apenas números.");
        keyboard.nextLine();
        return;
    }

    int ID = keyboard.nextInt();
    keyboard.nextLine();

    if (!arvore.existeID(ID)) {
        limpar();
        System.out.println("Não existe nenhuma tarefa com esse ID");
        return;
    }

    arvore.remover(ID);
    limpar();
    System.out.println("Tarefa removida com sucesso");
}

public static void limpar() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
}
}