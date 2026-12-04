package csc213.finalexam_3_2311978;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class DataCreationView2311978Controller
{
    @javafx.fxml.FXML
    private TextField vehicleRegNoTextField;
    @javafx.fxml.FXML
    private TextField tagIdTextField;
    @javafx.fxml.FXML
    private AnchorPane anchorPane;
    @javafx.fxml.FXML
    private TextField balanceTextField;
    @javafx.fxml.FXML
    private CheckBox isGovtVehicleCheckBox;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleTypeComboBox;
    @javafx.fxml.FXML
    private CheckBox isUtilityVehicleCheckBox;

    @javafx.fxml.FXML
    public void initialize() {

        vehicleTypeComboBox.getItems().addAll("Car", "SUV", "MPV","Bus", "Truck");
    }

    @javafx.fxml.FXML
    public void validateAndAddButtonOnAction(ActionEvent actionEvent) {

        int tagId = Integer.parseInt(tagIdTextField.getText());
        int vehicleRegNo = Integer.parseInt(vehicleRegNoTextField.getText());
        float balance = Float.parseFloat(balanceTextField.getText());
        String vehicleType = vehicleTypeComboBox.getValue();
        boolean isUtilityVehicle = isUtilityVehicleCheckBox.isSelected();
        boolean isGovtVehicle = isGovtVehicleCheckBox.isSelected();

        //int tagId, int vehicleRegNo, float balance, float tagMaintanceFee, String vehicleType, boolean isUtilityVehicle, boolean isGovtVehicle
        TollPlazaVehicleTag tag = new TollPlazaVehicleTag(tagId, vehicleRegNo, balance, 0.0f, vehicleType, isUtilityVehicle, isGovtVehicle);
        float tagMaintance = tag.getTagMaintanceFee();

        if (tag.getUtilityVehicle() && tag.getBalance() != 0) {
            showAlert("Balance must be 0 for utility vehicle (because no payment required).");
            return;
        }

        if (!tag.getUtilityVehicle() && tag.getBalance() < tagMaintance) {
            showAlert("Balance must be greater than or equal to tag maintenance for non-utility vehicle.");
            return;
        }

        File f = new File("TollPlazaVehicleTag.bin");
        try{
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(tag);
            oos.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void goToViewButtonOnAction(ActionEvent actionEvent) {

        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplication.class.getResource("DataProcessingView2311978.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage nextStage =  new Stage();
            nextStage.setTitle("Data Processing View");
            nextStage.setScene(nextScene);
            nextStage.show();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void showAlert(String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Validation Error");
        a.setContentText(message);
        a.showAndWait();
    }
}