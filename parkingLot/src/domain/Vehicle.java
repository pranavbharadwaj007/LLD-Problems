package domain;

import java.util.UUID;

public class Vehicle {
    private UUID id;
    private String numberPlate;
    private VehicleType vehicleType;

    public Vehicle(VehicleType vehicleType, String numberPlate) {
        this.vehicleType = vehicleType;
        this.numberPlate = numberPlate;
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", numberPlate='" + numberPlate + '\'' +
                ", vehicleType=" + vehicleType +
                '}';
    }

    public enum VehicleType{
        BIKE, CAR, JEEP, BUS
    }
    

}
