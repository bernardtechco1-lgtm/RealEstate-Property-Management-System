package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.AppUser;
import com.realEstate.management_System.domain.Unit;
import com.realEstate.management_System.repository.AppUserRepository;
import com.realEstate.management_System.service.LeaseService;
import com.realEstate.management_System.service.PropertyService;
import com.realEstate.management_System.service.TenantService;
import com.realEstate.management_System.service.UnitService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final AppUserRepository appUserRepository;
    private final LeaseService leaseService;
    private final PropertyService propertyService;
    private final UnitService unitService;
    private final TenantService tenantService;

    public HomeController(AppUserRepository appUserRepository,
                          LeaseService leaseService,
                          PropertyService propertyService,
                          UnitService unitService,
                          TenantService tenantService) {
        this.appUserRepository = appUserRepository;
        this.leaseService = leaseService;
        this.propertyService = propertyService;
        this.unitService = unitService;
        this.tenantService = tenantService;
    }

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
        boolean isOwner = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_OWNER"));

        AppUser user = appUserRepository.findByEmail(authentication.getName()).orElse(null);
        model.addAttribute("username", user != null ? user.getFullName() : authentication.getName());
        model.addAttribute("isOwner", isOwner);

        if (isOwner) {
            List<Unit> units = unitService.findAll();
            long occupied = units.stream().filter(u -> "OCCUPIED".equals(u.getStatus())).count();
            long vacant = units.stream().filter(u -> "VACANT".equals(u.getStatus())).count();
            long activeLeases = leaseService.findAll().stream()
                    .filter(l -> "ACTIVE".equals(l.getStatus())).count();

            model.addAttribute("propertyCount", propertyService.findAll().size());
            model.addAttribute("unitCount", units.size());
            model.addAttribute("occupiedCount", occupied);
            model.addAttribute("vacantCount", vacant);
            model.addAttribute("tenantCount", tenantService.findAll().size());
            model.addAttribute("activeLeaseCount", activeLeases);
            model.addAttribute("occupancyRate", units.isEmpty() ? 0 : occupied * 100 / units.size());
        }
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