package org.travel.traveldestinationplanner.service.externalDestination;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.travel.traveldestinationplanner.mapper.user.Mapper;
import org.travel.traveldestinationplanner.model.dto.ExternalDestinationDTO;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.repository.destination.DestinationRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExternalDestinationServiceImpl implements ExternalDestinationService{

    private final DestinationRepository destinationRepository;
    private final DestinationClient destinationClient;

    @Override
    public void addSelectedDestination(String country){
        List<ExternalDestinationDTO> externalCountries = destinationClient.getCountryByName(country);

        if (externalCountries == null || externalCountries.isEmpty()) return;
        List<Destination> destinationsToSave = new ArrayList<>();
        for (ExternalDestinationDTO external : externalCountries) {
            try {
                DestinationDTO dto = new DestinationDTO();

                if (external.getName() != null) {
                    dto.setCountry(external.getName().getCommon());
                }
                if (external.getCapital() != null && !external.getCapital().isEmpty()) {
                    dto.setCapital(external.getCapital().get(0));
                }
                if (external.getCurrencies() != null && !external.getCurrencies().isEmpty()) {
                    String code = external.getCurrencies().keySet().iterator().next();
                    String symbol = external.getCurrencies().values().iterator().next().getSymbol();
                    dto.setCurrency(code + " (" + (symbol != null ? symbol : "") + ")");
                }
                if (external.getFlags() != null) {
                    dto.setImage(external.getFlags().getPng());
                }
                dto.setFlag(external.getFlag());
                dto.setRegion(external.getRegion());
                dto.setPopulation(external.getPopulation());
                dto.setDescription(external.getFlags().getAlt());
                destinationsToSave.add(Mapper.toDestination(dto));

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        if (!destinationsToSave.isEmpty()) {
            destinationRepository.saveAll(destinationsToSave);
        }
    }

    @Override
    public List<ExternalDestinationDTO> getAllExternalDestinations(){
        return destinationClient.getCountries();
    }

    @Override
    public void createDestinationByApi(DestinationDTO destinationDTO) {
        List<ExternalDestinationDTO> destinations =  destinationClient.getCountryByName(destinationDTO.getCountry());
        if(destinations != null && !destinations.isEmpty()) {
            ExternalDestinationDTO countryExternalDTO = destinations.getFirst();
            destinationDTO.setCountry(countryExternalDTO.getName().getCommon());
            destinationDTO.setImage(countryExternalDTO.getFlags().getPng());
            destinationDTO.setFlag(countryExternalDTO.getFlag());
            destinationDTO.setPopulation(countryExternalDTO.getPopulation());
            if (countryExternalDTO.getCurrencies() != null && !countryExternalDTO.getCurrencies().isEmpty()) {
                String symbol = countryExternalDTO.getCurrencies().keySet().iterator().next()
                        +" ("+
                        countryExternalDTO.getCurrencies().values().iterator().next().getSymbol()
                        +")";
                destinationDTO.setCurrency(symbol);
            }
            destinationDTO.setPopulation(countryExternalDTO.getPopulation());
            destinationDTO.setCapital(countryExternalDTO.getCapital().getFirst());
            destinationDTO.setRegion(countryExternalDTO.getRegion());
        }
        destinationRepository.save(Mapper.toDestination(destinationDTO));
    }

}
