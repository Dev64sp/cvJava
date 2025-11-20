package fr.actuelburo.cv.web;

import fr.actuelburo.cv.model.Project;
import fr.actuelburo.cv.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        List<Project> projects = service.findAll();
        model.addAttribute("projects", projects);
        return "projects";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable String id, Model model) {
        Project project = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Projet introuvable : " + id));
        model.addAttribute("project", project);
        return "project-detail";
    }
}
