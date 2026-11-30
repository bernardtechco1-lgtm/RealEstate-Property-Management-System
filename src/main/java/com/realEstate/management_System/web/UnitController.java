package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.Unit;
import com.realEstate.management_System.service.LeaseService;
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
@RequestMapping("/units")
public class UnitController {

    private final UnitService unitService;
    private final PropertyService propertyService;
    private final LeaseService leaseService;

    public UnitController(UnitService unitService,
                          PropertyService propertyService,
                          LeaseService leaseService) {
        this.unitService = unitService;
        this.propertyService = propertyService;
        this.leaseService = leaseService;
    }

    @ModelAttribute
    public void dropdowns(Model model) {
        model.addAttribute("properties", propertyService.findAll());
        model.addAttribute("statuses", List.of("VACANT", "OCCUPIED", "MAINTENANCE"));
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("units", unitService.findAll());
        return "units/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("unit", new Unit());
        return "units/form";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("unit", unitService.findById(id));
        model.addAttribute("leases", leaseService.findByUnitId(id));
        return "units/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("unit", unitService.findById(id));
        return "units/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("unit") Unit unit, RedirectAttributes redirect) {
        unitService.save(unit);
        redirect.addFlashAttribute("success", "Unit saved.");
        return "redirect:/units";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            unitService.delete(id);
            redirect.addFlashAttribute("success", "Unit deleted.");
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error", "Cannot delete: this unit has leases.");
        }
        return "redirect:/units";
    }
}