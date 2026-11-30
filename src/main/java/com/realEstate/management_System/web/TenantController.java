package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.Tenant;
import com.realEstate.management_System.service.LeaseService;
import com.realEstate.management_System.service.TenantService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tenants")
public class TenantController {

    private final TenantService tenantService;
    private final LeaseService leaseService;

    public TenantController(TenantService tenantService, LeaseService leaseService) {
        this.tenantService = tenantService;
        this.leaseService = leaseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tenants", tenantService.findAll());
        return "tenants/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("tenant", new Tenant());
        return "tenants/form";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("tenant", tenantService.findById(id));
        model.addAttribute("leases", leaseService.findByTenantId(id));
        return "tenants/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("tenant", tenantService.findById(id));
        return "tenants/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("tenant") Tenant tenant, RedirectAttributes redirect) {
        tenantService.save(tenant);
        redirect.addFlashAttribute("success", "Tenant saved.");
        return "redirect:/tenants";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            tenantService.delete(id);
            redirect.addFlashAttribute("success", "Tenant deleted.");
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error", "Cannot delete: this tenant has leases.");
        }
        return "redirect:/tenants";
    }
}