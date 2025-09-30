package com.arnav.testLeaflet.Controller;

import com.arnav.testLeaflet.Service.LocationService;
import com.arnav.testLeaflet.model.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationService service;

    @PostMapping("/setMarker")
    public ResponseEntity<Location> setLocationMarker(@RequestBody Location marker){
        Location saved = service.addMarker(marker);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/getMarkers")
    public ResponseEntity<List<Location>> getMarkers(){
        List<Location> locate = service.getMarkerLocations();
        if(locate.isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(locate);
        }
    }

    @DeleteMapping("/deleteMarker/{id}")
    public ResponseEntity<String> deleteMarker(@PathVariable Long id){
        try{
            service.deleteMarker(id);
            return ResponseEntity.ok("Marker Deleted Sucessfully");
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/verifyMarker/{id}")
    public ResponseEntity<String> verifyMarker(@PathVariable Long id){
        try{
            service.verifyMarker(id);
            return ResponseEntity.ok("Marker Verified");
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body("Unable to verify");
        }
    }
}
