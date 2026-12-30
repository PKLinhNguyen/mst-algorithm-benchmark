# Minimum Spanning Tree Algorithm Benchmark

A Java application that implements and compares Kruskal's and Prim's algorithms for finding minimum spanning trees (MSTs) in weighted, undirected graphs.

Originally developed for CSE 3318 (Algorithms) at the University of Texas at Arlington.

## Features

- Load weighted graphs from text files
- Compute minimum spanning trees using Kruskal's or Prim's algorithm
- Compare MST weights and execution times
- Generate random connected graphs for performance benchmarking
- Test disconnected graphs and invalid vertex inputs

## Project Structure

```text
MSTProject/
├── src/
│   └── MSTProject.java
├── input/
│   ├── connected.txt
│   ├── disconnected.txt
│   ├── invalid.txt
│   ├── test1.txt
│   └── test2.txt
├── .gitignore
└── README.md
```

## Getting Started

### Requirements

- Java Development Kit (JDK)
- Terminal or Eclipse IDE

### Compile and Run

From the project directory:

```bash
javac -d bin src/MSTProject.java
java -cp bin MSTProject
```

### Usage

1. Select option 1 to load a graph.
2. Enter a file path, such as `input/connected.txt`.
3. Select an algorithm or benchmark:

| Option | Function |
|--------|----------|
| 2 | Run Kruskal's algorithm |
| 3 | Run Prim's algorithm |
| 4 | Compare both algorithms |
| 5 | Run performance benchmarks |

## Input Format

The first line contains the number of vertices and edges. Each subsequent line contains two vertex indices and the corresponding edge weight.

Vertices are zero-indexed, and edge weights must be positive.

Example:

```text
4 5
0 1 2
0 2 6
1 2 3
1 3 5
2 3 4
```

## Test Cases

| Input file | Purpose | Expected result |
|------------|---------|-----------------|
| connected.txt | Connected graph | MST weight: 11 |
| test1.txt | Small connected graph | MST weight: 9 |
| test2.txt | Connected graph | MST weight: 11 |
| disconnected.txt | Disconnected graph | No complete MST |
| invalid.txt | Invalid vertex indices | Input validation |

## Performance Benchmark

The benchmark generates random connected graphs with 10, 30, 60, 100, and 200 vertices.

Both algorithms are executed five times per graph size, and their average execution times are reported in milliseconds.

## Concepts Demonstrated

- Graph algorithms
- Algorithm performance analysis
- Data structures
- File I/O
- Input validation
- Java programming

## Author

Linh Nguyen (Computer Science, UT Arlington)