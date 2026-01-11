package com.mlofa.homeservice.web;

import com.mlofa.homeservice.config.HomeTilesProperties;
import com.mlofa.homeservice.domain.TileDto;
import com.mlofa.homeservice.web.dto.TileResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
public class HomeController {

    private final HomeTilesProperties properties;

    public HomeController(HomeTilesProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/api/home/tiles")
    public List<TileResponse> tiles(@AuthenticationPrincipal Jwt jwt) {
        Set<String> userRoles = jwt != null ? extractRoles(jwt) : Set.of();

        return properties.getTiles().stream()
                .filter(tile ->
                        tile.requiredRoles() == null ||
                                tile.requiredRoles().isEmpty() ||
                                tile.requiredRoles().stream().anyMatch(userRoles::contains)
                )
                .map(this::toResponse)
                .toList();
    }

    private TileResponse toResponse(TileDto dto) {
        return new TileResponse(
                dto.id(),
                dto.title(),
                dto.description(),
                dto.icon(),
                dto.route(), // Frontend oczekuje 'url', ale route jest tym samym
                dto.order() != null ? dto.order() : 0
        );
    }

    private Set<String> extractRoles(Jwt jwt) {
        var realmAccess = jwt.getClaimAsMap("realm_access");
        if (realmAccess == null) return Set.of();

        var roles = (List<String>) realmAccess.get("roles");
        return roles != null ? Set.copyOf(roles) : Set.of();
    }
}