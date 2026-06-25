import module1.AssetManager;

import module2.TrafficManager;

import module3.Graph;
import module3.BFS;
import module3.DFS;

import module4.Dijkstra;
import module4.FloydWarshall;

import module6.ActivitySelection;
import module6.FractionalKnapsack;
import module6.Knapsack01;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            AssetManager assetManager = new AssetManager();
            TrafficManager trafficManager = new TrafficManager();

            while(true) {

                System.out.println("\n=================================================");
                System.out.println("      URBANAI SMART CITY OPTIMIZATION PLATFORM");
                System.out.println("=================================================");

                System.out.println("\n  Trees & Asset Management");
                System.out.println("1. Add Asset");
                System.out.println("2. Search Asset");
                System.out.println("3. Display Assets");

                System.out.println("\n  Road Network Management");
                System.out.println("4. Add Road (Insert into Graph)");
                System.out.println("5. Check Traffic Density");
                System.out.println("6. Cumulative Traffic Statistics");
                System.out.println("7. Display Road Network");

                System.out.println("\n  Graph Algorithms");
                System.out.println("8. BFS — Shortest Path (Fewest Roads)");
                System.out.println("9. DFS — Connectivity Check");

                System.out.println("\n  Shortest Path Optimization");
                System.out.println("10. Dijkstra — Traffic-Aware Shortest Path");
                System.out.println("11. Floyd-Warshall — All-Pairs Distance Matrix");

                System.out.println("\n  Greedy & Dynamic Programming");
                System.out.println("12. Schedule Maintenance Tasks (Activity Selection)");
                System.out.println("13. Allocate City Resources (Fractional Knapsack)");
                System.out.println("14. Select Projects Within Budget (0/1 Knapsack)");

                System.out.println("\n0. Exit");

                System.out.print("\nEnter Choice : ");

                int choice;
                try {
                    choice = sc.nextInt();
                } catch (java.util.InputMismatchException e) {
                    System.out.println("\nInvalid input — please enter a number.");
                    sc.nextLine(); // consume bad input
                    continue;
                }

                switch(choice) {

                    // ========== MODULE 1: ASSET MANAGEMENT ==========
                    case 1:

                        System.out.print("Enter Asset ID : ");
                        int assetId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Asset Name : ");
                        String assetName = sc.nextLine();

                        System.out.print("Enter Location : ");
                        String location = sc.nextLine();

                        System.out.print("Enter Asset Type : ");
                        String type = sc.nextLine();

                        assetManager.addAsset(
                                assetId,
                                assetName,
                                location,
                                type);
                        break;

                    case 2:

                        System.out.print("Enter Asset ID : ");
                        int searchId = sc.nextInt();

                        assetManager.searchAsset(searchId);
                        break;

                    case 3:

                        assetManager.displayAssets();
                        break;

                    // ========== MODULE 2: ROAD NETWORK ==========
                    case 4:

                        System.out.print("Enter Road ID : ");
                        int roadId = sc.nextInt();

                        System.out.print("Enter Source Node : ");
                        int sourceNode = sc.nextInt();

                        System.out.print("Enter Destination Node : ");
                        int destNode = sc.nextInt();

                        System.out.print("Enter Distance (km) : ");
                        double distanceKm = sc.nextDouble();

                        System.out.print("Enter Vehicle Count : ");
                        int vehicleCount = sc.nextInt();

                        trafficManager.insertTrafficRecord(
                                roadId,
                                sourceNode,
                                destNode,
                                distanceKm,
                                vehicleCount);
                        break;

                    case 5:

                        System.out.print("Enter Road ID : ");
                        int densityRoad = sc.nextInt();

                        trafficManager.calculateTrafficDensity(
                                densityRoad);
                        break;

                    case 6:

                        System.out.print("Enter Start Road ID : ");
                        int startRoad = sc.nextInt();

                        System.out.print("Enter End Road ID : ");
                        int endRoad = sc.nextInt();

                        trafficManager.getCumulativeTrafficStatistics(
                                startRoad,
                                endRoad);
                        break;

                    case 7:

                        trafficManager.displayRecords();
                        break;

                    // ========== MODULE 3: GRAPH ALGORITHMS ==========
                    case 8:

                        Graph graph = Graph.buildFromDatabase();

                        System.out.print("Enter Start Node : ");
                        int bfsStart = sc.nextInt();

                        System.out.print("Enter Destination Node : ");
                        int bfsEnd = sc.nextInt();

                        BFS bfs = new BFS();
                        bfs.findShortestPath(graph, bfsStart, bfsEnd);
                        break;

                    case 9:

                        Graph dfsGraph = Graph.buildFromDatabase();

                        System.out.print("Enter Start Node : ");
                        int dfsStart = sc.nextInt();

                        DFS dfs = new DFS();
                        dfs.traverse(dfsGraph, dfsStart);
                        break;

                    // ========== MODULE 4: SHORTEST PATH ==========
                    case 10:

                        System.out.print("Enter Start Node : ");
                        int dijStart = sc.nextInt();

                        System.out.print("Enter Destination Node : ");
                        int dijEnd = sc.nextInt();

                        Dijkstra dijkstra = new Dijkstra();
                        dijkstra.findEmergencyRoute(dijStart, dijEnd);
                        break;

                    case 11:

                        FloydWarshall floydWarshall = new FloydWarshall();
                        floydWarshall.generateCityDistanceMatrix();
                        break;

                    // ========== MODULE 6: GREEDY & DP ==========
                    case 12:

                        ActivitySelection activitySelection = new ActivitySelection();
                        activitySelection.scheduleMaintenanceTasks();
                        break;

                    case 13:

                        FractionalKnapsack fractionalKnapsack = new FractionalKnapsack();
                        fractionalKnapsack.allocateResources();
                        break;

                    case 14:

                        Knapsack01 knapsack01 = new Knapsack01();
                        knapsack01.selectProjects();
                        break;

                    case 0:

                        System.out.println(
                                "\nThank You For Using UrbanAI");
                        System.exit(0);
                        break;

                    default:

                        System.out.println(
                                "\nInvalid Choice");
                }
            }
        }
    }
}
