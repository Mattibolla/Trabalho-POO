
import java.util.ArrayList;

public class ArvoreBinaria {
    private No raiz;

    public void inserir(Task Task) {
        raiz = inserir(raiz, Task);
    }

    private No inserir(No atual, Task Task) {

        if (atual == null) {
            return new No(Task);
        }

        if (Task.getdate().isBefore(
            atual.Task.getdate())) {

            atual.esquerda = inserir(
                atual.esquerda, Task);

        } else {
            atual.direita = inserir(
                atual.direita, Task);
        }

        return atual;
    }

        public void copiarTarefas(ArrayList<Task> lista) {
        copiarPreOrdem(raiz, lista);
    }

    private void copiarPreOrdem(No atual, ArrayList<Task> lista) {
        if (atual == null) {
            return;
        }

        lista.add(atual.Task);

        copiarPreOrdem(atual.esquerda, lista);
        copiarPreOrdem(atual.direita, lista);
    }

    public boolean existeID(int ID) {
    return exisID(raiz, ID);
}

private boolean exisID(No atual, int ID) {
    if (atual == null) {
        return false;
    }

    if (atual.Task.getID() == ID) {
        return true;
    }

    return exisID(atual.esquerda, ID) ||
           exisID(atual.direita, ID);
}
public void remover(int ID) {
    raiz = removerPorID(raiz, ID);
}

private No removerPorID(No atual, int ID) {

    if (atual == null) {
        return null;
    }

    if (atual.Task.getID() == ID) {

        if (atual.esquerda == null) {
            return atual.direita;
        }

        if (atual.direita == null) {
            return atual.esquerda;
        }

        No sucessor = encontrarMenor(atual.direita);

        atual.Task = sucessor.Task;

        atual.direita = removerPorID(
            atual.direita, sucessor.Task.getID()
        );

        return atual;
    }

    atual.esquerda = removerPorID(atual.esquerda, ID);
    atual.direita = removerPorID(atual.direita, ID);

    return atual;
}

private No encontrarMenor(No atual) {

    while (atual.esquerda != null) {
        atual = atual.esquerda;
    }

    return atual;
}
}
