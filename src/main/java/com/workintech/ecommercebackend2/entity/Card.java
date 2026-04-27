package com.workintech.ecommercebackend2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Table(name = "cards")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_no")
    @JsonProperty("card_no")
    private String cardNo;

    @Column(name = "name_on_card")
    @JsonProperty("name_on_card")
    private String nameOnCard;

    @Column(name = "expire_month")
    @JsonProperty("expire_month")
    private int expireMonth;

    @Column(name = "expire_year")
    @JsonProperty("expire_year")
    private int expireYear;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;
}
