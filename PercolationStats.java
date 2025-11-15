/* *****************************************************************************
 *  Name:              Alan Turing
 *  Coursera User ID:  123456
 *  Last modified:     1/1/2019
 **************************************************************************** */


import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

public class PercolationStats {
    private int n;
    private int trials;
    private double mean;
    private double stddev;
    private double confidenceinterval;
    private double[] opensites;
    private Percolation obj;
    private static final double CONFIDENCE95 = 1.96;


    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0)
            throw new IllegalArgumentException("n and trials must be greater than 0");
        this.n = n;
        int i = 0;
        this.mean = 0.0;
        opensites = new double[trials];
        while (i < trials) {
            this.obj = new Percolation(n);
            while (!obj.percolates()) {
                int h = StdRandom.uniformInt(n);
                int k = StdRandom.uniformInt(n);
                h = h + 1;
                k = k + 1;
                // System.out.println("open_sites: " + h);
                // System.out.println("open_sites: " + k);
                obj.open(h, k);
            }
            opensites[i] = (obj.numberOfOpenSites()) / (double) (n * n);
            i++;
        }
        // System.out.println("open_sites: " + open_sites);


    }


    // sample mean of percolation threshold
    public double mean() {
        // double total = 0.0;
        // for (int i = 0; i < open_sites.length; i++) {
        //    total = open_sites[i] + total;
        //}
        // mean = (total / open_sites.length);

        mean = StdStats.mean(opensites);
        return mean;
    }

    // sample standard deviation of percolation threshold

    public double stddev() {
        // ArrayList<Double> difrent = new ArrayList<Double>();
        // double sum = 0.0;
        // double x;
        // double y;
        // double mean_seq;
        // if (mean == 0.0)
        //    mean = mean();
        // for (double i : open_sites) {
        //    i = i / (n * n);
        //    x = Math.abs(i - mean);
        //    y = x * x;
        //   sum = y + sum;
        //}
        // mean_seq = sum / (open_sites.length - 1);
        // stddev = Math.sqrt(mean_seq);
        stddev = StdStats.stddev(opensites);
        return stddev;
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        double s = stddev();
        double m = mean();
        double e = CONFIDENCE95 * (s / Math.sqrt(opensites.length));
        confidenceinterval = m - e;
        return confidenceinterval;
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        double confidencehi;

        double s = stddev();
        double m = mean();
        confidencehi = m + CONFIDENCE95 * (s / Math.sqrt(opensites.length));
        return confidencehi;
    }

    // test client (see below)
    public static void main(String[] args) {
        if (args.length != 2)
            throw new IllegalArgumentException("the argument must be 2");
        int n = Integer.parseInt(args[0]);
        int t = Integer.parseInt(args[1]);
        if (n < 0 || t < 0)
            throw new IllegalArgumentException("the argument mrst be great than 0");
        PercolationStats obj = new PercolationStats(n, t);
        double m = obj.mean();
        double std = obj.stddev();
        double confl = obj.confidenceLo();
        double confh = obj.confidenceHi();
        System.out.println("mean                   =" + m);
        System.out.println("stddev                 = " + std);
        System.out.println("95% confidence interval= " + "[" + confl + "," + confh + "]");
    }

}

