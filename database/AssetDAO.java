

import model.Asset;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssetDAO {

    public void insertAsset(Asset asset) {

        String sql =
            "INSERT INTO UrbanAI_Assets VALUES(?,?,?,?) " +
            "ON CONFLICT (asset_id) DO UPDATE SET " +
            "asset_name = EXCLUDED.asset_name, " +
            "location = EXCLUDED.location, " +
            "asset_type = EXCLUDED.asset_type";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(
                    1,
                    asset.getAssetId());

            ps.setString(
                    2,
                    asset.getAssetName());

            ps.setString(
                    3,
                    asset.getLocation());

            ps.setString(
                    4,
                    asset.getAssetType());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAsset Added Successfully\n");
            }

        } catch(Exception e) {

            System.err.println("Error inserting asset: " + e.getMessage());
        }
    }

    public Asset searchAsset(int id) {

        String sql =
                "SELECT * FROM UrbanAI_Assets WHERE asset_id=?";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(1,id);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                return new Asset(
                        rs.getInt("asset_id"),
                        rs.getString("asset_name"),
                        rs.getString("location"),
                        rs.getString("asset_type"));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<Asset> getAllAssets() {

        List<Asset> assets =
                new ArrayList<>();

        String sql =
                "SELECT * FROM UrbanAI_Assets";

        try(Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql)) {

            while(rs.next()) {

                assets.add(
                        new Asset(
                                rs.getInt("asset_id"),
                                rs.getString("asset_name"),
                                rs.getString("location"),
                                rs.getString("asset_type")));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return assets;
    }
}
