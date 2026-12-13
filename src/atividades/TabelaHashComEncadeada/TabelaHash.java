import java.util.LinkedList;
import java.util.Iterator;

public class TabelaHash {

    private LinkedList<Par>[] tabela;

    public TabelaHash(int tamanho) {
        tabela = new LinkedList[tamanho];

        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int hash(int matricula) {
        return matricula % tabela.length;
    }

    public String pegarValor(int matricula) {
        int posicao = hash(matricula);

        for (Par par : tabela[posicao]) {
            if (par.getMatricula() == matricula) {
                return par.getNome();
            }
        }

        return null;
    }

    public void inserirValor(int matricula, String nome) {
        int posicao = hash(matricula);

        for (Par par : tabela[posicao]) {
            if (par.getMatricula() == matricula) {
                par.setNome(nome);
                return;
            }
        }

        tabela[posicao].addLast(new Par(matricula, nome));
    }

    public void removerValor(int matricula) {
        int posicao = hash(matricula);

        Iterator<Par> it = tabela[posicao].iterator();

        while (it.hasNext()) {
            Par par = it.next();

            if (par.getMatricula() == matricula) {
                it.remove();
                return;
            }
        }
    }
}
