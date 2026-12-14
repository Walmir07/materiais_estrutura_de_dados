import java.util.ArrayList;
import java.util.List;

public class No {

    List<Integer> valores;
    List<No> filhos;
    No pai;

    public No() {
        this.valores = new ArrayList<>();
        this.filhos = new ArrayList<>();
        this.pai = null;
    }

    public No(int valor) {
        this();
        this.valores.add(valor);
    }

    public boolean folha() {
        return filhos.isEmpty();
    }

    public List<Integer> getValores() {
        return valores;
    }

    public List<No> getFilhos() {
        return filhos;
    }

    public No getPai() {
        return pai;
    }
}
