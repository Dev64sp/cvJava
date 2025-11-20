package fr.actuelburo.cv.model;

import java.util.List;

public class Project {
    private final String id;
    private final String name;
    private final String role;
    private final String githubUrl;
    private final List<String> techStack;
    private final String context;
    private final String objectives;
    private final String implementation;
    private final String lessonsLearned;

    public Project(String id,
                   String name,
                   String role,
                   String githubUrl,
                   List<String> techStack,
                   String context,
                   String objectives,
                   String implementation,
                   String lessonsLearned) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.githubUrl = githubUrl;
        this.techStack = techStack;
        this.context = context;
        this.objectives = objectives;
        this.implementation = implementation;
        this.lessonsLearned = lessonsLearned;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public String getContext() {
        return context;
    }

    public String getObjectives() {
        return objectives;
    }

    public String getImplementation() {
        return implementation;
    }

    public String getLessonsLearned() {
        return lessonsLearned;
    }
}
