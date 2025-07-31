package com.pragma.restaurant.infrastructure.out.jpa.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "restaurantes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RestaurantEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "idRestaurant", nullable = false)
    private Long idRestaurant;

    @Column(length = 100)
    private String name;
    private String nit;
    private String adress;
    private String phoneNumber;
    private String urlLogo;
    //@Column(name = "owner_id", nullable = false)
    private Long idOwner;

}
