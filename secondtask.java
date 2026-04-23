package org.example;

import java.util.*;
import java.io.*;

public class secondtask {

    static int pawnX, pawnY;
    static boolean[][] visited = new boolean[9][9];
    static List<int[]> path = new ArrayList<>();

    static int[] dx = {-1, 1, 2, 2, 1, -1, -2, -2};
    static int[] dy = {2, 2, 1, -1, -2, -2, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("in1.txt"));
        PrintWriter pw = new PrintWriter("out1.txt");

        String knightPos = br.readLine().trim();
        String pawnPos = br.readLine().trim();

        int knightX = knightPos.charAt(0) - 'a' + 1;
        int knightY = knightPos.charAt(1) - '0';
        pawnX = pawnPos.charAt(0) - 'a' + 1;
        pawnY = pawnPos.charAt(1) - '0';

        // увеличиваем максимальную глубину пока не найдём путь
        for (int maxDepth = 0; maxDepth <= 64; maxDepth++) {
            path.clear();
            for (boolean[] row : visited) Arrays.fill(row, false);

            path.add(new int[]{knightX, knightY});
            visited[knightX][knightY] = true;

            if (dfs(knightX, knightY, maxDepth)) break;
        }

        for (int[] pos : path) {
            pw.println((char)('a' + pos[0] - 1) + "" + pos[1]);
        }

        br.close();
        pw.close();
    }

    static boolean dfs(int x, int y, int depth) {
        if (x == pawnX && y == pawnY) return true;
        if (depth == 0) return false; // достигли лимита глубины

        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (!inBounds(nx, ny)) continue;
            if (visited[nx][ny]) continue;
            if (underAttack(nx, ny)) continue;

            visited[nx][ny] = true;
            path.add(new int[]{nx, ny});

            if (dfs(nx, ny, depth - 1)) return true;

            path.remove(path.size() - 1);
            visited[nx][ny] = false;
        }

        return false;
    }

    static boolean inBounds(int x, int y) {
        return x >= 1 && x <= 8 && y >= 1 && y <= 8;
    }

    static boolean underAttack(int x, int y) {
        if (x == pawnX && y == pawnY) return false;
        return (y == pawnY - 1 && (x == pawnX - 1 || x == pawnX + 1));
    }
}