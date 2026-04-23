package org.example;

import java.util.*;
import java.io.*;

public class firsttask {
    static List<Integer>[] adj;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("in.txt"));
        PrintWriter pw = new PrintWriter("out.txt");

        int n = sc.nextInt();
        adj = new ArrayList[n + 1];
        visited = new boolean[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

        for (int v = 1; v <= n; v++) {
            int u;
            while ((u = sc.nextInt()) != 0)
                adj[v].add(u);
        }

        List<List<Integer>> components = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) components.add(bfs(i));
        }

        pw.println(components.size());
        for (List<Integer> comp : components)
            pw.println(comp.toString().replaceAll("[\\[\\],]", "").trim());

        pw.close();
    }

    static List<Integer> bfs(int start) {
        List<Integer> comp = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            comp.add(v);
            for (int u : adj[v])
                if (!visited[u]) { visited[u] = true; queue.add(u); }
        }
        Collections.sort(comp);
        return comp;
    }
}