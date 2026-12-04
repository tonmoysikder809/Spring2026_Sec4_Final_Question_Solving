package csc213.finalexam_3_2311978;

import java.io.Serializable;

public class TollPlazaVehicleTag implements Serializable {
    //tagId, balance, vehicleRegNo, vehicleType, tagMaintenanceFee, isUtilityVehicle, isGovtVehicle.
    final int tagId, vehicleRegNo;
    private float balance, tagMaintanceFee;
    private String vehicleType;
    private boolean isUtilityVehicle, isGovtVehicle;

    public TollPlazaVehicleTag(int tagId, int vehicleRegNo, float balance, float tagMaintanceFee, String vehicleType, boolean isUtilityVehicle, boolean isGovtVehicle) {
        this.tagId = tagId;
        this.vehicleRegNo = vehicleRegNo;
        this.balance = balance;
        this.vehicleType = vehicleType;
        this.isUtilityVehicle = isUtilityVehicle;
        this.isGovtVehicle = isGovtVehicle;
        this.tagMaintanceFee = getTagMaintanceFee();
    }

    public int getTagId() {
        return tagId;
    }

    public int getVehicleRegNo() {
        return vehicleRegNo;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void setTagMaintanceFee(float tagMaintanceFee) {
        this.tagMaintanceFee = tagMaintanceFee;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public boolean getUtilityVehicle() {
        return isUtilityVehicle;
    }

    public void setUtilityVehicle(boolean utilityVehicle) {
        isUtilityVehicle = utilityVehicle;
    }

    public boolean getGovtVehicle() {
        return isGovtVehicle;
    }

    public void setGovtVehicle(boolean govtVehicle) {
        isGovtVehicle = govtVehicle;
    }

    @Override
    public String toString() {
        return "TollPlazaVehicleTag{" +
                "tagId=" + tagId +
                ", vehicleRegNo=" + vehicleRegNo +
                ", balance=" + balance +
                ", tagMaintanceFee=" + tagMaintanceFee +
                ", vehicleType='" + vehicleType + '\'' +
                ", isUtilityVehicle=" + isUtilityVehicle +
                ", isGovtVehicle=" + isGovtVehicle +
                '}';
    }

    public float getTagMaintanceFee() {
        if (this.isUtilityVehicle) {
            this.tagMaintanceFee = 0;
            return this.tagMaintanceFee;
        }

        float fee = 0;
        if (this.vehicleType != null) {
            if (this.vehicleType.equals("Car")) {
                fee += 200;
            } else if (this.vehicleType.equals("SUV") || this.vehicleType.equals("MPV")) {
                fee += 300;
            } else if (this.vehicleType.equals("Bus") || this.vehicleType.equals("Truck")) {
                fee += 500;
            }
        }

        if (this.isGovtVehicle) {
            fee *= 0.5f;
        }

        this.tagMaintanceFee = fee;
        return this.tagMaintanceFee;
    }
}
