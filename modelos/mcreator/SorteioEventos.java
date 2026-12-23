import java.util.*;

/** Sorteio dos eventos: quem ja apareceu perde chance; quem nunca apareceu passa na frente. */
public class SorteioEventos {
    /** chance base * 1/(1+vezes)^2; o ultimo que saiu ainda cai para 1/5 disso. */
    static double peso(double base, int vezes, boolean ultimo) {
        return base / ((1.0 + vezes) * (1.0 + vezes)) * (ultimo ? 0.2 : 1.0);
    }

    static int sortear(double[] base, int[] vezes, int ultimo, Random r) {
        double total = 0;
        for (int i = 0; i < base.length; i++) total += peso(base[i], vezes[i], i == ultimo);
        double x = r.nextDouble() * total;
        for (int i = 0; i < base.length; i++) {
            x -= peso(base[i], vezes[i], i == ultimo);
            if (x < 0) return i;
        }
        return base.length - 1;
    }

    public static void main(String[] a) {
        int n = 11, jogos = 20000;
        for (boolean novo : new boolean[]{false, true}) {
            Random r = new Random(1);
            int[] ate = new int[jogos];
            long repetiu = 0, total = 0;
            for (int j = 0; j < jogos; j++) {
                double[] base = new double[n]; Arrays.fill(base, 1);
                int[] v = new int[n]; int u = -1, vistos = 0, k = 0;
                while (vistos < n) {
                    int e = novo ? sortear(base, v, u, r) : r.nextInt(n);
                    if (e == u) repetiu++;
                    if (v[e]++ == 0) vistos++;
                    u = e; k++; total++;
                }
                ate[j] = k;
            }
            Arrays.sort(ate);
            System.out.printf("%s: ver os %d eventos leva em media %.1f sorteios; em 95%% dos jogos ate %d; seguidos iguais %.1f%%%n",
                novo ? "com menos chance" : "sorteio comum", n, Arrays.stream(ate).average().getAsDouble(), ate[jogos * 95 / 100], 100.0 * repetiu / total);
        }
    }
}