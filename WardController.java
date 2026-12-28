package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.Ward;
import com.smartcare.smartcare.service.WardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wards")
public class WardController {

    private final WardService wardService;

    public WardController(WardService wardService) {
        this.wardService = wardService;
    }

    @GetMapping
    public List<Ward> getAllWards() {
        return wardService.getAllWards();
    }

    @GetMapping("/{id}")
    public Ward getWardById(@PathVariable Integer id) {
        return wardService.getWardById(id);
    }

    @GetMapping("/{id}/availability")
    public Map<String, Object> getWardAvailability(@PathVariable Integer id) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("wardId", id);
        body.put("occupiedBeds", wardService.getOccupiedBeds(id));
        body.put("totalBeds", wardService.getWardById(id).getTotalBeds());
        body.put("hasAvailableBed", wardService.hasAvailableBed(id));
        body.put("availableBeds", wardService.getAvailableBeds(id));
        return body;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ward createWard(@RequestBody Ward ward) {
        return wardService.createWard(ward);
    }

    @PutMapping("/{id}")
    public Ward updateWard(@PathVariable Integer id, @RequestBody Ward updated) {
        return wardService.updateWard(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWard(@PathVariable Integer id) {
        wardService.deleteWard(id);
        return ResponseEntity.noContent().build();
    }
}
