package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.SearchCitiesResult;
import com.example.postgres.demo.services.OpenStreetMapService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("osm")
@SecurityRequirement(name = "bearer-token")
@Tag(name = "Open street map operations")
public class OSMController {
    private OpenStreetMapService openStreetMapService;

    public OSMController(OpenStreetMapService openStreetMapService) {
        this.openStreetMapService = openStreetMapService;
    }

    @GetMapping(value = "search")
    public ResponseEntity<List<SearchCitiesResult>> search(String query) throws Exception {
        return ResponseEntity.ok(openStreetMapService.searchCities(query));
    }
}
