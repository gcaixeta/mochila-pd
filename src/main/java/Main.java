public class Main {
    public static void main(String[] args) {
        // Item(nome, valor, peso)

        // Exemplo 1 — caso clássico com capacidade 5.
        Item[] exemplo1 = {
                new Item("Livro", 5, 4),
                new Item("IPod", 3, 3),
                new Item("Fone de ouvido", 1, 1),
                new Item("Bone", 4, 2)
        };
        rodarExemplo("Exemplo 1", exemplo1, 5);

        // Exemplo 2 — mochila pequena, só cabe o item mais leve.
        Item[] exemplo2 = {
                new Item("Notebook", 10, 8),
                new Item("Camera", 7, 5),
                new Item("Carregador", 2, 1)
        };
        rodarExemplo("Exemplo 2", exemplo2, 3);

        // Exemplo 3 — capacidade generosa, dá para levar quase tudo.
        Item[] exemplo3 = {
                new Item("Barraca", 15, 12),
                new Item("Saco de dormir", 9, 6),
                new Item("Lanterna", 4, 2),
                new Item("Comida", 8, 5),
                new Item("Agua", 6, 3)
        };
        rodarExemplo("Exemplo 3", exemplo3, 20);

        // Exemplo 4 — nenhum item cabe: resultado deve ser 0.
        Item[] exemplo4 = {
                new Item("Halter", 20, 10),
                new Item("Tijolo", 5, 8)
        };
        rodarExemplo("Exemplo 4", exemplo4, 4);
    }

    private static void rodarExemplo(String titulo, Item[] itens, int capacidade) {
        MochilaTabulation tabulation = new MochilaTabulation(itens, capacidade);
        MochilaMemoization memoization = new MochilaMemoization(itens, capacidade);

        int valorTabulation = tabulation.getValorMaximo();
        int valorMemoization = memoization.getValorMaximo();

        System.out.printf("%s (capacidade = %d)%n", titulo, capacidade);
        System.out.printf("  Tabulation  -> valor maximo = %d%n", valorTabulation);
        System.out.printf("  Memoization -> valor maximo = %d%n", valorMemoization);
        System.out.printf("  Resultados coincidem? %b%n", valorTabulation == valorMemoization);

        System.out.println("  Estado da tabela dp:");
        tabulation.imprimirTabela();
        System.out.println();
    }
}
