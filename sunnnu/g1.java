import java.util.ArrayList;

public class g1 {
    int src;
    int dest;
    g1(int u,int v){
        this.src=u;
        this.dest=v;
    }
    static void addedge(ArrayList<Edge>[] graph){


    }

}

    public static void main(String[] args) {
        int v = 7;
        ArrayList<Edge>[] graph = new ArrayList[v];
        createGraph(graph);
        for (int i = 0; i < graph.length; i++) {
            System.out.println(i + ":");
        }
}
