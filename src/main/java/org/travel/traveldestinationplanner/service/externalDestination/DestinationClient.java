package org.travel.traveldestinationplanner.service.externalDestination;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.travel.traveldestinationplanner.model.dto.ExternalDestinationDTO;

import java.util.List;

@FeignClient(name = "destinationClient",url = "https://restcountries.com/v3.1/")
public interface DestinationClient {

    @GetMapping("/name/{name}?fullText=true")
    List<ExternalDestinationDTO> getCountryByName(@PathVariable("name") String name);

    @GetMapping("/all?fields=name,capital,currencies,flags,flag,population,region")
    List<ExternalDestinationDTO> getCountries();

}

