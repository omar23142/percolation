# Percolation (Java)

A Java implementation of the Percolation data type using the union–find data structure (from Princeton's `algs4` library).  
This class models an `n-by-n` grid of sites that can be open or blocked and can determine whether the system percolates (i.e., there is a path of open sites from the top row to the bottom row).

## Main idea

- The grid is represented with a 2D boolean array (`blocked`) and an index mapping (`grid`) to translate `(row, col)` into integer IDs for union–find.
- Two virtual nodes are used:
  - `virtualUpRoot` connected to all open top-row sites.
  - `virtualDownRoot` connected to all open bottom-row sites.
- The system percolates when `virtualUpRoot` and `virtualDownRoot` become connected in the union–find structure.
- To avoid **backwash** (incorrect fullness detection after percolation), a second `WeightedQuickUnionUF` without the virtual bottom node is used to determine whether a site is **full** (i.e., connected to the top).

## Features

- 1-based public API for `open`, `isOpen`, and `isFull`.
- Tracks number of open sites.
- Uses two union–find structures: one for percolation checks and one for fullness checks (backwash avoidance).
- Input validation for `n > 0`.

## Requirements

- Java 8+  
- Princeton `algs4` library (for `WeightedQuickUnionUF`)
  - Download `algs4.jar` from Princeton (Algorithms, 4th Edition) and include it on the classpath.

## API (important methods)

- `public Percolation(int n)` — create an `n-by-n` grid, all sites blocked.
- `public void open(int row, int col)` — open site (row, col). Uses 1-based indices.
- `public boolean isOpen(int row, int col)` — is the site open?
- `public boolean isFull(int row, int col)` — is the site full (connected to the top)?
- `public int numberOfOpenSites()` — number of open sites.
- `public boolean percolates()` — does the system percolate?

## Compile & Run

Assuming `Percolation.java` and `algs4.jar` are in the same folder:

```bash
# compile
javac -cp .:algs4.jar Percolation.java

# run (example; adjust classpath separator on Windows to ;)
java -cp .:algs4.jar Percolation 5 10
Percolation's main method in this version contains a basic test client (note: the current client uses hardcoded open calls for testing rather than fully random trials).

Notes & Limitations
Public methods expect 1-based indices (caller must use 1..n).

The constructor maps grid cells to integer IDs and creates two UF instances:

obj size = n*n + 2 (includes virtual top and bottom)

objfull size = n*n + 1 (includes only virtual top) — used to avoid backwash.

The provided main is a simple test harness and contains hardcoded open sequences; replace with randomized site openings for Monte Carlo experiments.

Input validation: constructor throws IllegalArgumentException if n <= 0. Many methods also validate indices.

Performance: union–find operations are amortized near-constant — suitable for percolation simulations.
Author
 Omar Almughawish 
