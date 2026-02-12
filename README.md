Network Pathfinder Visualizer 🌐
A Java-based simulation tool that visualizes shortest-path routing algorithms within a complex network topology. This project demonstrates how data packets navigate through a grid of servers, workstations, and firewalls using Dijkstra's Algorithm.

It features a custom-built console engine that renders real-time animations of the exploration process using ANSI escape codes, allowing users to watch the algorithm "scan" the network before locking onto the optimal path.

🚀 Key Features

Real-Time Visualization: Watch the algorithm explore nodes and trace the final path in the terminal with color-coded animations.

Network Simulation: Models a grid environment with distinct components:


Devices: Workstations, Servers, Firewalls, Gateways (Start/End points).


Infrastructure: Cabling (traversable paths) and Walls (obstacles).
+1


Interactive Menu: Dynamically scans the topology to list available devices for user selection.


Custom Map Generation: Includes a generator utility to build complex 100x40 network grids with automatic wiring logic.

🛠️ Tech Stack
Language: Java (JDK 8+)


Algorithm: Dijkstra’s Shortest Path Algorithm 


Rendering: Custom ASCII/ANSI Console Engine 


Data Structures: Priority Queues, 2D Arrays, Custom Node Objects 
+1

📂 Project Structure

src/NetworkPathFinder.java: Core logic for Dijkstra's algorithm and the visualization engine.


src/NetworkTopology.java: Handles parsing the map file and identifying network devices.


src/MapGenerator.java: Utility to generate the 100x40 grid layout with walls and cables.


src/Node.java: Defines grid nodes, costs, and state flags (visited/wall/path).

📸 Usage
Run Main.java to start the application.

Select a Source Device and a Destination Device from the list.

The program will visualize the scanning process (Cyan) and highlight the shortest path (Yellow) once found.