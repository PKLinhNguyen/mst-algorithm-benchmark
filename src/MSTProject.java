// Linh Nguyen (CSE 3318 - 005)
// Project 4: Compare Kruskal's and Prim's algorithms

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class MSTProject {

    // Each edge connects two vertices and has a weight
    static class Edge {
        int start;
        int end;
        int weight;

        Edge(int start, int end, int weight) {
            this.start = start;
            this.end = end;
            this.weight = weight;
        }
    }

    static int vertexCount;
    static Edge[] edges;
    static int edgeCount;
    static int[][] graph; // graph[a][b] = weight

    // Read the graph from a file
    static void loadGraph(String filename)
    		throws FileNotFoundException {
        Scanner file = new Scanner(new File(filename));
        int vertices = file.nextInt();
        int count = file.nextInt();

        if (vertices < 1 || count < 0) {
        	System.out.println("Invalid graph size.");
            file.close();
            return;
        }

        int[][] newGraph = new int[vertices][vertices];
        Edge[] newEdges = new Edge[count];
        for (int i = 0; i < count; i++) {
            int a = file.nextInt();
            int b = file.nextInt();
            int weight = file.nextInt();
            if (a < 0 || b < 0 || a >= vertices || b >= vertices || a == b || weight <= 0
                    || newGraph[a][b] != 0) {
            	System.out.println("Invalid edge on line " + (i + 2));
                file.close();
                return;
            }
            newGraph[a][b] = weight;
            newGraph[b][a] = weight;
            newEdges[i] = new Edge(a, b, weight);
        }
        file.close();
        vertexCount = vertices;
        edgeCount = count;
        graph = newGraph;
        edges = newEdges;
        System.out.println("Loaded " + vertices + " vertices and " + count + " edges");
    }

    // Find which group a vertex belongs to
    static int findRoot(int[] parent, int vertex) {
        while (parent[vertex] != vertex) {
            vertex = parent[vertex];
        }
        return vertex;
    }

    // Kruskal
    static int kruskal(boolean showEdges) {
        Edge[] sorted = new Edge[edgeCount];
        for (int i = 0; i < edgeCount; i++) sorted[i] = edges[i];

        // Insertion sort
        for (int i = 1; i < sorted.length; i++) {
            Edge current = sorted[i];
            int j = i - 1;
            while (j >= 0 && sorted[j].weight > current.weight) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = current;
        }

        int[] parent = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) parent[i] = i;

        int total = 0;
        int chosen = 0;
        for (int i = 0; i < sorted.length && chosen < vertexCount - 1; i++) {
            Edge edge = sorted[i];
            int rootA = findRoot(parent, edge.start);
            int rootB = findRoot(parent, edge.end);
            if (rootA != rootB) {
                parent[rootA] = rootB; // Join the two groups
                total += edge.weight;
                chosen++;
                if (showEdges) printEdge(edge.start, edge.end, edge.weight);
            }
        }
        if (chosen != vertexCount - 1) {
            if (showEdges) {
                System.out.println("Graph is disconnected. No MST exists.");
            }
            return -1;
        }

        if (showEdges) {
            System.out.println("Total weight: " + total);
        }

        return total;
    }

    // Prim
    static int prim(boolean showEdges) {
        boolean[] visited = new boolean[vertexCount];
        visited[0] = true;
        int visitedCount = 1;
        int total = 0;

        while (visitedCount < vertexCount) {
            int bestWeight = Integer.MAX_VALUE;
            int bestStart = -1;
            int bestEnd = -1;

            // Search for the cheapest edge going from visited to unvisited
            for (int a = 0; a < vertexCount; a++) {
                if (visited[a]) {
                    for (int b = 0; b < vertexCount; b++) {
                        if (!visited[b] && graph[a][b] > 0 && graph[a][b] < bestWeight) {
                            bestWeight = graph[a][b];
                            bestStart = a;
                            bestEnd = b;
                        }
                    }
                }
            }
            if (bestEnd == -1) {
                if (showEdges) System.out.println("Graph is disconnected");
                return -1;
            }
            visited[bestEnd] = true;
            visitedCount++;
            total += bestWeight;
            if (showEdges) printEdge(bestStart, bestEnd, bestWeight);
        }
        if (showEdges) System.out.println("Total weight: " + total);
        return total;
    }

    static void printEdge(int a, int b, int weight) {
        System.out.println(a + " - " + b + " (weight " + weight + ")");
    }

    static void compare() {
    	if (graph == null) {
            System.out.println("Please load a graph first.");
            return;
        }

        System.out.println("\nKRUSKAL:");

        long start = System.nanoTime();
        kruskal(true);
        long kruskalTime = System.nanoTime() - start;

        System.out.println("\nPRIM:");

        start = System.nanoTime();
        prim(true);
        long primTime = System.nanoTime() - start;

        System.out.printf("\nKruskal time: %.6f ms%n", kruskalTime / 1000000.0);
        System.out.printf("Prim time:    %.6f ms%n", primTime / 1000000.0);
    }

    // Generate a connected graph for tests
    static void makeRandomGraph(int size, Random random) {
        vertexCount = size;
        graph = new int[size][size];
        edges = new Edge[size * 3];
        edgeCount = 0;
        for (int i = 1; i < size; i++) {
            addEdge(i - 1, i, random.nextInt(100) + 1);
        }
        int target = Math.min(size * 3, size * (size - 1) / 2);
        while (edgeCount < target) {
            int a = random.nextInt(size);
            int b = random.nextInt(size);
            if (a != b && graph[a][b] == 0) {
                addEdge(a, b, random.nextInt(100) + 1);
            }
        }
    }

    static void addEdge(int a, int b, int weight) {
        graph[a][b] = weight;
        graph[b][a] = weight;
        edges[edgeCount] = new Edge(a, b, weight);
        edgeCount++;
    }

    // Print average running times
    static void benchmark() throws FileNotFoundException {
        int[] sizes = {10, 30, 60, 100, 200};
        Random random = new Random();
        System.out.println("Vertices  Edges   Kruskal(ms)  Prim(ms)");
        for (int size : sizes) {
            makeRandomGraph(size, random);
            long timeK = 0;
            long timeP = 0;
            for (int repeat = 0; repeat < 5; repeat++) {
                long start = System.nanoTime();
                int k = kruskal(false);
                timeK += System.nanoTime() - start;
                start = System.nanoTime();
                int p = prim(false);
                timeP += System.nanoTime() - start;
                if (k != p) {
                	System.out.println("MST weights do not match.");
                    graph = null;
                    return;
                }
            }
            double kMs = timeK / 5.0 / 1000000.0;
            double pMs = timeP / 5.0 / 1000000.0;
            System.out.printf("%-9d %-7d %-12.6f %.6f%n", size, edgeCount, kMs, pMs);
        }
        graph = null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n1. Load graph from file");
            System.out.println("2. Run Kruskal");
            System.out.println("3. Run Prim");
            System.out.println("4. Compare both");
            System.out.println("5. Benchmark different graph sizes");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            try {
                choice = Integer.parseInt(input.nextLine().trim());
                if (choice == 1) {
                    System.out.print("Filename (ex: input/file_name.txt): ");
                    loadGraph(input.nextLine());
                } else if (choice == 2 || choice == 3) {
                    if (graph == null) System.out.println("Load a graph first");
                    else if (choice == 2) kruskal(true);
                    else prim(true);
                } else if (choice == 4) compare();
                else if (choice == 5) benchmark();
                else if (choice != 0) System.out.println("Invalid option");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        input.close();
    }
}
