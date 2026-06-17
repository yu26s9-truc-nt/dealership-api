package com.pluralsight.dealership_api.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Vehicle {
    public enum VehicleType {
        CAR, TRUCK, SUV, VAN;

        public static VehicleType fromString(String s) {
            return switch (s.trim().toUpperCase()) {
                case "CAR" -> CAR;
                case "TRUCK" -> TRUCK;
                case "SUV" -> SUV;
                case "VAN" -> VAN;
                default -> throw new IllegalStateException("Unexpected value: " + s.trim().toUpperCase());
            };
        }
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "dealership_id")
    private Dealership dealership;

    @Positive
    @NotNull
    private int vin;

    @Positive
    @NotNull
    private int year;

    @NotBlank
    @NotNull
    private String make;

    @NotBlank
    @NotNull
    private String model;

    @NotNull(message = "Vehicle type is required")
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    @NotBlank
    @NotNull
    private String color;

    @Positive
    @NotNull
    private int odometer;

    @Positive
    @NotNull
    private double price;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Dealership getDealership() {
        return dealership;
    }

    public void setDealership(Dealership dealership) {
        this.dealership = dealership;
    }

    public int getVin() {
        return vin;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
