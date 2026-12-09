
public class No {
    Task Task;
    No esquerda;
    No direita;

    public No(Task Task) {
        this.Task = Task;
        this.esquerda = null;
        this.direita = null;
    }
}