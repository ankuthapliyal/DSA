
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.stream.Stream;
import javax.swing.text.View;

public class GraphTreversal {

    static class Edge {

        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }

    }

    static void creatgeaph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) { // empty arraylist
            graph[i] = new ArrayList<Edge>();
        }

        /* BFS */
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));

        graph[5].add(new Edge(6, 5));
    }

    static void bfs(ArrayList<Edge> graph[], int V, boolean vis[], int start) {
        Queue<Integer> q = new LinkedList<>();
        // boolean vis[] = new boolean[V];
        //q.add(0);
        q.add(start);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (vis[curr] == false) {
                System.out.print(curr + " ");
                vis[curr] = true;

                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    static void dfs(ArrayList<Edge> graph[], boolean vis[], int curr){
       System.out.print(curr+" ");
       vis[curr] = true;
       for(int i=0; i<graph[curr].size(); i++){
        Edge e = graph[curr].get(i);
        if(vis[e.dest] == false)
          dfs(graph, vis, e.dest);
       }
    }
     
    /* Print all path sours to destination */
    static void allpathsd(ArrayList<Edge> graph[], boolean vis[], int curr, String path, int target){//O(v^v)
        if(curr == target){
            System.out.println(path+" ");
            return;
        }
        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                vis[curr] = true;
                allpathsd(graph, vis, e.dest, path+e.dest, target);
                vis[curr] = false;
            }
        }
    }

    public static void main(String[] args) { //O(V+E)
        int V = 7;
        ArrayList<Edge> graph[] = new ArrayList[V];
        creatgeaph(graph);

          boolean vis[] = new boolean[V];
        // for(int i=0; i<V; i++){
        //     if(vis[i] == false){
        //        bfs(graph, V, vis, i); 
        //     }
        // }
        //  for(int i=0; i<V; i++){
        //     if(vis[i] == false){
        //         dfs(graph, vis, i);
        //     }
        //  }
       // bfs(graph, V, vis, 0);
       // dfs(graph, vis, 0);
       int src = 0, target = 5;
       allpathsd(graph, vis, src, "0", target);
        System.out.println();
    }
}
