

import database.AssetDAO;
import model.Asset;

import java.util.List;

public class AssetManager {

    private AVLTree avlTree;
    private AssetDAO assetDAO;

    public AssetManager() {

        avlTree = new AVLTree();
        assetDAO = new AssetDAO();

        loadAssetsFromDatabase();
    }

    private void loadAssetsFromDatabase() {

        try {
            List<Asset> assets =
                    assetDAO.getAllAssets();

            if(assets != null && !assets.isEmpty()) {
                for (Asset asset : assets) {

                    avlTree.insert(asset);
                }

                System.out.println(
                        "Assets Loaded From PostgreSQL");
            } else {
                System.out.println("No Assets Found In Database");
            }
        } catch(Exception e) {
            System.err.println("Error Loading Assets: " + e.getMessage());
        }
    }

    public void addAsset(
            int assetId,
            String assetName,
            String location,
            String assetType) {

        Asset asset =
                new Asset(
                        assetId,
                        assetName,
                        location,
                        assetType);

        // Insert into AVL Tree
        avlTree.insert(asset);

        // Insert into PostgreSQL
        assetDAO.insertAsset(asset);
    }

    public void searchAsset(int assetId) {

        Asset asset =
                avlTree.search(assetId);

        // If not found in AVL Tree,
        // search PostgreSQL
        if (asset == null) {

            asset =
                    assetDAO.searchAsset(assetId);
        }

        if (asset != null) {

            System.out.println(
                    "\nAsset Found\n");

            System.out.println(asset);

        } else {

            System.out.println(
                    "\nAsset Not Found");
        }
    }

    public void displayAssets() {

        System.out.println(
                "\nInfrastructure Assets\n");

        List<Asset> assets =
                assetDAO.getAllAssets();

        if (assets.isEmpty()) {

            System.out.println(
                    "No Assets Found");

            return;
        }

        for (Asset asset : assets) {

            System.out.println(asset);

            System.out.println(
                    "-------------");
        }
    }
}
