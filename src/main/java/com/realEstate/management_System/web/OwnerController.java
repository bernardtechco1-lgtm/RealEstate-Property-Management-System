package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.Owner;
import com.realEstate.management_System.service.OwnerService;
import com.realEstate.management_System.service.PropertyService;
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
@RequestMapping("/owners")
public class OwnerController {

    private final OwnerService ownerService;
    private final PropertyService propertyService;

    public OwnerController(OwnerService ownerService, PropertyService propertyService) {
        this.ownerService = ownerService;
        this.propertyService = propertyService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("owners", ownerService.findAll());
        return "owners/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("owner", new Owner());
        return "owners/form";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("owner", ownerService.findById(id));
        model.addAttribute("properties", propertyService.findByOwnerId(id));
        return "owners/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("owner", ownerService.findById(id));
        return "owners/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("owner") Owner owner, RedirectAttributes redirect) {
        ownerService.save(owner);
        redirect.addFlashAttribute("success", "Owner saved.");
        return "redirect:/owners";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            ownerService.delete(id);
            redirect.addFlashAttribute("success", "Owner deleted.");
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error", "Cannot delete: this owner still has properties.");
        }
        return "redirect:/owners";
    }
}