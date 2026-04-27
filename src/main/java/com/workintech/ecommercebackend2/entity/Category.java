package com.workintech.ecommercebackend2.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "categories")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String img;
    private String gender;
    private double rating;
}