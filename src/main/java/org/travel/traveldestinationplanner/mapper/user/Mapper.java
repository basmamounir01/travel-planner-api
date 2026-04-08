package org.travel.traveldestinationplanner.mapper.user;

import org.springframework.stereotype.Component;
import org.travel.traveldestinationplanner.model.dto.destination.DestinationDTO;
import org.travel.traveldestinationplanner.model.dto.user.UserResponseDTO;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;

@Component
public class Mapper {

    public static UserResponseDTO toUserDto(UserAccount userAccount) {
        if(userAccount == null) return null;

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(userAccount.getId());
        userResponseDTO.setFirstName(userAccount.getFirstName());
        userResponseDTO.setLastName(userAccount.getLastName());
        userResponseDTO.setEmail(userAccount.getEmail());
        userResponseDTO.setPhoneNumber(userAccount.getPhoneNumber());
        userResponseDTO.setRole(userAccount.getRole());
        userResponseDTO.setActive(userAccount.isActive());

        return userResponseDTO;
    }

    public static DestinationDTO toDestinationDTO(Destination destination) {
        if(destination == null) return null;
        DestinationDTO destinationDTO = new DestinationDTO();
        destinationDTO.setCapital(destination.getCapital());
        destinationDTO.setId(destination.getId());
        destinationDTO.setCountry(destination.getCountry());
        destinationDTO.setCurrency(destination.getCurrency());
        destinationDTO.setDescription(destination.getDescription());
        destinationDTO.setFlag(destination.getFlag());
        destinationDTO.setRegion(destination.getRegion());
        destinationDTO.setPopulation(destination.getPopulation());
        destinationDTO.setImage(destination.getImage());

        return destinationDTO;
    }

    public static Destination toDestination(DestinationDTO dto) {
        if(dto == null) return null;
        Destination destination = new Destination();
        destination.setCountry(dto.getCountry());
        destination.setCapital(dto.getCapital());
        destination.setRegion(dto.getRegion());
        destination.setDescription(dto.getDescription());
        destination.setImage(dto.getImage());
        destination.setFlag(dto.getFlag());
        destination.setCurrency(dto.getCurrency());
        destination.setPopulation(dto.getPopulation());

        return destination;
    }
}
