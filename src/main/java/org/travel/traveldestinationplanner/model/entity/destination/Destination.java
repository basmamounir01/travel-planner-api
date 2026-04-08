package org.travel.traveldestinationplanner.model.entity.destination;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String country;

    private String capital;

    @Column(nullable = false)
    private String region;

    @Column(length = 2000)
    private String description;

    private String flag;

    @Column(nullable = false,length = 1000)
    private String image;

    private String currency;

    private Long population;

}
