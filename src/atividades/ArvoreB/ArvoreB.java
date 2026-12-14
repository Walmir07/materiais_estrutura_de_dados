import java.util.Collections;

public class ArvoreB {

    private No raiz;
    private int ordem;

    public ArvoreB(int ordem) {
        this.raiz = null;
        this.ordem = ordem;
    }

    public void inserir(int valor) {

        if (raiz == null) {
            raiz = new No(valor);
            return;
        }

        No atual = raiz;

        while (!atual.folha()) {

            int i = 0;
            while (i < atual.valores.size() && valor > atual.valores.get(i)) {
                i++;
            }
            atual = atual.filhos.get(i);
        }

        atual.valores.add(valor);
        Collections.sort(atual.valores);

        if (atual.valores.size() > ordem - 1) {
            split(atual);
        }
    }

    private void split(No atual) {

        int meio = atual.valores.size() / 2;
        int valorMeio = atual.valores.get(meio);

        No esquerdo = new No();
        No direito = new No();

        esquerdo.valores.addAll(atual.valores.subList(0, meio));
        direito.valores.addAll(atual.valores.subList(meio + 1, atual.valores.size()));

        if (!atual.folha()) {
            int qtdFilhosEsquerda = meio + 1;

            esquerdo.filhos.addAll(atual.filhos.subList(0, qtdFilhosEsquerda));
            direito.filhos.addAll(atual.filhos.subList(qtdFilhosEsquerda, atual.filhos.size()));

            for (No filho : esquerdo.filhos) {
                filho.pai = esquerdo;
            }
            for (No filho : direito.filhos) {
                filho.pai = direito;
            }
        }

        if (atual.pai == null) {
            No novoPai = new No(valorMeio);
            novoPai.filhos.add(esquerdo);
            novoPai.filhos.add(direito);

            esquerdo.pai = novoPai;
            direito.pai = novoPai;

            raiz = novoPai;

        } else {
            No pai = atual.pai;

            int indiceAtual = pai.filhos.indexOf(atual);

            int i = 0;
            while (i < pai.valores.size() && valorMeio > pai.valores.get(i)) {
                i++;
            }
            pai.valores.add(i, valorMeio);

            pai.filhos.remove(indiceAtual);
            pai.filhos.add(indiceAtual, direito);
            pai.filhos.add(indiceAtual, esquerdo);

            esquerdo.pai = pai;
            direito.pai = pai;

            if (pai.valores.size() > ordem - 1) {
                split(pai);
            }
        }
    }

    public No getRaiz() {
        return raiz;
    }

    public int getOrdem() {
        return ordem;
    }
}