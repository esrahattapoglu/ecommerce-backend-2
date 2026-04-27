package com.workintech.ecommercebackend2.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Table(name = "orders")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    private double price;

    @Column(name = "card_no")
    private long cardNo;

    @Column(name = "card_name")
    private String cardName;

    @Column(name = "card_expire_month")
    private int cardExpireMonth;

    @Column(name = "card_expire_year")
    private int cardExpireYear;

    @Column(name = "card_ccv")
    private int cardCcv;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;
}
