

import model.TrafficRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrafficDAO {

    public void insertRecord(TrafficRecord record) {

        String sql =
            "INSERT INTO UrbanAI_Roads VALUES(?,?,?,?,?) " +
            "ON CONFLICT (road_id) DO UPDATE SET " +
            "source_node = EXCLUDED.source_node, " +
            "dest_node = EXCLUDED.dest_node, " +
            "distance_km = EXCLUDED.distance_km, " +
            "vehicle_count = EXCLUDED.vehicle_count";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, record.getRoadId());
            ps.setInt(2, record.getSourceNode());
            ps.setInt(3, record.getDestNode());
            ps.setDouble(4, record.getDistanceKm());
            ps.setInt(5, record.getVehicleCount());
            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public List<TrafficRecord> getAllRecords() {

        List<TrafficRecord> list = new ArrayList<>();

        String sql = "SELECT * FROM UrbanAI_Roads ORDER BY road_id";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {
                list.add(new TrafficRecord(
                    rs.getInt("road_id"),
                    rs.getInt("source_node"),
                    rs.getInt("dest_node"),
                    rs.getDouble("distance_km"),
                    rs.getInt("vehicle_count")
                ));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
