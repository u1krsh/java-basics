package graphs;

import java.util.Arrays;

public class graphUsingAdjMat {
    int V;

    boolean[][] adjMat;

    public graphUsingAdjMat(int V) {
        this.V = V;
        adjMat  = new boolean[V][V];
    }
    //undirected graph
    void addEdge(int u, int v){
        adjMat[u][v] = true;
        adjMat[v][u] = true;
    }

    @Override
    public String toString() {
        return "graphUsingAdjMat{" +
                "V=" + V +
                ", adjMat=" + Arrays.deepToString(adjMat) +
                '}';
    }
}
