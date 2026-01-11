package com.mlofa.homeservice.domain;

import java.util.List;

public record TileDto(
        String id,
        String title,
        String description,
        String icon,
        String route,
        String apiBase,
        Integer order,
        List<String> requiredRoles
) {
}
