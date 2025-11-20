package fr.actuelburo.cv.service;

import fr.actuelburo.cv.model.Project;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final List<Project> projects = Arrays.asList(
        new Project(
            "mycv",
            "myCv – CV en ligne Symfony 6.1",
            "Auteur / Développeur principal",
            "https://github.com/Dev64sp/myCv",
            Arrays.asList("PHP", "Symfony 6.1", "Twig", "Composer"),
            "Créer un site CV moderne pour présenter mon profil de développeur sur un vrai projet Symfony.",
            "Proposer une carte de visite technique : montrer ma capacité à structurer un petit projet Symfony de bout en bout, déployer sur un hébergeur mutualisé et faire évoluer le contenu facilement.",
            "Architecture Symfony standard (controllers / routes / templates Twig). Utilisation d’un layout principal pour partager le header/footer, factorisation des sections du CV en blocs réutilisables. Déploiement via FTP / Git sur alwaysdata. Gestion de la configuration par environnement pour adapter les URLs et les assets.",
            "Confirmer la pertinence de Symfony même pour un petit site personnel et poser une base réutilisable pour d’autres mini-sites (portfolio, blog, etc.)."
        ),
        new Project(
            "plantetflower",
            "Plantetflower.com – Site Symfony 5.4",
            "Contributeur",
            "https://github.com/Dev64sp/plantetflower.com",
            Arrays.asList("PHP", "Symfony 5.4", "Twig", "E-commerce"),
            "Projet d’école autour d’un site vitrine / e-commerce pour la vente de plantes et fleurs.",
            "Participer à un projet Symfony existant, apprendre à respecter une base de code, les conventions de l’équipe et les contraintes fonctionnelles d’un site e-commerce.",
            "Travail sur des controllers existants, adaptation de vues Twig, intégration graphique, correction de bugs sur les pages produits et navigation. Utilisation du routing Symfony, des formulaires et de la gestion des assets (CSS/JS) dans un contexte réel.",
            "Apprentissage de la collaboration sur un projet existant : lire le code avant de le modifier, respecter les conventions de nommage, comprendre les impacts métiers d’un changement technique."
        ),
        new Project(
            "apkstream",
            "apkStream – Application Android de streaming",
            "Auteur / Développeur principal",
            "https://github.com/Dev64sp/apkStream",
            Arrays.asList("Kotlin", "Android", "Chromecast", "HTTP streaming"),
            "Application Android expérimentale pour lire des vidéos issues de sources en ligne (par exemple archive.org) avec support de Chromecast.",
            "Offrir une expérience de lecture vidéo fluide avec gestion d’une liste d’épisodes, lecture locale et cast, tout en explorant les APIs Android modernes.",
            "Utilisation de Kotlin, d’une Activity de lecture inspirée des exemples officiels Google Cast, gestion d’un RecyclerView pour la liste des épisodes, intégration du SDK Google Cast (CastContext, RemoteMediaClient…). Mise en place d’un petit serveur HTTP local pour exposer les flux encodés au Chromecast. Gestion de la synchronisation de l’état entre lecture locale et cast.",
            "Renforcer ma compréhension de l’écosystème Android (lifecycle, UI, compatibilité Chromecast) et expérimenter une architecture orientée média avec un pipeline d’encodage simple."
        ),
        new Project(
            "javabridge",
            "javaBridge – Orchestrateur asynchrone entre systèmes",
            "Auteur / Développeur principal",
            "https://github.com/Dev64sp/javaBridge",
            Arrays.asList("Java", "Spring Boot", "REST", "Queues", "MySQL"),
            "Série de POC pour concevoir un \"bridge\" entre un système demandeur et un système de traitement, avec file d’attente et callbacks.",
            "Tester différentes approches d’architecture asynchrone : queue MySQL, échange de messages, callbacks signés HMAC, contextes multiples par client.",
            "Plusieurs modules démontrent des patterns différents : persistance des messages en base, worker de consommation, appels HTTP vers un système aval, signature HMAC des callbacks, routage conditionnel selon un \"contexte\". Utilisation de Spring Boot pour exposer des APIs REST, gestions des DTO, logs détaillés, et scénarios de test via des contrôleurs de mock.",
            "Mise en pratique d’une architecture orientée événements utilisée ensuite dans mon travail chez Actuelburo. Le projet sert de laboratoire pour affiner les patterns (DLQ, retries, secrets par contexte)."
        ),
        new Project(
            "vaultbundle",
            "VaultBundle – Intégration HashiCorp Vault pour Symfony",
            "Auteur / Développeur principal",
            "https://github.com/Dev64sp/ActuelburoVaultBundle",
            Arrays.asList("PHP", "Symfony", "HashiCorp Vault", "Sécurité"),
            "Créer un bundle réutilisable pour accéder à HashiCorp Vault depuis des applications Symfony.",
            "Centraliser la gestion des secrets (mots de passe, clés d’API, TOTP) dans Vault et fournir une API PHP propre pour y accéder sans dupliquer la logique à chaque projet.",
            "Bundle Symfony structuré avec une classe principale, une configuration dédiée et des services injectés via le Container. Support du backend KV, paramétrage de l’URL Vault, token / AppRole, chemins de secrets. Fourniture d’un service de haut niveau pour récupérer les secrets, gérer les erreurs et faciliter l’intégration dans les applications existantes.",
            "Renforcer la sécurité et la maintenabilité des projets PHP en séparant totalement la configuration sensible du code. Poser les bases d’une approche DevSecOps plus industrialisée."
        ),
        new Project(
                "hycrypt",
                "hycrypt – Système de chiffrement hybride",
                "Auteur / Développeur principal",
                "https://github.com/Dev64sp/HycryptC",
                Arrays.asList("C#", "Sécurité"),
                "Bibliothèque C# pour implémenter un chiffrement hybride combinant cryptographie symétrique et asymétrique.",
                "Fournir une solution simple et sécurisée pour chiffrer des données en utilisant les points forts des deux types de cryptographie.",
				"Implémentation d’un algorithme hybride utilisant AES pour le chiffrement symétrique des données et RSA pour le chiffrement asymétrique de la clé AES. Gestion des clés, IVs, et padding. Fourniture d’une CLI simple pour chiffrer et déchiffrer des données, avec gestion des erreurs et validation des entrées.",
                "Approfondir mes connaissances en cryptographie et en sécurité des données, tout en créant une bibliothèque réutilisable pour des applications nécessitant un chiffrement robuste."
        )
    );

    public List<Project> findAll() {
        return Collections.unmodifiableList(projects);
    }

    public Optional<Project> findById(String id) {
        return projects.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();
    }
}
