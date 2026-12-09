package graphs;


import CodeForcesContest2.E;

import java.util.LinkedList;
import java.util.List;

class Edge{
    int u;
    int v;
    int weight;


    public Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Edge{" +
                "u=" + u +
                ", v=" + v +
                ", weight=" + weight +
                '}';
    }
}


public class graphUsingEdgeList {
    int V;
    List<Edge> l ;


    public graphUsingEdgeList(int V) {
        this.V = V;
        l = new LinkedList<>();
    }

    public void addEdge(int u , int v, int weight){

        l.add(new Edge(u,v,weight));
//        l.add(new Edge(v,u,weight));
    }

    @Override
    public String toString() {
        return "graphUsingEdgeList{" +
                "V=" + V +
                ", l=" + l +
                '}';
    }
}