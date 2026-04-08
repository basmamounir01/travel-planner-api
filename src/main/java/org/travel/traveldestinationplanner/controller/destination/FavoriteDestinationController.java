package org.travel.traveldestinationplanner.controller.destination;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;
import org.travel.traveldestinationplanner.model.entity.destination.FavoriteDestination;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;
import org.travel.traveldestinationplanner.service.destination.FavoriteDestinationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/favorites")
public class FavoriteDestinationController {

    private final FavoriteDestinationService favoriteDestinationService;

    @PostMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> addFavorite(@AuthenticationPrincipal UserAccount userAccount, @PathVariable Long id) {
        favoriteDestinationService.addToFavorite(userAccount,id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Added to favorites"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteFromFavorite(@AuthenticationPrincipal UserAccount userAccount, @PathVariable Long id) {
        favoriteDestinationService.deleteFromFavorite(userAccount,id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Deleted from favorites"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FavoriteDestination>>> getFavoriteDestinations(){
        List<FavoriteDestination> favoriteDestinations = favoriteDestinationService.getAllFavorites();
        return ResponseEntity.ok(new ApiResponse<>(true , favoriteDestinations.size() , "All Favorites " , favoriteDestinations));
    }
}
