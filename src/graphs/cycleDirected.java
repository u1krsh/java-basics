package graphs;

import CodeForces1074.A;

import java.util.ArrayList;

public class cycleDirected {
    static class Edge {
        int src;
        int dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {

            graph[i] = new ArrayList<Edge>();
        }
            graph[0].add(new Edge(0, 2));

            graph[1].add(new Edge(1, 0));

            graph[2].add(new Edge(2, 3));


    }

    public static boolean isCycle(ArrayList<Edge>[] graph, boolean[] visited, int curr, boolean[] rec){

        visited[curr] = true;
        rec[curr] = true;


        for(int i =0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(rec[e.dest]){ // cycle
                return true;
            }
            else if(!visited[e.dest]){
                if(isCycle(graph, visited, e.dest, rec)){
                    return true;
                }
            }
        }
        rec[curr] = false;
        return false;
    }

    static void main() {
        int V = 4;

        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);
        boolean[] visited = new boolean[V];
        boolean[] rec = new boolean[V];

        for(int i =0; i<V;i++){
            if(!visited[i]){
                boolean x =  isCycle(graph, visited, 0, rec);
                if(x){
                    System.out.println(x);
                    break;
                }
                else System.out.println(false); break;
            }
        }
    }
}

