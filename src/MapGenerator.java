import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class MapGenerator {
    // Reset to requested 100x40 dimensions
    public static int width = 100;
    public static int height = 40;

    public static void main(String[] args) {
        char[][] map = new char[height][width];

        // 1. Initialize with empty spaces for clean analysis
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                map[i][j] = ' ';
            }
        }

        // 2. Draw only the Outer Border Walls (#)
        for (int i = 0; i < width; i++) {
            map[0][i] = '#';
            map[height - 1][i] = '#';
        }
        for (int i = 0; i < height; i++) {
            map[i][0] = '#';
            map[i][width - 1] = '#';
        }

        // 3. Generate Horizontal Main Cables (L)
        // Spaced every 6 rows
        for (int row = 6; row < height; row += 6) {
            for (int col = 1; col < width - 1; col++) {
                map[row][col] = 'L';
            }
        }

        // 4. Generate Vertical Main Cables (L)
        // Spaced every 15 columns
        for (int col = 15; col < width; col += 15) {
            for (int row = 1; row < height - 1; row++) {
                map[row][col] = 'L';
            }
        }

        // 5. Place 15 Devices (W, S, G, F)
        // Coordinated for the 100x40 grid
        int[][] deviceCoords = {
                { 3, 15, 'W' }, { 3, 45, 'S' }, { 3, 75, 'S' }, { 3, 30, 'G' }, { 3, 60, 'W' },
                { 15, 15, 'S' }, { 15, 45, 'F' }, { 15, 75, 'S' }, { 15, 90, 'G' }, { 15, 30, 'W' },
                { 27, 15, 'F' }, { 27, 45, 'S' }, { 27, 75, 'W' }, { 33, 15, 'G' }, { 33, 60, 'S' }
        };

        for (int[] dev : deviceCoords) {
            int r = dev[0];
            int c = dev[1];
            map[r][c] = (char) dev[2];

            // Wiring: Connect the device vertically to the nearest horizontal cable (L)
            int targetRow = (r < 6) ? 6 : (r / 6) * 6;
            // Bound check for the 40-height grid
            if (targetRow >= height - 1) targetRow = 30; 

            int start = Math.min(r, targetRow);
            int end = Math.max(r, targetRow);
            for (int i = start; i <= end; i++) {
                if (map[i][c] == ' ') {
                    map[i][c] = 'L';
                }
            }
        }

        // 6. Write to File
        try {
            File file = new File("src/map.txt");
            if (file.getParentFile() != null)
                file.getParentFile().mkdirs();
            
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            for (int i = 0; i < height; i++) {
                writer.write(new String(map[i]));
                writer.newLine();
            }
            writer.close();
            System.out.println("100x40 Clean map generated in src/map.txt");
        } catch (IOException e) {
            System.err.println("Error writing map file: " + e.getMessage());
        }
    }
}