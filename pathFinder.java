import java.util.*;

public class pathFinder {
    static class Node implements Comparable<Node> {
        int x, y, cost;
        Node(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
        public int compareTo(Node o) {
            return Integer.compare(this.cost, o.cost);
        }
    }

    static int pathFinder(int n, int m, int[][] grid, int[] start, int[] end, Set<String> blocked) {
        int[][] moves = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };
        int[][] dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        int sx = start[0], sy = start[1];
        int ex = end[0], ey = end[1];
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(sx, sy, 0));
        dist[sx][sy] = 0;

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            int x = cur.x, y = cur.y, cost = cur.cost;

            if (x == ex && y == ey) return cost;
            if (dist[x][y] < cost) continue;

            List<int[]> neighbours = new ArrayList<>();
            for (int[] d : moves) {
                int nx = x + d[0], ny = y + d[1];
                if (nx >= 0 && ny >= 0 && nx < n && ny < m && 
                    !blocked.contains((nx + 1) + "," + (ny + 1))) {
                    neighbours.add(new int[]{nx, ny, grid[nx][ny]});
                }
            }

            if (neighbours.isEmpty()) continue;

            int current = grid[x][y];
            int maxVal = Integer.MIN_VALUE;
            for (int[] nb : neighbours) maxVal = Math.max(maxVal, nb[2]);

            int countMax = 0;
            for (int[] nb : neighbours) if (nb[2] == maxVal) countMax++;

            
            for (int[] nb : neighbours) {
                int nx = nb[0], ny = nb[1], val = nb[2];
                if (val == maxVal && maxVal > current && countMax == 1) {
                    if (dist[nx][ny] > cost) {
                        dist[nx][ny] = cost;
                        pq.add(new Node(nx, ny, cost));
                    }
                }
            }

         
            for (int[] nb : neighbours) {
                int nx = nb[0], ny = nb[1], val = nb[2];
                List<Integer> others = new ArrayList<>();
                others.add(current);
                for (int[] o : neighbours) {
                    if (!(o[0] == nx && o[1] == ny)) others.add(o[2]);
                }

                if (others.isEmpty()) continue;

                int maxOther = Collections.max(others);
                int need = Math.max(0, maxOther - val + 1);
                int newCost = cost + need;

                if (newCost < dist[nx][ny]) {
                    dist[nx][ny] = newCost;
                    pq.add(new Node(nx, ny, newCost));
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        int sx = sc.nextInt(), sy = sc.nextInt();
        int ex = sc.nextInt(), ey = sc.nextInt();

        int k = sc.nextInt();
        Set<String> blocked = new HashSet<>();
        for (int i = 0; i < k; i++) {
            int bx = sc.nextInt(), by = sc.nextInt();
            blocked.add(bx + "," + by);
        }

        int result = pathFinder(n, m, grid, new int[]{sx - 1, sy - 1}, new int[]{ex - 1, ey - 1}, blocked);
        System.out.print(result == -1 ? "Impossible" : result);
    }
}
