# Atelier 5 — API REST AutoLoc : tests Postman et documentation Swagger

Projet : `MoatazAchour4SSA15` (AutoLoc) — Spring Boot 4.1.1 / Java 17 / Maven
Package racine : `tn.esprit.moatazachour4ssa15` (`Domain`, `Repositories`, `Services`, `Services.Impls`, `Web.Controller`, `Exception`)

**URL de base** : `http://localhost:8081/api` — le préfixe `/api` vient de `server.servlet.context-path=/api` et le port de `server.port=8081`.
Swagger UI : `http://localhost:8081/api/swagger-ui.html` — OpenAPI JSON : `http://localhost:8081/api/v3/api-docs`
Collection Postman : `docs/postman/AutoLoc.postman_collection.json` (9 dossiers, 64 requêtes) et environnement `docs/postman/local.postman_environment.json` (`baseUrl = http://localhost:8081`).

---

## A. Endpoints

Toutes les routes sont au pluriel, sans le préfixe `/api` dans `@RequestMapping`. Chaque contrôleur dépend uniquement de l'interface `I...Service`, injectée par constructeur (`@RequiredArgsConstructor` + champ `private final`), et ne touche jamais aux repositories.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| AgenceController | GET /agences | `IAgenceService.getAll()` | 200 | — |
| AgenceController | GET /agences/{id} | `IAgenceService.getById(id)` | 200 | 404 |
| AgenceController | POST /agences | `IAgenceService.create(agence)` | 201 | 400 (nom vide) |
| AgenceController | PUT /agences/{id} | `IAgenceService.update(agence)` | 200 | 404, 400 (nom vide) |
| AgenceController | DELETE /agences/{id} | `IAgenceService.delete(id)` | 204 | 404 |
| EmployeController | GET /employes | `IEmployeeService.getAll()` | 200 | — |
| EmployeController | GET /employes/{id} | `IEmployeeService.getById(id)` | 200 | 404 |
| EmployeController | POST /employes | `IEmployeeService.create(employee)` | 201 | 400 (nom vide, agence absente) |
| EmployeController | PUT /employes/{id} | `IEmployeeService.update(employee)` | 200 | 404, 400 |
| EmployeController | DELETE /employes/{id} | `IEmployeeService.delete(id)` | 204 | 404 |
| ClientController | GET /clients | `IClientService.getAll()` | 200 | — |
| ClientController | GET /clients/{id} | `IClientService.getById(id)` | 200 | 404 |
| ClientController | POST /clients | `IClientService.create(client)` | 201 | 400 (numéro de permis vide) |
| ClientController | PUT /clients/{id} | `IClientService.update(client)` | 200 | 404, 400 |
| ClientController | DELETE /clients/{id} | `IClientService.delete(id)` | 204 | 404 |
| VehiculeController | GET /vehicules | `IVehiculeService.getAll()` | 200 | — |
| VehiculeController | GET /vehicules/{id} | `IVehiculeService.getById(id)` | 200 | 404 |
| VehiculeController | POST /vehicules | `IVehiculeService.create(vehicule)` | 201 | 400 (champ obligatoire vide, tarif négatif) |
| VehiculeController | PUT /vehicules/{id} | `IVehiculeService.update(vehicule)` | 200 | 404, 400 |
| VehiculeController | DELETE /vehicules/{id} | `IVehiculeService.delete(id)` | 204 | 404 |
| EquipementController | GET /equipements | `IEquipementService.getAll()` | 200 | — |
| EquipementController | GET /equipements/{id} | `IEquipementService.getById(id)` | 200 | 404 |
| EquipementController | POST /equipements | `IEquipementService.create(equipement)` | 201 | 400 (libellé vide) |
| EquipementController | PUT /equipements/{id} | `IEquipementService.update(equipement)` | 200 | 404, 400 |
| EquipementController | DELETE /equipements/{id} | `IEquipementService.delete(id)` | 204 | 404 |
| ReservationController | GET /reservations | `IReservationService.getAll()` | 200 | — |
| ReservationController | GET /reservations/{id} | `IReservationService.getById(id)` | 200 | 404 |
| ReservationController | POST /reservations | `IReservationService.create(reservation)` | 201 | 400 (client/véhicule absent, date de fin antérieure) |
| ReservationController | PUT /reservations/{id} | `IReservationService.update(reservation)` | 200 | 404, 400 |
| ReservationController | DELETE /reservations/{id} | `IReservationService.delete(id)` | 204 | 404 |
| ContratController | GET /contrats | `IContratService.getAll()` | 200 | — |
| ContratController | GET /contrats/{id} | `IContratService.getById(id)` | 200 | 404 |
| ContratController | POST /contrats | `IContratService.create(contrat)` | 201 | 400 (identifiant fourni, montant nul ou négatif) |
| ContratController | PUT /contrats/{id} | `IContratService.update(contrat)` | 200 | 404, 400 |
| ContratController | DELETE /contrats/{id} | `IContratService.delete(id)` | 204 | 404 |
| PaiementController | GET /paiements | `IPaiementService.getAll()` | 200 | — |
| PaiementController | GET /paiements/{id} | `IPaiementService.getById(id)` | 200 | 404 |
| PaiementController | POST /paiements | — (non exposé) | — | **405 Method Not Allowed** |
| MaintenanceController | GET /maintenances | `IMaintenanceService.getAll()` | 200 | — |
| MaintenanceController | GET /maintenances/{id} | `IMaintenanceService.getById(id)` | 200 | 404 |
| MaintenanceController | POST /maintenances | `IMaintenanceService.create(maintenance)` | 201 | 400 (véhicule absent, date de fin antérieure) |
| MaintenanceController | PUT /maintenances/{id} | `IMaintenanceService.update(maintenance)` | 200 | 404, 400 |
| MaintenanceController | DELETE /maintenances/{id} | `IMaintenanceService.delete(id)` | 204 | 404 |

