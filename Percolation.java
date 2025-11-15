import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private int n;
    private boolean[][] blocked;
    private int[][] grid;
    private int opensite = 0;
    private int virtualuproot;
    private int virtualdownroot;
    private WeightedQuickUnionUF obj;
    private WeightedQuickUnionUF objfull;


    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0)
            throw new IllegalArgumentException("Grid size must be greater than 0 ");
        this.n = n;
        // this.blocked = new boolean[n][n];
        this.blocked = new boolean[n][n];
        this.grid = new int[n][n];
        this.virtualdownroot = n * n + 1;
        this.virtualuproot = n * n;
        this.obj = new WeightedQuickUnionUF(n * n + 2);
        this.objfull = new WeightedQuickUnionUF(n * n + 1);
        int k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = k + j;
                if (j == n - 1)
                    k = grid[i][j] + 1;
                blocked[i][j] = true;
                // System.out.println(grid[i][j]);

            }
        }
    }


    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {

        row = row - 1;
        col = col - 1;


        if (!isvalidindex(row, col))
            throw new IllegalArgumentException("Grid size must be less than n");


        // ArrayList<Integer> neghbor = new ArrayList<>();
        if (row == 0) {
            obj.union(virtualuproot, grid[row][col]);
            objfull.union(virtualuproot, grid[row][col]);
        }
        if (row == n - 1)
            obj.union(virtualdownroot, grid[row][col]);
        if (!blocked[row][col])
            return;
        blocked[row][col] = false;
        opensite += 1;
        // System.out.println("Opened site: (" + row + ", " + col + ")" + open_site);


        if (row - 1 >= 0 && isOpen(row - 1, col, 1)) {
            // neghbor.add(grid[row - 1][col]);
            obj.union(grid[row - 1][col], grid[row][col]);
            objfull.union(grid[row - 1][col], grid[row][col]);
        }
        if (row + 1 < n && isOpen(row + 1, col, 1)) {
            // neghbor.add(grid[row + 1][col]);
            obj.union(grid[row + 1][col], grid[row][col]);
            objfull.union(grid[row + 1][col], grid[row][col]);
        }
        if (col - 1 >= 0 && isOpen(row, col - 1, 1)) {
            // neghbor.add(grid[row][col - 1]);
            obj.union(grid[row][col - 1], grid[row][col]);
            objfull.union(grid[row][col - 1], grid[row][col]);

        }
        if (col + 1 < n && isOpen(row, col + 1, 1)) {
            // neghbor.add(grid[row][col + 1]);
            obj.union(grid[row][col + 1], grid[row][col]);
            objfull.union(grid[row][col + 1], grid[row][col]);
        }


    }


    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {

        row = row - 1;
        col = col - 1;
        if (!isvalidindex(row, col))
            throw new IllegalArgumentException("Grid size must be less than n");

        if (!blocked[row][col])
            return true;
        return false;
    }

    private boolean isOpen(int row, int col, int c) {
        if (!blocked[row][col])
            return true;
        return false;
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        // int index = get_index(row, col);
        row = row - 1;
        col = col - 1;
        if (!isvalidindex(row, col))
            throw new IllegalArgumentException("Grid size must be less than n");
        if (!blocked[row][col]) {
            int root = objfull.find(grid[row][col]);
            int uproot = objfull.find(virtualuproot);
            if (root == uproot)
                return true;
        }
        return false;
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        // int total = n * n;
        // float x = open_site / total;
        int x = opensite;
        // System.out.print("the open site number" + x);
        return x;
    }

    // does the system percolate?
    public boolean percolates() {
        int uproot = obj.find(virtualuproot);
        int downroot = obj.find(virtualdownroot);
        if (uproot == downroot)
            return true;

        return false;
    }

    // private int get_index(int row, int col) {
    // int index = row * n + col;
    // System.out.println("Accessing index: " + index);
    // return index;
    //}

    private boolean isvalidindex(int i, int j) {
        if (i >= 0 && i < n && j >= 0 && j < n) {

            return true;
        }
        return false;
    }

    // test client (optional)
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java PercolationTest <n> <t>");
            return;
        }

        int n = Integer.parseInt(args[0]); // Size of the grid
        int t = Integer.parseInt(args[1]); // Number of trials

        if (n <= 0 || t <= 0) {
            System.out.println("Both n and t must be positive integers.");
            return;
        }

        int percolationCount = 0; // Count how many trials resulted in percolation

        for (int trial = 0; trial < t; trial++) {
            Percolation p = new Percolation(n);
            // Open sites randomly until the system percolates
            while (!p.percolates()) {
                // int i = StdRandom.uniformInt(n); // Random row index
                // int j = StdRandom.uniformInt(n); // Random column index
                if (n > 1) {
                    // for (int i = 0; i < n; i++) {
                    // for (int j = 0; j < n; j++) {
                    // System.out.println(" " + i + " " + j);
                    p.open(1, 6);
                    p.isOpen(1, 1);
                    p.isFull(1, 6);
                    p.open(2, 6);
                    p.isFull(2, 6);
                    p.open(3, 6);
                    p.isFull(3, 6);
                    p.open(4, 6);
                    p.isFull(4, 6);
                    p.open(5, 6);
                    p.isFull(5, 6);
                    p.open(5, 5);
                    p.isFull(5, 5);
                    p.open(4, 4);
                    p.isFull(4, 4);
                    p.open(3, 4);
                    p.isFull(3, 4);
                    p.open(2, 4);
                    p.isFull(2, 4);
                    p.open(2, 3);
                    p.isFull(2, 3);
                    p.open(2, 2);
                    p.isFull(2, 2);
                    p.open(2, 1);
                    p.isFull(2, 1);
                    p.open(3, 1);
                    p.isFull(2, 1);
                    p.open(4, 1);
                    p.isFull(4, 1);
                    p.open(5, 1);
                    p.isFull(5, 1);
                    p.open(5, 2);
                    p.isFull(5, 2);
                    p.open(6, 2);
                    p.isFull(6, 2);
                    p.open(5, 4);
                    p.isFull(5, 4);


                }
                else {
                    p.open(0, 0);

                }


                // System.out.println("i: " + i);
                // System.out.println("j: " + j);
            }


            percolationCount++; // Increment count if the system percolates
            System.out.println("Trial " + (trial + 1) + ": The system percolates!");

        }

        // Print the total number of percolations after all trials
        System.out.println("Total percolation in " + t + " trials: " + percolationCount);

    }


}





