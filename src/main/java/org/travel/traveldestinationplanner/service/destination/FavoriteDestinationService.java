package org.travel.traveldestinationplanner.service.destination;

import org.travel.traveldestinationplanner.model.entity.destination.FavoriteDestination;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;

import java.util.List;

public interface FavoriteDestinationService {
    void addToFavorite(UserAccount user, Long destinationId);
    void deleteFromFavorite(UserAccount user, Long destinationId);
    List<FavoriteDestination> getAllFavorites();

    }