### Corps JSON attendus (noms exacts du modèle)

Les identifiants portent le nom de l'entité : `idAgence`, `idEmploye`, `idClient`, `idVehicule`, `idEquipement`, `idReservation`, `idContrat`, `idPaiement`, `idMaintenance`.

```json
POST /api/agences
{ "nom": "AutoLoc Tunis", "ville": "Tunis", "adresse": "12 rue du Lac", "telephone": "71234567" }

POST /api/employes            // agence en corps imbriqué
{ "nom": "Ben Ali", "prenom": "Sami", "role": "AGENT", "agence": { "idAgence": 1 } }

POST /api/clients
{ "nom": "Trabelsi", "prenom": "Nour", "email": "nour@mail.tn", "telephone": "20123456",
  "numPermis": "TUN-2026-001", "dateInscription": "2026-11-02" }

POST /api/vehicules
{ "immatriculation": "TUN-1234", "marque": "Renault", "modele": "Clio", "categorie": "CITADINE",
  "tarifJournalier": 85.00, "statut": "DISPONIBLE", "agence": { "idAgence": 1 } }

POST /api/equipements
{ "libelle": "GPS" }

POST /api/reservations        // le champ véhicule de Reservation s'appelle "vehicle"
{ "dateDebut": "2026-11-05", "dateFin": "2026-11-09", "statut": "EN_ATTENTE",
  "client": { "idClient": 1 }, "vehicle": { "idVehicule": 1 } }

POST /api/maintenances
{ "dateDebut": "2026-11-10", "dateFin": "2026-11-12", "description": "Vidange",
  "vehicule": { "idVehicule": 1 } }

POST /api/contrats            // cascade vers les paiements
{ "dateSignature": "2026-11-02", "montantTotal": 480.00, "valide": true,
  "paiements": [
    { "montant": 150.00, "datePaiement": "2026-11-02", "modePaiement": "CARTE" },
    { "montant": 330.00, "datePaiement": "2026-11-06", "modePaiement": "VIREMENT" }
  ] }
```

### Corps d'erreur (GlobalExceptionHandler)

