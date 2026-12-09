import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();

        int col = sc.nextInt();

        char[][] matrix = new char[row][col];
        int startR = -1, startC = -1;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j] = sc.next().charAt(0);

                if (matrix[i][j] == 'R') {
                    startR = i;
                    startC = j;
                }
            }
        }

        boolean[][] visited = new boolean[row][col];
        System.out.println("\nRabbit to Carrot:");
        bfs(matrix, startR, startC, visited, row, col);

        sc.close();
    }

    public static void bfs(char[][] matrix, int i, int j, boolean[][] visited, int row, int col) {
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[] { i, j, 0 });
        visited[i][j] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int dist = curr[2];

            if (matrix[r][c] == 'C') {

                System.out.println("Shortest Distance: " + dist);
                return;
            }

            for (int k = 0; k < 4; k++) {
                int newR = r + dr[k];
                int newC = c + dc[k];

                if (newR >= 0 && newR < row && newC >= 0 && newC < col
                        && !visited[newR][newC] && matrix[newR][newC] != '#') {
                    visited[newR][newC] = true;
                    q.add(new int[] { newR, newC, dist + 1 });
                }
            }
        }
        System.out.println("Carrot Not Found!");
    }
}
