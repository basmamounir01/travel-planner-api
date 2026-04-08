package org.travel.traveldestinationplanner.service.destination;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.travel.traveldestinationplanner.model.entity.destination.Destination;
import org.travel.traveldestinationplanner.model.entity.destination.FavoriteDestination;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;
import org.travel.traveldestinationplanner.repository.destination.FavoriteDestinationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteDestinationServiceImpl implements FavoriteDestinationService {

    private final FavoriteDestinationRepository favoriteDestinationRepository;
    private final DestinationService destinationService;

    @Override
    public void addToFavorite(UserAccount user, Long destinationId) {
        Destination destination = destinationService.getDestinationById(destinationId);
        if(!favoriteDestinationRepository.existsByUserAccountAndDestination(user,destination)){
            FavoriteDestination favorite = new FavoriteDestination();
            favorite.setDestination(destination);
            favorite.setUserAccount(user);
            favoriteDestinationRepository.save(favorite);
        }
    }

    @Override
    public void deleteFromFavorite(UserAccount user, Long destinationId) {
        Destination destination = destinationService.getDestinationById(destinationId);
        if(favoriteDestinationRepository.existsByUserAccountAndDestination(user,destination)){
        favoriteDestinationRepository.deleteByUserAccountAndDestination(user,destination);
        }
    }

    public List<FavoriteDestination> getAllFavorites(){
        return favoriteDestinationRepository.findAll();
    }
}
