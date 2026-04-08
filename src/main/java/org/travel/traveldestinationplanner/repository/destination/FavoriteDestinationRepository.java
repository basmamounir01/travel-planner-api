package org.travel.traveldestinationplanner.repository.destination;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.travel.traveldestinationplanner.model.entity.destination.FavoriteDestination;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;

@Repository
public interface FavoriteDestinationRepository extends JpaRepository<FavoriteDestination, Long> {
    boolean existsByUserAccountAndDestination(UserAccount userAccount, Destination destination);
    void deleteByUserAccountAndDestination(UserAccount user, Destination destination);
}
