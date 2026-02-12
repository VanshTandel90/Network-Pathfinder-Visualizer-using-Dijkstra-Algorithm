import java.util.*;

public class NetworkPathFinder {
    // High-Contrast Light Colors
    public static final String RESET = "\u001B[0m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_RED = "\u001B[91m";    // Selected
    public static final String BRIGHT_YELLOW = "\u001B[93m"; // Path
    public static final String DIM_GRAY = "\u001B[90m";      // Cables
    public static final String DIM_CYAN = "\u001B[36m";      // Explored

    public static void dijkstrasPath(Node[][] grid, Node[][] prev, Node start, Node end) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(start);
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (current == end) break;
            
            if (current != start) {
                current.isVisited = true; 
                visualize(grid, start, end, 30); // Visualize exploration (10ms delay)
            }

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if (nx >= 0 && nx < grid.length && ny >= 0 && ny < grid[0].length) {
                    Node neighbor = grid[nx][ny];
                    if (!neighbor.isWall && neighbor.cost > current.cost + 1) {
                        neighbor.cost = current.cost + 1;
                        prev[nx][ny] = current;
                        pq.add(neighbor);
                    }
                }
            }
        }
        markFinalPath(grid, prev, start, end);
    }

    private static void markFinalPath(Node[][] grid, Node[][] prev, Node start, Node end) {
        Node curr = (end.x < prev.length && end.y < prev[0].length) ? prev[end.x][end.y] : null;
        while (curr != null && curr != start) {
            curr.isFinalPath = true;
            visualize(grid, start, end, 50); // Visualize path tracing (50ms delay)
            curr = prev[curr.x][curr.y]; 
        }
        render(grid, start, end); // Final static render
    }

    // New helper method for real-time visualization
    private static void visualize(Node[][] grid, Node start, Node end, int delay) {
        render(grid, start, end);
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void render(Node[][] grid, Node start, Node end) {
        StringBuilder sb = new StringBuilder("\033[H\033[2J");
        
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                Node n = grid[i][j];

                if (n == start || n == end) {
                    sb.append(BRIGHT_RED).append("██").append(RESET); 
                } 
                else if ("Device".equals(n.type)) {
                    sb.append(BRIGHT_WHITE).append("██").append(RESET);
                }
                else if (n.isFinalPath) {
                    sb.append(BRIGHT_YELLOW).append("██").append(RESET);
                } else if (n.isVisited) {
                    sb.append(DIM_CYAN).append("██").append(RESET);
                } else if (!n.isWall) {
                    sb.append(DIM_GRAY).append("░░").append(RESET); 
                } else {
                    sb.append("  ");
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}