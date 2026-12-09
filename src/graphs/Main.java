package graphs;

public class Main {

    public static void main(String[] args) {
        graphUsingEdgeList g = new graphUsingEdgeList(4);
        graphUsingAdjMat gAj = new graphUsingAdjMat(4);

        graphAjList gal = new graphAjList(4);
        gal.addEdge(1,2,true);
        gal.addEdge(0,3,true);
        gal.addEdge(1,3,true);
        gal.addEdge(2,3,true);
        System.out.println(gal);

        gAj.addEdge( 1, 2);
        gAj.addEdge( 0, 3);
        gAj.addEdge( 1, 3);
        gAj.addEdge( 2, 3);
//        System.out.println(gAj);
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 20);
        g.addEdge(1, 2, 30);
        g.addEdge(2, 0, 40);
        g.addEdge(2, 3, 50);
        g.addEdge(3, 3, 60);
//        System.out.println(g);
    }
}
