package org.travel.traveldestinationplanner.model.entity.destination;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteDestination {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @JoinColumn(nullable = false,name = "user_id")
    @ManyToOne
    private UserAccount userAccount;

    @JoinColumn(nullable = false,name = "destination_id")
    @ManyToOne
    private Destination destination;

    private LocalDateTime addedAt = LocalDateTime.now();
}
