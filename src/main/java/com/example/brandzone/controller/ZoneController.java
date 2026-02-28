package com.example.brandzone.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.brandzone.model.Zone;
import com.example.brandzone.service.ZoneService;

@Controller
public class ZoneController {

 @Autowired
 private ZoneService service;

 @GetMapping("/")
 public String dashboard(Model model) {
   model.addAttribute("zones", service.getAllZones());
   model.addAttribute("zone", new Zone());
   return "dashboard";
 }

 @PostMapping("/save")
 public String save(@ModelAttribute Zone zone) {
   service.saveZone(zone);
   return "redirect:/";
 }

 @GetMapping("/edit/{id}")
 public String edit(@PathVariable Long id, Model model) {
   model.addAttribute("zone", service.getZone(id));
   model.addAttribute("zones", service.getAllZones());
   return "dashboard";
 }

 @GetMapping("/delete/{id}")
 public String delete(@PathVariable Long id) {
   service.deleteZone(id);
   return "redirect:/";
 }
}