public class Node implements Comparable<Node> {
    int x, y, cost;
    boolean isWall;
    boolean isVisited;   // For the exploration animation
    boolean isFinalPath; // For the final blue path
    String name, type , symbol;

    public Node(int x, int y, int cost, String name, String type) {
        this.x = x;
        this.y = y;
        this.cost = cost;
        this.isWall = false;
        this.isVisited = false;
        this.isFinalPath = false;
        this.name = name;
        this.type = type;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.cost, other.cost);
    }
}