

import database.TrafficDAO;
import model.TrafficRecord;

import java.util.ArrayList;
import java.util.List;

public class TrafficManager {

    private ArrayList<TrafficRecord> records = new ArrayList<>();
    private FenwickTree fenwick = new FenwickTree(100);
    private TrafficDAO trafficDAO = new TrafficDAO();

    public TrafficManager() {
        loadTrafficRecordsFromDatabase();
    }

    private void loadTrafficRecordsFromDatabase() {

        try {
            List<TrafficRecord> dbRecords = trafficDAO.getAllRecords();

            if(dbRecords != null && !dbRecords.isEmpty()) {
                for (TrafficRecord record : dbRecords) {
                    records.add(record);
                    fenwick.update(record.getRoadId(), record.getVehicleCount());
                }
                System.out.println("Road Network Loaded From PostgreSQL");
            } else {
                System.out.println("No Roads Found In Database");
            }
        } catch(Exception e) {
            System.err.println("Error Loading Roads: " + e.getMessage());
        }
    }

    public void insertTrafficRecord(
            int roadId, int sourceNode, int destNode,
            double distanceKm, int vehicleCount) {

        TrafficRecord record = new TrafficRecord(
                roadId, sourceNode, destNode, distanceKm, vehicleCount);

        records.add(record);
        fenwick.update(roadId, vehicleCount);
        trafficDAO.insertRecord(record);

        System.out.println("\nRoad Added Successfully");
    }

    public void calculateTrafficDensity(int roadId) {

        for (TrafficRecord record : records) {

            if (record.getRoadId() == roadId) {

                int count = record.getVehicleCount();

                System.out.println("\nTraffic Density for Road " + roadId
                    + " (Node " + record.getSourceNode()
                    + " → Node " + record.getDestNode() + ")");

                if (count > 1000) {
                    System.out.println("HIGH (" + count + " vehicles)");
                } else if (count > 500) {
                    System.out.println("MEDIUM (" + count + " vehicles)");
                } else {
                    System.out.println("LOW (" + count + " vehicles)");
                }
                return;
            }
        }
        System.out.println("Road Not Found");
    }

    public void getCumulativeTrafficStatistics(int startRoad, int endRoad) {

        int totalTraffic = fenwick.rangeQuery(startRoad, endRoad);

        System.out.println("\nTotal Traffic (Roads " + startRoad + " to " + endRoad + ") = " + totalTraffic);
    }

    public void displayRecords() {

        List<TrafficRecord> dbRecords = trafficDAO.getAllRecords();

        System.out.println("\nUrbanAI Road Network\n");

        System.out.println("ID\tSource → Dest\tDistance\tVehicles\tDensity");
        System.out.println("--\t-------------\t--------\t--------\t-------");

        for (TrafficRecord record : dbRecords) {

            int count = record.getVehicleCount();
            String density;
            if (count > 1000) density = "HIGH";
            else if (count > 500) density = "MEDIUM";
            else density = "LOW";

            System.out.println(record.getRoadId()
                + "\t  " + record.getSourceNode() + "  →  " + record.getDestNode()
                + "\t  " + record.getDistanceKm() + " km"
                + "\t\t" + count
                + "\t\t" + density);
        }
    }
}
