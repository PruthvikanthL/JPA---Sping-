package com.products.management.entity;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import javax.persistence.*;
@Entity
@Getter
@Setter
@RequiredArgsConstructor
@ToString
@Table(name="laptop_details")

public class LaptopEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Lap_id")
    private int lapid;
    @Column(name = "Lap_Name")
    private String brand;
    @Column(name="Processor")
    private String processor;
    @Column(name="RAM")
    private int ram;
    @Column(name="Price")
    private double price;
    @Column(name = "Weight")
    private int weight;
}
