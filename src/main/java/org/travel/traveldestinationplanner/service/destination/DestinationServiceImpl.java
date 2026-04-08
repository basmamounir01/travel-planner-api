package org.travel.traveldestinationplanner.service.destination;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.travel.traveldestinationplanner.mapper.user.Mapper;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.repository.destination.DestinationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DestinationServiceImpl implements DestinationService{
    private final DestinationRepository destinationRepository;

    @Override
    public void createDestination(DestinationDTO destinationDTO) {
        Destination destination = Mapper.toDestination(destinationDTO);
        destinationRepository.save(destination);
    }

    @Override
    public void updateDestination(Long id, DestinationDTO destinationDTO) {
        Destination destination = getDestinationById(id);
        destination.setCapital(destinationDTO.getCapital());
        destination.setDescription(destinationDTO.getDescription());
        destination.setCountry(destinationDTO.getCountry());
        destination.setFlag(destinationDTO.getFlag());
        destination.setCurrency(destinationDTO.getCurrency());
        destination.setPopulation(destinationDTO.getPopulation());
        destination.setImage(destinationDTO.getImage());
        destination.setRegion(destinationDTO.getRegion());
        destinationRepository.save(destination);
    }

    @Override
    public void deleteDestination(Long id) {
        Destination destination = getDestinationById(id);
        destinationRepository.delete(destination);
    }

    @Override
    public Destination getDestinationById(Long id) {
        return destinationRepository.findById(id).orElseThrow(() -> new RuntimeException("Destination not found"));
    }

    @Override
    public List<Destination> getAllDestinations() {
        return destinationRepository.findAll();
    }

}
