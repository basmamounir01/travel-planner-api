package org.travel.traveldestinationplanner.service.externalDestination;

import org.travel.traveldestinationplanner.model.dto.ExternalDestinationDTO;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;

import java.util.List;

public interface ExternalDestinationService {
    void createDestinationByApi(DestinationDTO destinationDTO);
    List<ExternalDestinationDTO> getAllExternalDestinations();
    void addSelectedDestination(String country) ;
}
