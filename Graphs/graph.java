package Graphs;

import java.util.*;

public class graph {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void main(String[] args) {
        /* 
         Graph representation:
         0 --5-- 1
              / \ 
             2   3
          (1)|   |(3)
             4 --2-- 
         */

        int v = 5; // Number of vertices
        @SuppressWarnings("unchecked") // Suppress unchecked conversion warning
        ArrayList<Edge>[] graph = (ArrayList<Edge>[]) new ArrayList[v];

        // Initialize the adjacency list for each vertex
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add edges for vertex 0c
        graph[0].add(new Edge(0, 1, 5));

        // Add edges for vertex 1
        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));

        // Add edges for vertex 2
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 4));

        // Add edges for vertex 3
        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));

        // Add edges for vertex 4
        graph[4].add(new Edge(4, 2, 4));

        // Print neighbors of vertex 2
        System.out.println("Neighbors of vertex 2:");
        for (int i = 0; i < graph[2].size(); i++) {
            Edge e = graph[2].get(i);
            System.out.println("Destination: " + e.dest + ", Weight: " + e.wt);
        }
    }
}
