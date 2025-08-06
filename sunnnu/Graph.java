
import java.util.*;

public class Graph {
    private int vertices;
    private LinkedList<Integer>[] adjList;

    Graph(int v) {
        vertices = v;
        adjList = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    void addEdge(int src, int dest) {
        adjList[src].add(dest);
        adjList[dest].add(src);
    }

    void dfs(int node, boolean[] visited, LinkedList<Integer>[] adjList) {
        visited[node] = true;
        System.out.print(node + " ");
        for (int neghibor : adjList[node]) {
            if (!visited[neghibor]) {
                dfs(neghibor, visited, adjList);
            }
        }
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : adjList[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    void display() {
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " --> ");
            for (int node : adjList[i]) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 4);

        g.display();
        boolean visited[] = new boolean[5];
        g.dfs(0, visited, g.adjList);
        System.out.println("dfs");
        g.bfs(0);
        System.out.println("bfs");

    }
}
