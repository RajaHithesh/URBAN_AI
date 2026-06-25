

import database.DBConnection;
import java.sql.*;
import java.util.*;

public class Graph {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    @SuppressWarnings("unchecked")
    public Graph(int vertices) {

        this.vertices = vertices;
        adjList = (LinkedList<Integer>[]) new LinkedList<?>[vertices];

        for(int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int source, int destination) {
        adjList[source].add(destination);
        adjList[destination].add(source);
    }

    public LinkedList<Integer>[] getAdjList() { return adjList; }
    public int getVertices() { return vertices; }

    public static Graph buildFromDatabase() {

        System.out.println("\nBuilding road network from database...");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT GREATEST(MAX(source_node), MAX(dest_node)) AS max_node FROM UrbanAI_Roads"
            );
            int maxNode = 0;
            if (rs.next()) maxNode = rs.getInt("max_node");
            rs.close();

            Graph graph = new Graph(maxNode + 1);

            ResultSet rs2 = st.executeQuery("SELECT * FROM UrbanAI_Roads ORDER BY road_id");
            int edgeCount = 0;
            while (rs2.next()) {
                int src = rs2.getInt("source_node");
                int dest = rs2.getInt("dest_node");
                graph.addEdge(src, dest);
                edgeCount++;
            }

            rs2.close();
            st.close();
            con.close();

            System.out.println("Road network loaded: " + graph.getVertices()
                + " nodes, " + edgeCount + " roads.");
            return graph;

        } catch (Exception e) {
            System.out.println("Could not load road network: " + e.getMessage());
            return new Graph(6);
        }
    }
}
