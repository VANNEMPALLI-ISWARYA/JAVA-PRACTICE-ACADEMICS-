class Graph1 {
    int v;
    int[][] arr;

    Graph1(int v) {
        this.v = v;
        arr = new int[v][v];
    }

    void addEdge(int x, int y) {
        arr[x][y] = 1;
        arr[y][x] = 1;
    }

    void display() {
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class graphs1 {
    public static void main(String[] args) {
        Graph1 ob = new Graph1(5);
        ob.addEdge(3, 0);
        ob.addEdge(0, 1);
        ob.addEdge(0, 2);
        ob.addEdge(1, 3);
        ob.addEdge(2, 4);
        ob.addEdge(3, 4);
        ob.display();
    }
}
