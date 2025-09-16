public class UnionFind {


    private Node[] node;
    public UnionFind(int n) {
        node = new Node[n];
    }

    public void makeSet() {
        for (int i = 0; i < node.length; i++) {
            node[i] = new Node(null, i, 0);
            node[i].parent = node[i];
        }
    }

    public int find(int x) {
        while (node[x].parent.val != x) {
            x = node[x].parent.val;
        }
        return x;
    }

    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (node[rootX].rank > node[rootY].rank) {
            node[rootY].parent = node[rootX];
        } else {
            node[rootX].parent = node[rootY];
            if (node[rootX].rank > node[rootY].rank) {
                node[rootY].rank++;
            }
        }
    }


    class Node {
        private int val;
        private int rank;
        private Node parent;

        public Node(Node parent, int val, int rank) {
            this.val = val;
            this.parent = parent;
            this.rank = rank;
        }
    }
}
