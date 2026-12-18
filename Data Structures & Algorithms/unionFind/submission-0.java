class UnionFind {

    private final Map<Integer, Integer> par;
    private final Map<Integer, Integer> rank;
    private int numComponents;
    
    public UnionFind(int n) {
        this.par = new HashMap<>(n);
        this.rank = new HashMap<>(n);
        this.numComponents = n;
        for (int i = 0; i < n; i++) {
            par.put(i,i);
            rank.put(i, 0);
        }
    }

    public int find(int x) {
        if (x != par.get(x)) {
            par.put(x, find(par.get(x)));
        }
        return par.get(x);
    }

    public boolean isSameComponent(int x, int y) {
        return find(x) == find(y);
    }

    public boolean union(int x, int y) {
        int px = find(x);
        int py = find(y);
        if (px == py) {
            return false;
        }
        if (rank.get(px) > rank.get(py)) {
            par.put(px, py);
        } else if (rank.get(px) < rank.get(py)) {
            par.put(py, px);
        } else {
            par.put(px, py);
            rank.put(py, rank.get(py) + 1);
        }
        this.numComponents--;
        return true;
    }

    public int getNumComponents() {
        return this.numComponents;
    }
}