`ResourceNotFoundException` → **404**, `IllegalArgumentException` → **400** et un corps JSON illisible (`HttpMessageNotReadableException`) → **400**, toujours avec le même corps JSON :

```json
{ "statut": 404, "message": "Contrat introuvable avec l'identifiant 9999", "horodatage": "2026-12-01T14:32:11.482" }
```

---

## B. Annotations Jackson

| Association | Annotation retenue | Justification |
|---|---|---|
| `Contrat.paiements` | `@JsonManagedReference("contrat-paiements")` | Composition réelle d'AutoLoc : les paiements sont créés dans le JSON du contrat (`cascade = CascadeType.ALL`, `orphanRemoval = true`). La paire managée sérialise la liste. |
| `Paiement.contrat` | `@JsonBackReference("contrat-paiements")` | Même nom que la référence managée : le parent n'est pas réécrit dans le paiement, donc pas de récursion `Contrat → Paiement → Contrat`. La propriété reste **désérialisable** (un paiement peut désigner son contrat). |
| `Agence.vehicules`, `Agence.employees` | `@JsonIgnore` | Côté inverse de `@ManyToOne` sans cascade : inutile dans la réponse d'une agence, et la collection `LAZY` provoquerait une `LazyInitializationException` (ou une boucle `Agence → Vehicule → Agence`). L'agence reste exposée dans le véhicule / l'employé par le côté propriétaire. |
| `Client.reservations` | `@JsonIgnore` | Inverse `@OneToMany` non géré par le POST client ; évite la boucle `Client → Reservation → Client`. **`Reservation.client` (côté propriétaire) n'est pas ignoré**, sinon un POST créerait une réservation sans client. |
| `Vehicule.reservations` | `@JsonIgnore` | Même raison ; le véhicule reste visible depuis la réservation (`Reservation.vehicle`). |
| `Equipement.vehicules` | `@JsonIgnore` | Côté inverse du `@ManyToMany` ; `Vehicule.equipements` porte la relation et reste sérialisé (fetch `EAGER` pour éviter le proxy non initialisé). |
| `Contrat.reservation` | `@JsonIgnore` | Inverse du `@OneToOne` ; sans elle, `Contrat → Reservation → Contrat` boucle à l'infini. La réservation expose déjà son contrat (`Reservation.contrat`). |

### `@JsonBackReference` vs `@JsonIgnore`

* `@JsonBackReference` : **moitié d'une paire** avec `@JsonManagedReference`. La propriété est omise à la **sérialisation** (la boucle est coupée par Jackson, qui "remonte" au parent), mais elle reste **lue** à la désérialisation. On l'utilise quand l'enfant doit pouvoir désigner son parent dans un corps de requête, comme `Paiement.contrat`.
* `@JsonIgnore` : supprime la propriété des **deux** sens (lecture et écriture). On l'utilise uniquement pour les collections inverses qu'on ne veut ni exposer ni renseigner, comme `Agence.vehicules` ou `Client.reservations`. Appliqué par erreur à `Reservation.client`, il ferait perdre le client au POST.

---

## C. Postman et Swagger

| Outil | Apport | Exemple concret de l'atelier |
|---|---|---|
| Postman | **Tester** : envoyer une requête réelle, lire le statut et le corps, rejouer, enchaîner des scénarios et des assertions. | Le POST `/api/contrats` avec `paiements` a d'abord renvoyé 500 (colonne du contrat nulle) : la requête Postman a mis en évidence que `ContratService.create()` devait faire `paiement.setContrat(contrat)` avant `save` (cascade PERSIST). Le dossier « Contrats » rejoue ensuite GET `/api/paiements` pour vérifier que les deux paiements ont bien été créés par cascade, puis DELETE du contrat et GET `/api/paiements/{id}` pour constater le 404 (cascade REMOVE). |
| Swagger UI | **Documenter et explorer** : la spécification OpenAPI est générée à partir des contrôleurs, elle reste synchronisée avec le code ; on peut exécuter une requête (« Try it out ») et lire les schémas. | « Try it out » sur GET `/api/contrats/9999` montre le 404 documenté et renvoie le corps d'erreur JSON ; la section **Schemas** affiche `Contrat` avec `paiements` (référence managée) et sans `reservation` (`@JsonIgnore`), ce qui documente le choix de sérialisation sans écrire de doc à la main. |

