public class Edge {

    private int e1;
    private int e2;
    private int weight;

    public Edge(int e1, int e2, int weight) {
        this.e1 = e1;
        this.e2 = e2;
        this.weight = weight;
    }

    public int getEdge1() {
        return e1;
    }

    public int getEdge2() {
        return e2;
    }

    public int getEdgeWeight() {
        return weight;
    }
}
