package org.travel.traveldestinationplanner.controller.externalDestination;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;
import org.travel.traveldestinationplanner.model.dto.ExternalDestinationDTO;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.service.externalDestination.ExternalDestinationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/externalDestinations")
public class ExternalDestinationController {

    private final ExternalDestinationService destinationService;

    @PostMapping("/name")
    public ResponseEntity<ApiResponse<String>> createDestinationByApi(@Valid @RequestBody DestinationDTO destinationDTO) {
        destinationService.createDestinationByApi(destinationDTO);
        return ResponseEntity.ok(new ApiResponse<>(true,0,"Destination added successfully",destinationDTO.getCountry()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ExternalDestinationDTO>>> getAllExternalCountries() {
        List<ExternalDestinationDTO> countries = destinationService.getAllExternalDestinations();
        return ResponseEntity.ok(new ApiResponse<>(true, countries.size(),"External data fetched", countries));
    }

    @PostMapping("/import")
    public ResponseEntity<ApiResponse<String>> createDestinationsApi(@RequestParam String country) {
        destinationService.addSelectedDestination(country);
        return ResponseEntity.ok(new ApiResponse<>(true,"Destination added successfully"));
    }

}
