package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.Property;
import com.realEstate.management_System.service.OwnerService;
import com.realEstate.management_System.service.PropertyService;
import com.realEstate.management_System.service.UnitService;
import org.springframework.dao.DataIntegrityViolationException;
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
@RequestMapping("/properties")
public class PropertyController {

    private final PropertyService propertyService;
    private final OwnerService ownerService;
    private final UnitService unitService;

    public PropertyController(PropertyService propertyService,
                              OwnerService ownerService,
                              UnitService unitService) {
        this.propertyService = propertyService;
        this.ownerService = ownerService;
        this.unitService = unitService;
    }

    @ModelAttribute
    public void dropdowns(Model model) {
        model.addAttribute("owners", ownerService.findAll());
        model.addAttribute("types", List.of("APARTMENT_BUILDING", "HOUSE", "COMMERCIAL"));
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("properties", propertyService.findAll());
        return "properties/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("property", new Property());
        return "properties/form";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("property", propertyService.findById(id));
        model.addAttribute("units", unitService.findByPropertyId(id));
        return "properties/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("property", propertyService.findById(id));
        return "properties/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("property") Property property, RedirectAttributes redirect) {
        propertyService.save(property);
        redirect.addFlashAttribute("success", "Property saved.");
        return "redirect:/properties";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            propertyService.delete(id);
            redirect.addFlashAttribute("success", "Property deleted.");
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error", "Cannot delete: this property still has units.");
        }
        return "redirect:/properties";
    }
}