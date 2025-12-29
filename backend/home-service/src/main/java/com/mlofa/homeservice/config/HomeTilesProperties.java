package com.mlofa.homeservice.config;

import com.mlofa.homeservice.domain.TileDto;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "mlofa.home")
public class HomeTilesProperties {

    private List<TileDto> tiles;

    public List<TileDto> getTiles() {
        return tiles;
    }

    public void setTiles(List<TileDto> tiles) {
        this.tiles = tiles;
    }
}