package org.pcworld.microservicea.service;

import org.pcworld.microservicea.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Arrays;
import java.util.List;

@Service
public class BasicRestTemplateService {

    @Autowired
    private RestTemplate restTemplate;

    // === MÉTHODES GET - Récupération de données ===

    /**
     * getForObject() - Méthode la plus simple pour récupérer un objet
     * Utilisée quand on ne besoin que du corps de la réponse
     */
    public User getUserById(Long id) {
        String url = "http://service-b/api/users/" + id;
        // getForObject(url, typeDeRetour)
        return restTemplate.getForObject(url, User.class);
    }

    /**
     * getForEntity() - Récupère l'objet ET les métadonnées (headers, status code)
     * Utilisée quand on a besoin d'informations supplémentaires
     */
    public ResponseEntity<User> getUserWithDetails(Long id) {
        String url = "http://service-b/api/users/" + id;
        // getForEntity(url, typeDeRetour) - retourne ResponseEntity
        return restTemplate.getForEntity(url, User.class);
    }

    /**
     * Récupération d'une liste d'objets
     * getForObject ne gère pas directement List, donc on utilise un tableau
     */
    public List<User> getAllUsers() {
        String url = "http://service-b/api/users";
        // On récupère un tableau et on le convertit en liste
        User[] usersArray = restTemplate.getForObject(url, User[].class);
        return Arrays.asList(usersArray);
    }

    /**
     * Récupération avec paramètres de requête
     * Utilisation de UriComponentsBuilder pour construire l'URL
     */
    public List<User> getUsersByDepartment(String department) {
        // Construction sécurisée de l'URL avec paramètres
        String url = UriComponentsBuilder.fromHttpUrl("http://service-b/api/users")
                .queryParam("department", department)
                .toUriString();

        User[] usersArray = restTemplate.getForObject(url, User[].class);
        return Arrays.asList(usersArray);
    }

    // === MÉTHODES POST - Création de ressources ===

    /**
     * postForObject() - Crée une ressource et retourne l'objet créé
     * La sérialisation JSON est automatique
     */
    public User createUser(User user) {
        String url = "http://service-b/api/users";
        // postForObject(url, objetAEnvoyer, typeDeRetour)
        return restTemplate.postForObject(url, user, User.class);
    }

    /**
     * postForEntity() - Crée une ressource et retourne ResponseEntity
     * Utile pour accéder aux headers et au code status
     */
    public ResponseEntity<User> createUserWithResponse(User user) {
        String url = "http://service-b/api/users";
        // postForEntity(url, objetAEnvoyer, typeDeRetour)
        return restTemplate.postForEntity(url, user, User.class);
    }

    /**
     * postForLocation() - Crée une ressource et retourne l'URI de la ressource créée
     * Utile pour obtenir l'URL de la nouvelle ressource
     */
    public URI createUserAndGetLocation(User user) {
        String url = "http://service-b/api/users";
        // postForLocation(url, objetAEnvoyer) - retourne URI
        return restTemplate.postForLocation(url, user);
    }

    // === MÉTHODES PUT - Mise à jour de ressources ===

    /**
     * put() - Met à jour une ressource
     * Ne retourne rien (void)
     */
    public void updateUser(Long id, User user) {
        String url = "http://service-b/api/users/" + id;
        // put(url, objetMisAJour)
        restTemplate.put(url, user);
    }

    // === MÉTHODES DELETE - Suppression de ressources ===

    /**
     * delete() - Supprime une ressource
     * Ne retourne rien (void)
     */
    public void deleteUser(Long id) {
        String url = "http://service-b/api/users/" + id;
        // delete(url)
        restTemplate.delete(url);
    }

    /**
     * delete() avec URI - Suppression avec construction d'URI
     */
    public void deleteUserWithUri(Long id) {
        // Construction d'URI avec variables
        String url = "http://service-b/api/users/{id}";
        // delete(url, variables...)
        restTemplate.delete(url, id);
    }
}
