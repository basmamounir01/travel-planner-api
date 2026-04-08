package org.travel.traveldestinationplanner.model.dto.destination;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DestinationDTO {

    private Long id;
    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Description is required")
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;
    private String capital;
    private String region;
    private String flag;
    private String currency;
    private Long population;
    private String image;

}
