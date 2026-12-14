public class TesteB {

    public static void imprimir(No no, int nivel) {
        if (no == null) return;
        
        System.out.println("    ".repeat(nivel) + "Nível " + nivel + ": " + no.getValores());
        
        for (No filho : no.getFilhos()) {
            imprimir(filho, nivel + 1);
        }
    }


    public static void main(String[] args) {
        ArvoreB arvore = new ArvoreB(4);

        int[] valores = {10, 20, 5, 6, 12, 30, 7, 17};
        for (int v : valores) {
            arvore.inserir(v);
        }

        imprimir(arvore.getRaiz(), 0);
    }
    
}
