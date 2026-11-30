package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.Lease;
import com.realEstate.management_System.service.LeaseService;
import com.realEstate.management_System.service.TenantService;
import com.realEstate.management_System.service.UnitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/leases")
public class LeaseController {

    private final LeaseService leaseService;
    private final UnitService unitService;
    private final TenantService tenantService;

    public LeaseController(LeaseService leaseService,
                           UnitService unitService,
                           TenantService tenantService) {
        this.leaseService = leaseService;
        this.unitService = unitService;
        this.tenantService = tenantService;
    }

    @ModelAttribute
    public void dropdowns(Model model) {
        model.addAttribute("units", unitService.findAll());
        model.addAttribute("tenants", tenantService.findAll());
        model.addAttribute("statuses", List.of("DRAFT", "ACTIVE", "EXPIRED", "TERMINATED"));
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("leases", leaseService.findAll());
        return "leases/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("lease", new Lease());
        return "leases/form";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("lease", leaseService.findById(id));
        return "leases/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("lease", leaseService.findById(id));
        return "leases/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("lease") Lease lease, RedirectAttributes redirect) {
        leaseService.save(lease);
        redirect.addFlashAttribute("success", "Lease saved.");
        return "redirect:/leases";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        leaseService.delete(id);
        redirect.addFlashAttribute("success", "Lease deleted.");
        return "redirect:/leases";
    }
}