package com.mlofa.homeservice.domain;

import java.util.List;

public record TileDto(
        String id,
        String title,
        String description,
        String icon,
        String route,
        String apiBase,
        List<String> requiredRoles
) {
}
