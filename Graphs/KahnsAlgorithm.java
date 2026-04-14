// package Graphs;

// import java.util.ArrayList;
// import java.util.LinkedList;
// import java.util.Queue;

// public class khansalgortihm {
//     static class Edge{
//         int src, dest;

//         public Edge(int s, int d){
//             this.src = s;
//             this.dest = d;
//         }
//     }

//     public static void createGraph(ArrayList<Edge>[] graph){
        
//         for(int i=0; i<graph.length; i++){
//             graph[i] = new ArrayList<>();
//         }

//         graph[5].add(new Edge(5,2));
//         graph[5].add(new Edge(5,0));

//         graph[4].add(new Edge(4,0));
//         graph[4].add(new Edge(4,1));

//         graph[2].add(new Edge(2,3));

//         graph[3].add(new Edge(3,1));

//     }

//     public static void toposort(ArrayList<Edge>[] graph){
//         int indegree[] = new int[graph.length];

//         for(int i=0; i<graph.length; i++){
//             for(Edge e : graph[i]){
//                 indegree[e.dest]++;
//             }
//         }

//        Queue<Integer> q = new LinkedList<>();

//        for(int i=0; i<indegree.length; i++){
//         if(indegree[i] == 0){
//             q.add(i);
//         }
//        }

//        while(!q.isEmpty()){
//         int curr = q.poll();
//         System.out.print(curr + "");
//         for(Edge e: graph[curr]){
//             indegree[e.dest]--;
//             if(indegree[e.dest] == 0){
//                 q.add(e.dest);
//             }
//         }
//        }
//     }
//     public static void main(String[] args) {
//         int V = 6;
//          ArrayList<Edge>[] graph = new ArrayList[V];
//         createGraph(graph);
//         toposort(graph);
//     }
// }


import java.util.*;

public class KahnsAlgorithm {

    static class Edge {

        int src;
        int dest;

        Edge(int s,int d) {
            src = s;
            dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {

        for(int i=0;i<graph.length;i++) {
            graph[i] = new ArrayList<>();
        }

        graph[5].add(new Edge(5,2));
        graph[5].add(new Edge(5,0));

        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));

        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));
    }

    public static void topoSort(ArrayList<Edge>[] graph) {

        int indegree[] = new int[graph.length];

        // Calculate indegree
        for(int i=0;i<graph.length;i++) {

            for(Edge e : graph[i]) {

                indegree[e.dest]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        // Add indegree 0 nodes
        for(int i=0;i<indegree.length;i++) {

            if(indegree[i]==0) {

                q.add(i);
            }
        }

        System.out.println("Topological Order:");

        while(!q.isEmpty()) {

            int curr = q.poll();

            System.out.print(curr+" ");

            for(Edge e : graph[curr]) {

                indegree[e.dest]--;

                if(indegree[e.dest]==0) {

                    q.add(e.dest);
                }
            }
        }
    }

    public static void main(String args[]) {

        int V = 6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        topoSort(graph);
    }
}