
import java.util.*;

public class Dijkstra {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int n = sc.nextInt();

        System.out.print("Enter edges: ");
        int e = sc.nextInt();

        int[][] graph = new int[n+1][n+1];

        int[] dist = new int[n+1];
        int[] parent = new int[n+1];
        boolean[] visited = new boolean[n+1];

        Arrays.fill(dist, 999999);
        Arrays.fill(parent, -1);

        for (int i = 1; i <= n; i++) {
            Arrays.fill(graph[i], 999999);
            graph[i][i] = 0;
        }

        System.out.println("Enter source, destination and weight:");

        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph[u][v] = w;
            graph[v][u] = w;
        }

        System.out.print("Enter starting vertex: ");
        int source = sc.nextInt();

        System.out.print("Enter destination vertex: ");
        int dest = sc.nextInt();

        dist[source] = 0;

        for (int i = 1; i <= n; i++) {

            int u = -1;

            for (int j = 1; j <= n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u]))
                    u = j;
            }

            if (u == -1 || dist[u] == 999999)
                break;

            visited[u] = true;

            for (int v = 1; v <= n; v++) {
                if (!visited[v] && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        if (dist[dest] == 999999) {
            System.out.println("No path exists.");
        } else {
            System.out.println("Shortest distance: " + dist[dest]);

            int[] path = new int[n+1];
            int count = 0;

            for (int v = dest; v != -1; v = parent[v])
                path[count++] = v;

            System.out.print("Shortest path: ");

            for (int i = count-1; i >= 0; i--) {
                System.out.print(path[i]);
                if (i > 0) System.out.print(" -> ");
            }
        }

        sc.close();
    }
}
