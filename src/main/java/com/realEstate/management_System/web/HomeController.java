package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.AppUser;
import com.realEstate.management_System.repository.AppUserRepository;
import com.realEstate.management_System.service.LeaseService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final AppUserRepository appUserRepository;
    private final LeaseService leaseService;

    public HomeController(AppUserRepository appUserRepository, LeaseService leaseService) {
        this.appUserRepository = appUserRepository;
        this.leaseService = leaseService;
    }

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
        boolean isOwner = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_OWNER"));
        model.addAttribute("username", authentication.getName());
        model.addAttribute("isOwner", isOwner);
        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/my-leases")
    public String myLeases(Authentication authentication, Model model) {
        AppUser user = appUserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("username", user.getFullName());
        if (user.getTenant() != null) {
            model.addAttribute("leases", leaseService.findByTenantId(user.getTenant().getId()));
        }
        return "my-leases";
    }
}