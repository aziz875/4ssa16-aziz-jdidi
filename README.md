# AutoLoc API — Atelier Vehicule

## Réponses aux questions de l'atelier

### Question 1

Le DTO de requête ne contient ni l'identifiant ni le statut, car l'identifiant est généré par la base de données et le statut initial est défini par l'application à `DISPONIBLE`. Le client ne peut donc pas choisir ces valeurs lors de la création. Le DTO de réponse les expose pour que le client connaisse l'identité et l'état du véhicule créé ou consulté.

### Question 2

La conversion doit être faite dans une méthode du service annotée `@Transactional`, car elle accède aux associations du véhicule, notamment l'agence et les équipements, qui peuvent être chargées de façon différée par JPA. La transaction garde la session de persistance ouverte pendant le mapping et évite une `LazyInitializationException`. Le service conserve également la responsabilité de la logique métier et de la conversion entre entités et DTOs.

### Question 3

Les contraintes sont placées sur le DTO de requête parce qu'elles décrivent les données que l'API accepte à l'entrée. Elles permettent de rejeter les valeurs invalides avant l'appel au service, sans imposer les mêmes règles à toutes les utilisations internes de l'entité. Le DTO sépare ainsi le contrat de l'API du modèle de persistance.
