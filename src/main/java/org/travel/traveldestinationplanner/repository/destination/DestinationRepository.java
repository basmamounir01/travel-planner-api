package org.travel.traveldestinationplanner.repository.destination;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {

}
