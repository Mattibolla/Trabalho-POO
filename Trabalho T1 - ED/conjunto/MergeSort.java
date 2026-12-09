
import java.util.ArrayList;

public class MergeSort {

    public static void ordenar(ArrayList<Task> Task) {
        if (Task.size() > 1) {
            mergeSort(Task, 0, Task.size() - 1);
        }
    }

    private static void mergeSort(ArrayList<Task> Task, int inicio, int fim) {

        if (inicio < fim) {
            int meio = (inicio + fim) / 2;

            mergeSort(Task, inicio, meio);
            mergeSort(Task, meio + 1, fim);

            intercalar(Task, inicio, meio, fim);
        }
    }

    private static void intercalar(ArrayList<Task> Task,
                                   int inicio, int meio, int fim) {

        ArrayList<Task> auxiliar = new ArrayList<>();

        int i = inicio;
        int j = meio + 1;

        while (i <= meio && j <= fim) {

            if (comparar(Task.get(i), Task.get(j)) <= 0) {
                auxiliar.add(Task.get(i));
                i++;
            } else {
                auxiliar.add(Task.get(j));
                j++;
            }
        }

        while (i <= meio) {
            auxiliar.add(Task.get(i++));
        }

        while (j <= fim) {
            auxiliar.add(Task.get(j++));
        }

        for (int k = 0; k < auxiliar.size(); k++) {
            Task.set(inicio + k, auxiliar.get(k));
        }
    }

    private static int comparar(Task t1, Task t2) {

        int prioridade1 = obterPrioridade(t1.getpriority());
        int prioridade2 = obterPrioridade(t2.getpriority());

        if (prioridade1 != prioridade2) {
            return Integer.compare(prioridade1, prioridade2);
        }

        return t1.getdate().compareTo(t2.getdate());
    }

    private static int obterPrioridade(String prioridade) {

        switch (prioridade.toLowerCase().trim()) {
            case "alta":
                return 1;

            case "media":
            case "média":
                return 2;

            case "baixa":
                return 3;

            default:
                return 4;
        }
    }
}