Ils sont complémentaires : Postman valide le **comportement** (codes, corps, cas d'erreur, enchaînements), Swagger décrit le **contrat** de l'API et sert de documentation vivante. Postman ne documente rien pour les autres consommateurs ; Swagger ne remplace pas une campagne de tests.

---

## D. Anomalies SonarQube (for IDE)

| Règle | Explication | Correction |
|---|---|---|
| `java:S1128` — Unused import | `ContratService` importait `IClientRepository` sans jamais l'utiliser (reliquat d'un copier-coller de service). Un import mort brouille les dépendances réelles de la classe. | Import supprimé ; seule `IContratRepository` reste importée. |
| `java:S1104` — Fields should be private | `EmployeeService.employeeRepository` était déclaré `final` sans `private` (visibilité package), contrairement aux huit autres services. | Champ rendu `private final`, identique aux autres `...ServiceImpl`. |
| `java:S1452` / couplage — entité JPA exposée dans la signature du contrôleur | Les contrôleurs retournent `Contrat`, `Paiement`, ... directement : l'API est couplée au schéma de la base et expose des champs internes (`id`, clés étrangères, `hibernateLazyInitializer`), et permet le *over-posting* (le client peut envoyer un identifiant). | Anomalie **assumée et provisoire** dans cet atelier (section 1.3 du support) ; elle disparaît au Chapitre 10 avec le package `web.dto` (DTO + validation). |
| Bonne pratique vérifiée — injection par attribut (`java:S6813`) | Aucune injection par champ `@Autowired` : les neuf contrôleurs et les neuf services utilisent un constructeur (`@RequiredArgsConstructor` sur des champs `private final`). | Aucune correction nécessaire ; c'est le point contrôlé à l'étape 12. |

---

## E. Questions de compréhension

**1. Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur à appeler ?**
Le `DispatcherServlet` (front controller de Spring MVC) reçoit toutes les requêtes HTTP. Il consulte les `HandlerMapping` — en pratique `RequestMappingHandlerMapping`, qui a indexé au démarrage les annotations `@RequestMapping` / `@GetMapping` / `@PostMapping` / ... de tous les beans `@RestController` — et choisit le couple (contrôleur, méthode) dont le motif d'URL et le verbe HTTP correspondent à la requête (`/api/contrats/{id}` + GET, le préfixe `/api` étant retiré par le context-path). Un `HandlerAdapter` invoque ensuite la méthode en liant `@PathVariable`, `@RequestParam` et `@RequestBody`, puis le `HttpMessageConverter` Jackson écrit la valeur de retour en JSON dans la réponse.

**2. Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de `ContratServiceImpl` ?**
Parce que la couche web ne doit connaître que le **contrat** de la couche métier : dépendre de l'interface respecte l'inversion de dépendance, garde les contrôleurs minces et interchangeables (autre implémentation, décorateur, mock dans un test) et empêche toute logique d'accès aux données dans le contrôleur. Dépendre de `ContratServiceImpl` lierait le web à une implémentation concrète ; dépendre du repository supprimerait la couche service (plus de règles métier ni de `ResourceNotFoundException`, et un couplage direct API/base — critère d'évaluation de l'atelier).

**3. Pourquoi un POST renvoie-t-il 201 et un DELETE 204 ? Pourquoi une ressource absente donne-t-elle 404 et non 500 ?**
201 Created signifie qu'une **nouvelle ressource** a été créée (elle est renvoyée dans le corps avec son identifiant généré) : c'est `@ResponseStatus(HttpStatus.CREATED)`. 204 No Content signifie que l'opération a réussi mais qu'il n'y a **rien à renvoyer** (la ressource n'existe plus) : `@ResponseStatus(HttpStatus.NO_CONTENT)`. Une ressource absente est une **erreur du client** (l'URL désigne quelque chose qui n'existe pas) : `ResourceNotFoundException` est traduite en 404 par le `GlobalExceptionHandler`. Un 500 signalerait une défaillance du serveur, ce qui n'est pas le cas : l'application a parfaitement traité la requête, elle répond simplement « introuvable ».

