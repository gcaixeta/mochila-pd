public class MochilaTabulation {
    private final Item[] itens;
    private final int capacidade;
    private final int[][] dp;

    public MochilaTabulation(
            Item[] itens,
            int capacidade
    ) {
        this.itens = itens;
        this.capacidade = capacidade;
        this.dp = new int[itens.length + 1][capacidade + 1];
        preencherTabela();
    }

    private void preencherTabela() {
        int n = itens.length;

        // Caso-base dp[0][w] = 0 já está garantido pela inicialização do array.

        for (int i = 1; i <= n; i++) {
            Item item = itens[i - 1];        // item i (tabela) = índice i-1 (array)
            int peso = item.peso();
            int valor = item.valor();

            for (int w = 0; w <= capacidade; w++) {
                if (peso > w) {
                    // Caso 1 — o item NÃO cabe: herda o resultado dos itens anteriores.
                    dp[i][w] = dp[i - 1][w];
                } else {
                    // Caso 2 — o item cabe: escolhe o máximo entre deixar e levar.
                    int deixar = dp[i - 1][w];                   // não usa o item i
                    int levar  = dp[i - 1][w - peso] + valor;    // usa o item i:
                    //   ganha 'valor', gasta 'peso',
                    //   sobra (w - peso) para os anteriores
                    dp[i][w] = Math.max(deixar, levar);
                }
            }
        }
    }

    public int getValorMaximo() {
        return dp[itens.length][capacidade];
    }

    /**
     * Imprime o estado da tabela dp.
     * As colunas representam a capacidade (w = 0..capacidade) e cada linha
     * representa o subconjunto formado pelos primeiros i itens.
     */
    public void imprimirTabela() {
        // Cabeçalho: rótulo da linha + as capacidades (colunas).
        System.out.printf("%-18s", "itens \\ w");
        for (int w = 0; w <= capacidade; w++) {
            System.out.printf("%4d", w);
        }
        System.out.println();

        for (int i = 0; i <= itens.length; i++) {
            // Rótulo da linha: {} na linha 0, senão o nome do último item incluído.
            String rotulo = (i == 0) ? "{}" : itens[i - 1].nome();
            System.out.printf("%-18s", rotulo);

            for (int w = 0; w <= capacidade; w++) {
                System.out.printf("%4d", dp[i][w]);
            }
            System.out.println();
        }
    }
}
