package csc213.finalexam_3_2311978;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DataProcessingView2311978Controller
{
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Float> tagMaintenanceTableCol;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Boolean> isGovtVehicleTableCol;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Boolean> isUtilityVehicleTableCol;
    @javafx.fxml.FXML
    private TableView<TollPlazaVehicleTag> tollPlazaVehicleTagTableView;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Float> balanceTableCol;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Integer> tagIdTableCol;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, Integer> vehicleRegNoTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> filteredVehicleTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<TollPlazaVehicleTag, String> vehicleTypeTableCol;

    @javafx.fxml.FXML
    public void initialize() {

        filteredVehicleTypeComboBox.getItems().addAll("Car", "SUV", "MPV", "Bus", "Truck");

        tagMaintenanceTableCol.setCellValueFactory(new PropertyValueFactory<>("tagMaintanceFee"));
        isGovtVehicleTableCol.setCellValueFactory(new PropertyValueFactory<>("govtVehicle"));
        isUtilityVehicleTableCol.setCellValueFactory(new PropertyValueFactory<>("utilityVehicle"));
        balanceTableCol.setCellValueFactory(new PropertyValueFactory<>("balance"));
        tagIdTableCol.setCellValueFactory(new PropertyValueFactory<>("tagId"));
        vehicleRegNoTableCol.setCellValueFactory(new PropertyValueFactory<>("vehicleRegNo"));
        vehicleTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("vehicleType"));
    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        tollPlazaVehicleTagTableView.getItems().clear();

        File f = new File("TollPlazaVehicleTag.bin");

        try{
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    TollPlazaVehicleTag tag = (TollPlazaVehicleTag) ois.readObject();
                    if (tag.getVehicleType().equals(filteredVehicleTypeComboBox.getValue()) && (tag.getGovtVehicle() || tag.getUtilityVehicle())) {
                        tollPlazaVehicleTagTableView.getItems().add(tag);
                    }
                } catch (EOFException e) {
                    break;
                }
            }
            ois.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}