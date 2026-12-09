
import java.util.*;

public class IncreasingWalk {

    static class Edge {
        int u, v;
        long w;

        Edge(int u, int v, long w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    static void solve(Scanner sc) {

        int n = sc.nextInt();
        int m = sc.nextInt();

        Edge[] edges = new Edge[m];

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            long w = sc.nextLong();

            edges[i] = new Edge(u, v, w);
        }

        Arrays.sort(edges, Comparator.comparingLong(e -> e.w));

        long[] best = new long[n + 1];

        long ans = 0;

        int i = 0;

        while (i < m) {

            int j = i;

            while (j < m && edges[j].w == edges[i].w) {
                j++;
            }

            long[] updates = new long[j - i];

            for (int k = i; k < j; k++) {

                Edge e = edges[k];

                updates[k - i] =
                    e.w + Math.max(best[e.u], best[e.v]);

            }

            for (int k = i; k < j; k++) {

                Edge e = edges[k];

                long candidate = updates[k - i];

                best[e.u] = Math.max(best[e.u], candidate);
                best[e.v] = Math.max(best[e.v], candidate);

                ans = Math.max(ans, candidate);
            }

            i = j;
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            solve(sc);
        }

        sc.close();
    }
}
