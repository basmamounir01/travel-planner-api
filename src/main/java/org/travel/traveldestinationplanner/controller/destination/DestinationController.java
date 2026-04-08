package org.travel.traveldestinationplanner.controller.destination;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.travel.traveldestinationplanner.mapper.user.Mapper;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.service.destination.DestinationService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/destinations")
public class DestinationController {
    private final DestinationService destinationService;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createDestination(@Valid @RequestBody DestinationDTO destinationDTO) {
        destinationService.createDestination(destinationDTO);
        return ResponseEntity.ok(new ApiResponse<>(true,0,"Destination added successfully",destinationDTO.getCountry()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DestinationDTO>>> getDestinations() {
        List<Destination> destinations = destinationService.getAllDestinations();
        List<DestinationDTO> destinationDTOs = destinations.stream().map(Mapper::toDestinationDTO).collect(Collectors.toList());
        return ResponseEntity.
                ok(new ApiResponse<>(true,
                destinationDTOs.size(),
                "All destinations",
                destinationDTOs));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DestinationDTO>> getDestination(@PathVariable Long id) {
        Destination destination = destinationService.getDestinationById(id);
        return ResponseEntity.
                ok(new ApiResponse<>(true,
                        1,
                        "destination",
                        Mapper.toDestinationDTO(destination)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.
                ok(new ApiResponse<>(true,
                        "destination with ID " + id + " deleted successfully"));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> updateDestination(@PathVariable Long id, @RequestBody DestinationDTO destinationDTO) {
        destinationService.updateDestination(id,destinationDTO);
        return ResponseEntity.ok(new ApiResponse<>(true,
                "destination with ID " + id + " updated successfully"));
    }

}
