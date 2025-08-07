package com.sofka.parkback.rest;

import com.sofka.parkback.entity.Attraction;
import com.sofka.parkback.service.AttractionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/attractions")
@CrossOrigin(origins = "http://localhost:5173")
public class AttractionController {

    private final AttractionService attractionService;

    @GetMapping
    public List<Attraction> findAllAttractions() {
        return attractionService.getAllAttractions();
    }

    @PutMapping("/{numberId}/{attractionId}")
    public Boolean enterToAttraction(@PathVariable String numberId,@PathVariable Long attractionId) {
        return attractionService.visitAttraction(numberId, attractionId);
    }

    @PutMapping()
    public Attraction updateAttraction(@RequestBody Attraction attraction) {
        return attractionService.editAttraction(attraction);
    }

    @PutMapping("/changeStatus/{attractionId}")
    public Boolean editStatusAttraction(@PathVariable Long attractionId) {
        return attractionService.updateStatusAttraction(attractionId);
    }
}
