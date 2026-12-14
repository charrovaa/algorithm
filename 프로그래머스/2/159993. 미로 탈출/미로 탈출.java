import java.util.*;

class Solution {
    public int solution(String[] maps) {
        char[][] map1 = new char[maps.length][maps[0].length()];
        char[][] map2 = new char[maps.length][maps[0].length()];
        int[] start = null;
        int ans = 0;
        for (int row = 0; row < maps.length; row++) {
            for (int col = 0; col < maps[0].length(); col++) {
                map1[row][col] = maps[row].charAt(col);
                map2[row][col] = maps[row].charAt(col);
                if (map1[row][col] == 'S') start = new int[]{row, col, 0};
            }
        }
        int[] lever = bfs(map1, start, 'L');
        if (lever != null) ans += lever[2];
        else return -1;

        int[] end = bfs(map2, new int[]{lever[0], lever[1], 0}, 'E');
        if (end != null) return ans + end[2];
        else return -1;
    }

    private int[] bfs(char[][] map, int[] start, char target) { // return {row, col, cnt}
        Queue<int[]> queue = new LinkedList<>();
        int[] dy = new int[]{-1, 1, 0, 0};
        int[] dx = new int[]{0, 0, -1, 1};
        queue.offer(start);
        map[start[0]][start[1]] = 'X';
        while (!queue.isEmpty()) {
            int[] cur = queue.poll(); // {y, x}
            for (int i = 0; i < 4; i++) {
                if (cur[0] + dy[i] >= 0 && cur[0] + dy[i] < map.length &&
                    cur[1] + dx[i] >= 0 && cur[1] + dx[i] < map[0].length) {
                        int[] next = new int[]{cur[0] + dy[i], cur[1] + dx[i], cur[2] + 1};
                        if (map[next[0]][next[1]] == target) return next;
                        if (map[next[0]][next[1]] != 'X') {
                            queue.offer(next);
                            map[next[0]][next[1]] = 'X';
                        }
                    }
            }
        }
        return null;
    }
}