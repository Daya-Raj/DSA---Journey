import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        int[][] moves = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        List<int[]> groups = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    land[r][c] = 0;
                    Queue<int[]> q = new ArrayDeque<>();
                    q.offer(new int[]{r, c});

                    int maxR = r;
                    int maxC = c;

                    while (!q.isEmpty()) {
                        int[] curr = q.poll();
                        int row = curr[0];
                        int col = curr[1];

                        maxR = Math.max(maxR, row);
                        maxC = Math.max(maxC, col);

                        for (int[] move : moves) {
                            int dr = row + move[0];
                            int dc = col + move[1];

                            if (dr >= 0 && dr < m && dc >= 0 && dc < n && land[dr][dc] == 1) {
                                land[dr][dc] = 0;
                                q.offer(new int[]{dr, dc});
                            }
                        }
                    }

                    groups.add(new int[]{r, c, maxR, maxC});
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}