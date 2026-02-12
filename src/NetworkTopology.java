import java.io.*;
import java.util.*;

public class NetworkTopology {
    public static final int width = MapGenerator.width;
    public static final int height = MapGenerator.height;
    public static Node[][] currentGrid;
    public static List<Node> foundDevices = new ArrayList<>();

    public static void setupNetwork() {
        currentGrid = new Node[height][width];
        foundDevices.clear();
        loadFromTextFile("src/map.txt");
    }

    public static void resetGrid() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Node n = currentGrid[i][j];
                n.isVisited = false;
                n.isFinalPath = false;
                n.cost = Integer.MAX_VALUE;
            }
        }
    }

    private static void loadFromTextFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            for (int i = 0; i < height; i++) {
                String line = br.readLine();
                for (int j = 0; j < width; j++) {
                    // Use a space as a default character if the line is shorter than the expected
                    // width
                    char c = (line != null && j < line.length()) ? line.charAt(j) : ' ';

                    // Initialize default properties for a "Wall" (unpassable)
                    String type = "Wall";
                    String name = "Blocked";
                    boolean isWall = true;

                    // Determine node properties based on the character in map.txt
                    // Inside NetworkTopology.java -> loadFromTextFile
                    switch (c) {
                        case 'W':
                            type = "Device";
                            name = "Workstation";
                            isWall = false;
                            break;
                        case 'S':
                            type = "Device";
                            name = "Server";
                            isWall = false;
                            break;
                        case 'F':
                            type = "Device";
                            name = "Firewall";
                            isWall = false;
                            break;
                        case 'G':
                            type = "Device";
                            name = "Gateway";
                            isWall = false;
                            break;
                        case 'L':
                        case '-':
                            type = "Cable"; // Strictly pathable
                            name = "Link";
                            isWall = false;
                            break;
                        default:
                            type = "Wall"; // Everything else is unpassable
                            isWall = true;
                            break;
                    }

                    // Create the Node with a default high cost for Dijkstra's
                    Node n = new Node(i, j, Integer.MAX_VALUE, name, type);
                    n.isWall = isWall;
                    n.symbol = String.valueOf(c);
                    currentGrid[i][j] = n;

                    // Automatically track found devices for the selection menu
                    if (type.equals("Device")) {
                        foundDevices.add(n);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Critical Error: Map file could not be read at " + path);
            e.printStackTrace();
        }
    }
}