import java.util.Scanner;

public class NetworkMenu {
    public static void showMenu() {
        Scanner sc = new Scanner(System.in);
        NetworkTopology.setupNetwork();

        while (true) {
            NetworkTopology.resetGrid(); // Ensure fresh map every loop
            
            System.out.println("\n--- Select 2 Devices to Start Search ---");
            for (int i = 0; i < NetworkTopology.foundDevices.size(); i++) {
                Node d = NetworkTopology.foundDevices.get(i);
                System.out.println((i + 1) + ". " + d.name + " (" + d.x + "," + d.y + ")");
            }
            System.out.println("0. Exit");

            System.out.print("Source Index: ");
            int sIdx = sc.nextInt() - 1;
            if (sIdx == -1) break;

            System.out.print("Destination Index: ");
            int dIdx = sc.nextInt() - 1;

            if (sIdx >= 0 && dIdx >= 0 && sIdx < NetworkTopology.foundDevices.size()) {
                Node start = NetworkTopology.foundDevices.get(sIdx);
                Node end = NetworkTopology.foundDevices.get(dIdx);
                start.cost = 0;
                
                Node[][] prev = new Node[NetworkTopology.height][NetworkTopology.width];
                NetworkPathFinder.dijkstrasPath(NetworkTopology.currentGrid, prev, start, end);
            }
        }
        sc.close();
    }
}