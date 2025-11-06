package com.fiap.marketplace.Cp6_Java.user.models;

import com.fiap.marketplace.Cp6_Java.catalog.models.Ad;
import com.fiap.marketplace.Cp6_Java.order.models.Order;
import com.fiap.marketplace.Cp6_Java.user.enums.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "users")
@Data // Magia do Lombok!
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;


    @OneToMany(
            mappedBy = "store",
            cascade = CascadeType.ALL, // Se apagar o usuário, apaga os anúncios dele
            orphanRemoval = true
    )
    private List<Ad> ads = new ArrayList<>();

    @OneToMany(
            mappedBy = "buyer",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Order> orders = new ArrayList<>();
}