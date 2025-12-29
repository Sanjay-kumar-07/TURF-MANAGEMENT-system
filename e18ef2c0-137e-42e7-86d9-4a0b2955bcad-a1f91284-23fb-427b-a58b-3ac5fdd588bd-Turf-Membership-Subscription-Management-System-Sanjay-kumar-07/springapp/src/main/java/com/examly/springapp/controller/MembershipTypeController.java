package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeRepository membershipTypeRepository;

    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeRepository.save(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        if (membershipTypeRepository.existsById(id)) {
            membershipType.setTypeId(id);
            MembershipType updated = membershipTypeRepository.save(membershipType);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        Optional<MembershipType> membershipType = membershipTypeRepository.findById(id);
        return membershipType.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> types = membershipTypeRepository.findByTypeName(name);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(
            @RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> types = membershipTypeRepository.findByPriceRange(min, max);
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        List<MembershipType> types = membershipTypeRepository.findByDurationGreaterThan(duration);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeRepository.findByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}
