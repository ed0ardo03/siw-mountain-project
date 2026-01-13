package it.uniroma3.siw.siw_montain.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import it.uniroma3.siw.siw_montain.model.Mountain;
import it.uniroma3.siw.siw_montain.model.Review;
import it.uniroma3.siw.siw_montain.repository.MountainRepository;
import it.uniroma3.siw.siw_montain.repository.ReviewRepository;
import it.uniroma3.siw.siw_montain.repository.CategoryRepository;
import jakarta.validation.Valid;

@Controller
public class MountainController {

    @Autowired private MountainRepository mountainRepository;
    @Autowired private ReviewRepository reviewRepository;
    @Autowired private CategoryRepository categoryRepository;

    @GetMapping({"/", "/mountains"})
    public String getMountains(Model model) {
        model.addAttribute("mountains", this.mountainRepository.findAll());
        return "mountains.html";
    }

    @GetMapping("/mountain/{id}")
    public String getMountain(@PathVariable("id") Long id, Model model) {
        Mountain mountain = this.mountainRepository.findById(id).orElse(null);
        model.addAttribute("mountain", mountain);
        model.addAttribute("review", new Review());
        return "mountain.html";
    }

    @GetMapping("/formNewMountain")
    public String formNewMountain(Model model) {
        model.addAttribute("mountain", new Mountain());
        model.addAttribute("categories", this.categoryRepository.findAll());
        return "formNewMountain.html";
    }

    @PostMapping("/mountain")
    public String saveMountain(@Valid @ModelAttribute("mountain") Mountain mountain, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", this.categoryRepository.findAll());
            return "formNewMountain.html";
        }
        
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String currentUsername = ((UserDetails)principal).getUsername();
            if (mountain.getId() != null) {
                // Modifica: recuperiamo l'autore originale
                Mountain old = this.mountainRepository.findById(mountain.getId()).orElse(null);
                if (old != null) mountain.setAuthor(old.getAuthor());
            } else {
                // Nuovo: l'autore è l'utente loggato
                mountain.setAuthor(currentUsername);
            }
        }
        this.mountainRepository.save(mountain);
        return "redirect:/mountains";
    }

    @GetMapping("/deleteMountain/{id}")
    public String deleteMountain(@PathVariable("id") Long id) {
        Mountain m = this.mountainRepository.findById(id).orElse(null);
        if (m != null && hasPermission(m.getAuthor())) {
            this.mountainRepository.deleteById(id);
        }
        return "redirect:/mountains";
    }

    @GetMapping("/formUpdateMountain/{id}")
    public String formUpdateMountain(@PathVariable("id") Long id, Model model) {
        Mountain m = this.mountainRepository.findById(id).orElse(null);
        if (m != null && hasPermission(m.getAuthor())) {
            model.addAttribute("mountain", m);
            model.addAttribute("categories", this.categoryRepository.findAll());
            return "formNewMountain.html";
        }
        return "redirect:/mountains";
    }

    @PostMapping("/review/{mountainId}")
    public String saveReview(@PathVariable("mountainId") Long mountainId, @ModelAttribute("review") Review review) {
        Mountain mountain = this.mountainRepository.findById(mountainId).orElse(null);
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails && mountain != null) {
            review.setEvaluator(((UserDetails)principal).getUsername());
            review.setMountain(mountain);
            this.reviewRepository.save(review);
        }
        return "redirect:/mountain/" + mountainId;
    }

    @GetMapping("/deleteReview/{id}")
    public String deleteReview(@PathVariable("id") Long id) {
        Review r = this.reviewRepository.findById(id).orElse(null);
        if (r != null && hasPermission(r.getEvaluator())) {
            Long mId = r.getMountain().getId();
            this.reviewRepository.deleteById(id);
            return "redirect:/mountain/" + mId;
        }
        return "redirect:/mountains";
    }

    // LOGICA DI CONTROLLO: Autore o Admin
    private boolean hasPermission(String owner) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            UserDetails user = (UserDetails) principal;
            boolean isAdmin = user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
            return isAdmin || user.getUsername().equals(owner);
        }
        return false;
    }
}