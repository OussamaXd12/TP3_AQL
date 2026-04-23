# Task manager  

Application for managing tasks for a team or a small company  
  
## Features:
Most features require logging in   
Not authorized users have access to the welcome screen and login or registration panel
	
**Admin (manager) can:**
-	Create task and assign task to any user
-	View list of all users with possibility to delete user
-	View list of all tasks with editing or deleting task
-	Switch task as completed/uncompleted
	
**Common user (employee) can:**
-	Create task only for himself
-	View list of all users with no action allowed
-	View list of all tasks but edit or delete only tasks for which he is responsible 
-	Switch owned task as completed/uncompleted
	
**Every authorized user can:** 
-	View his own profile


## Built With
* Spring Boot
* Spring Security
* H2 database
* Maven 
* Thymeleaf
* Bootstrap
* jQuery

## Test users
Paste email and password into the login form or click one of demo buttons under the login form to quickly insert them:  

`manager@mail.com`  password: `112233`  
`ann@mail.com`  password: `112233`  
`mark@mail.com`  password: `112233`
# Task Manager - Tests d'intégration avec Testcontainers

## 1. Analyse des tests existants

### Tests trouvés dans le projet:
- `TaskManagerApplicationTests.java` → Context loading uniquement
- `TaskServiceImplTest.java` → Utilise Mockito
- `TaskControllerTest.java` → Utilise MockMvc
- `RoleServiceImplTest.java` → Utilise Mockito
- `UserServiceImplTest.java` → Utilise Mockito

### Approches utilisées:
- **Mockito** → simulation des dépendances
- **MockMvc** → simulation des requêtes HTTP
- **H2** → base de données en mémoire

### Limitations des tests existants:
- Ne testent pas la vraie base de données MySQL
- Les mocks peuvent masquer des bugs réels
- Moins fiables en environnement de production
- Couverture limitée des scénarios réels

---

## 2. Tests réécrits avec Testcontainers

### Nouveaux tests créés:
- `TaskServiceIntegrationTest.java`

### Scénarios testés:
1. **testCreateTask()** → Créer une tâche
2. **testGetTasksByOwner()** → Récupérer les tâches par utilisateur
3. **testDeleteTask()** → Supprimer une tâche
4. **testUpdateTask()** → Mettre à jour une tâche *(nouveau scénario ajouté)*

---

## 3. Comparaison

| Critère | Tests existants | Tests Testcontainers |
|---|---|---|
| **Base de données** | Mock/H2 | MySQL réelle |
| **Fiabilité** | Moyenne | Haute |
| **Vitesse** | Rapide | Plus lent |
| **Isolation** | Partielle | Complète |
| **Maintenabilité** | Facile | Moyenne |
| **Couverture** | Limitée | Complète |

---

## 4. Avantages de Testcontainers
- Teste avec une vraie base de données MySQL
- Environnement isolé et reproductible
- Démarrage/arrêt automatique des conteneurs
- Plus proche de l'environnement de production

## 5. Inconvénients de Testcontainers
- Plus lent que les mocks
- Nécessite Docker installé
- Consomme plus de ressources système

---

## 6. Technologies utilisées
- Java 8
- Spring Boot
- MySQL
- Docker
- Testcontainers 1.18.3
- JUnit 5


  
## Inspiration
https://github.com/sambaf/NHSystem  
https://github.com/springframeworkguru/springbootwebapp  
https://github.com/gustavoponce7/spring-login 
