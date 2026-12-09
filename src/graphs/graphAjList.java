package graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class graphAjList {
    int V;
    List<Integer>[] adjList;

    public graphAjList(int V) {
        this.V = V;
        this.adjList = new LinkedList[V];
        for(int i =0;i<V;i++){
            adjList[i] = new LinkedList<>();
        }
    }



    void addEdge(int u, int v, boolean und){
        adjList[u].add(v);
        if(und){
            adjList[v].add(u);
        }
    }

    @Override
    public String toString() {
        return "graphAjList{" +
                "V=" + V +
                ", adjList=" + Arrays.deepToString(adjList) +
                '}';
    }
}
