public class MochilaMemoization {
    private final Item[] itens;
    private final int capacidade;
    private final Integer[][] memo;

    public MochilaMemoization(
            Item[] itens,
            int capacidade
    ) {
        this.itens = itens;
        this.capacidade = capacidade;
        // memo[i][w] == null significa "ainda não calculado".
        this.memo = new Integer[itens.length + 1][capacidade + 1];
    }

    /**
     * Melhor valor considerando os primeiros {@code i} itens (índices 0..i-1)
     * com capacidade restante {@code w}.
     */
    private int resolver(int i, int w) {
        // Caso-base: sem itens sobrando OU sem capacidade → valor 0.
        if (i == 0 || w == 0) {
            return 0;
        }

        // Se já resolvemos este subproblema, reaproveita (memoização).
        if (memo[i][w] != null) {
            return memo[i][w];
        }

        Item item = itens[i - 1];        // item i (recursão) = índice i-1 (array)
        int peso = item.peso();
        int valor = item.valor();

        int resultado;
        if (peso > w) {
            // Caso 1 — o item NÃO cabe: ignora e segue com os anteriores.
            resultado = resolver(i - 1, w);
        } else {
            // Caso 2 — o item cabe: escolhe o máximo entre deixar e levar.
            int deixar = resolver(i - 1, w);                   // não usa o item i
            int levar  = resolver(i - 1, w - peso) + valor;    // usa o item i
            resultado = Math.max(deixar, levar);
        }

        memo[i][w] = resultado;
        return resultado;
    }

    public int getValorMaximo() {
        return resolver(itens.length, capacidade);
    }
}
