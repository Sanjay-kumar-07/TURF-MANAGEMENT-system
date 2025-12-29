package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/memberships")
public class MembershipController {

    @GetMapping("/{membershipId}")
    public String getMembershipById(@PathVariable int membershipId) {
        return "Membership ID: " + membershipId;
    }
}





