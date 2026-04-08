package org.travel.traveldestinationplanner.service.destination;

import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;

import java.util.List;

public interface DestinationService {
    void createDestination(DestinationDTO destinationDTO);
    void updateDestination(Long id,DestinationDTO destinationDTO);
    void deleteDestination(Long id);
    Destination getDestinationById(Long id);
    List<Destination> getAllDestinations();
}

