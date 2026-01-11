package com.mlofa.homeservice.web.dto;

/**
 * DTO dla kafelka wysyłanego do frontendu.
 * Zgodny z modelem Tile w Angular (tile.model.ts).
 */
public record TileResponse(
        String id,
        String title,
        String description,
        String icon,
        String url,
        int order
) {
}