**4. Pourquoi `PaiementController` n'expose-t-il que des GET ? Quelle réponse reçoit un POST `/api/paiements` ?**
Parce que le paiement est en **lecture seule** : il n'existe que comme partie d'un contrat (composition `Contrat → Paiement`, `cascade = ALL`). Il est créé, modifié et supprimé à travers le contrat, ce qui garantit qu'un paiement a toujours un contrat et que les montants restent cohérents avec le contrat. Exposer un POST permettrait de créer des paiements orphelins. `POST /api/paiements` ne correspond à aucun handler : Spring MVC renvoie **405 Method Not Allowed** (et non 404, car la ressource `/paiements` existe bien).

**5. Quels risques présente l'exposition directe des entités JPA ? Pourquoi `Contrat.paiements` utilise-t-il `@JsonManagedReference` alors que `Agence.vehicules` utilise `@JsonIgnore` ?**
Risques : couplage fort entre l'API et le schéma de la base (toute migration casse les clients), fuite de champs internes (clés étrangères, `hibernateLazyInitializer`), *over-posting* (le client peut fixer un identifiant ou une relation), JSON lourd ou boucles de sérialisation, et impossibilité de valider proprement les entrées. `Contrat.paiements` est une **composition gérée** : les paiements sont créés dans le corps du contrat et renvoyés avec lui, donc la paire `@JsonManagedReference`/`@JsonBackReference` sérialise la liste tout en coupant la boucle. `Agence.vehicules` est l'**inverse** d'un `@ManyToOne` sans cascade : rien ne se crée à travers l'agence, la liste n'a pas à figurer dans la réponse (et elle est `LAZY`), donc `@JsonIgnore` suffit et évite la boucle comme le proxy non initialisé. Les deux palliatifs disparaîtront avec les DTO.

---

## Écarts assumés par rapport au support

| Support | Projet | Raison |
|---|---|---|
| Port 8080 | **8081** (`server.port=8081`) | Réglage déjà présent dans `application.properties` ; le port est indépendant du context-path `/api`. |
| Package `tn.esprit.autoloc` | `tn.esprit.moatazachour4ssa15` | Package du projet existant. |
| `getIdContrat()` / `"idContrat"` | `getIdContrat()` / `"idContrat"`, `getIdVehicule()` / `"idVehicule"`, etc. | Les entités nomment déjà leurs identifiants `id<Entité>`. |
| `Reservation` : `"vehicule": {"id": 1}` | `"vehicle": {"idVehicule": 1}` | Le champ de l'entité existante s'appelle `vehicle` (nom conservé, non refactorisé). |
| `Equipement` : « libellé vide ou quantité négative » | Seul le libellé est validé | L'entité `Equipement` du modèle AutoLoc ne porte pas de quantité (seulement `libelle` et la liste des véhicules). |
| `Maintenance` : « coût négatif » | Validation de la date de fin et du véhicule | L'entité `Maintenance` ne porte pas de coût (`dateDebut`, `dateFin`, `description`, `vehicule`). |
| Spring Boot 3.x / SpringDoc 2.8.x | **Spring Boot 4.1.1 / SpringDoc 3.1.0** | Version imposée par le `pom.xml` existant (Spring Boot 4 → SpringDoc 3.0.x+, conformément à l'étape 8). |
| Deserialisation Jackson 2 | `spring.jackson.deserialization.fail-on-null-for-primitives=false` | Spring Boot 4 embarque **Jackson 3**, qui refuse par défaut un attribut primitif absent du corps JSON (`boolean valide` d'un PUT partiel, `long idVehicule` d'un POST). Sans ce réglage, `POST /api/vehicules` et `PUT /api/contrats/{id}` répondaient 400 alors que le corps était valide. Palliatif, comme `fail-on-empty-beans`, en attendant les DTO. |
