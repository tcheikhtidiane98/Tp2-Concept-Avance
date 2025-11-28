# Guide d'Utilisation - Bibliothèque JSON Serializer/Deserializer

## 📖 Table des Matières

1. [Installation et Compilation](#installation-et-compilation)
2. [Utilisation Basique](#utilisation-basique)
3. [Utilisation Avancée](#utilisation-avancée)
4. [Annotations](#annotations)
5. [Exemples Complets](#exemples-complets)
6. [Gestion des Erreurs](#gestion-des-erreurs)
7. [Bonnes Pratiques](#bonnes-pratiques)

---

## Installation et Compilation

### Prérequis
- Java 8 ou supérieur
- Système avec bash (Linux/Mac) ou adaptez les scripts pour Windows

### Compilation rapide

```bash
# Option 1: Utiliser le script de compilation
./compile.sh

# Option 2: Compilation manuelle
cd /app/src
javac com/company/jsonlib/annotations/*.java \
      com/company/jsonlib/fields/*.java \
      com/company/jsonlib/instrospectors/*.java \
      com/company/jsonlib/*.java \
      com/company/test/*.java
```

### Exécution des tests

```bash
# Option 1: Utiliser le script
./run_tests.sh

# Option 2: Exécution manuelle
cd /app/src
java com.company.test.MainClass
```

---

## Utilisation Basique

### 1. Créer un JsonTool

```java
import com.company.jsonlib.JsonTool;

public class MonApp {
    public static void main(String[] args) {
        JsonTool jsonTool = new JsonTool();
    }
}
```

### 2. Créer un DTO Simple

```java
package com.company.monapp;

public class PersonneDTO {
    private String nom;
    private int age;
    
    // Constructeur par défaut OBLIGATOIRE pour la désérialisation
    public PersonneDTO() {}
    
    public PersonneDTO(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
    // Getters et Setters OBLIGATOIRES
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
```

### 3. Sérialiser un objet

```java
PersonneDTO personne = new PersonneDTO("Alice", 25);
String json = jsonTool.toJson(personne);
System.out.println(json);
// Affiche: {"nom":"Alice","age":25}
```

### 4. Désérialiser un JSON

```java
String json = "{\"nom\":\"Bob\",\"age\":30}";
PersonneDTO personne = jsonTool.toDTO(json, PersonneDTO.class);
System.out.println(personne.getNom());  // Affiche: Bob
System.out.println(personne.getAge());  // Affiche: 30
```

---

## Utilisation Avancée

### Objets Imbriqués

```java
public class AdresseDTO {
    private String rue;
    private String ville;
    
    public AdresseDTO() {}
    // ... constructeur, getters, setters
}

public class PersonneDTO {
    private String nom;
    private AdresseDTO adresse;  // Objet imbriqué
    
    public PersonneDTO() {}
    // ... constructeur, getters, setters
}

// Utilisation
AdresseDTO adresse = new AdresseDTO("123 Rue Main", "Montréal");
PersonneDTO personne = new PersonneDTO("Alice", adresse);

String json = jsonTool.toJson(personne);
// {"nom":"Alice","adresse":{"rue":"123 Rue Main","ville":"Montréal"}}

PersonneDTO deserializedPersonne = jsonTool.toDTO(json, PersonneDTO.class);
```

### Collections (List)

```java
import java.util.ArrayList;
import java.util.List;

public class EtudiantDTO {
    private String nom;
    private List<CoursDTO> cours;
    
    public EtudiantDTO() {
        this.cours = new ArrayList<>();  // Initialiser la liste
    }
    
    // ... getters, setters
    
    public void ajouterCours(CoursDTO cours) {
        this.cours.add(cours);
    }
}

// Utilisation
EtudiantDTO etudiant = new EtudiantDTO();
etudiant.setNom("Marie");
etudiant.ajouterCours(new CoursDTO("Math", 101));
etudiant.ajouterCours(new CoursDTO("Info", 102));

String json = jsonTool.toJson(etudiant);
// {"nom":"Marie","cours":[{"matiere":"Math","code":101},{"matiere":"Info","code":102}]}
```

### Arrays (Tableaux)

```java
public class ClasseDTO {
    private String nom;
    private EtudiantDTO[] etudiants;
    
    public ClasseDTO() {}
    
    public ClasseDTO(String nom, EtudiantDTO[] etudiants) {
        this.nom = nom;
        this.etudiants = etudiants;
    }
    
    // ... getters, setters
}

// Utilisation
EtudiantDTO[] etudiants = new EtudiantDTO[2];
etudiants[0] = new EtudiantDTO("Alice");
etudiants[1] = new EtudiantDTO("Bob");

ClasseDTO classe = new ClasseDTO("INF1035", etudiants);
String json = jsonTool.toJson(classe);
```

---

## Annotations

### @FieldName - Renommer un champ

Utilisez cette annotation pour donner un nom différent au champ dans le JSON.

```java
import com.company.jsonlib.annotations.FieldName;

public class PersonneDTO {
    private int id;
    
    @FieldName(override = "prenom")
    private String firstName;
    
    @FieldName(override = "nom_famille")
    private String lastName;
    
    public PersonneDTO() {}
    // ... getters, setters
}

// Utilisation
PersonneDTO p = new PersonneDTO(1, "Jean", "Dupont");
String json = jsonTool.toJson(p);
// {"id":1,"prenom":"Jean","nom_famille":"Dupont"}

// La désérialisation cherchera "prenom" et non "firstName"
String json2 = "{\"id\":2,\"prenom\":\"Marie\",\"nom_famille\":\"Martin\"}";
PersonneDTO p2 = jsonTool.toDTO(json2, PersonneDTO.class);
System.out.println(p2.getFirstName());  // Affiche: Marie
```

### @Ignore - Ignorer un champ

Utilisez cette annotation pour exclure un champ de la sérialisation/désérialisation.

```java
import com.company.jsonlib.annotations.Ignore;

public class UserDTO {
    private String username;
    private String email;
    
    @Ignore
    private String password;  // Ne sera jamais sérialisé/désérialisé
    
    @Ignore
    private String temporaryToken;  // Ignoré aussi
    
    public UserDTO() {}
    // ... getters, setters
}

// Utilisation
UserDTO user = new UserDTO("alice", "alice@example.com", "secret123");
String json = jsonTool.toJson(user);
// {"username":"alice","email":"alice@example.com"}
// Le password n'apparaît PAS dans le JSON
```

---

## Exemples Complets

### Exemple 1: Système de Cours

```java
// Cours.java
public class CoursDTO {
    private String code;
    private String nom;
    private int credits;
    
    public CoursDTO() {}
    
    public CoursDTO(String code, String nom, int credits) {
        this.code = code;
        this.nom = nom;
        this.credits = credits;
    }
    
    // getters, setters...
}

// Etudiant.java
import java.util.ArrayList;
import java.util.List;
import com.company.jsonlib.annotations.FieldName;

public class EtudiantDTO {
    private int matricule;
    
    @FieldName(override = "prenom")
    private String firstName;
    
    @FieldName(override = "nom")
    private String lastName;
    
    private List<CoursDTO> inscriptions;
    
    public EtudiantDTO() {
        this.inscriptions = new ArrayList<>();
    }
    
    // getters, setters...
}

// Main.java
public class Main {
    public static void main(String[] args) {
        JsonTool jsonTool = new JsonTool();
        
        // Créer un étudiant avec des cours
        EtudiantDTO etudiant = new EtudiantDTO();
        etudiant.setMatricule(12345);
        etudiant.setFirstName("Marie");
        etudiant.setLastName("Tremblay");
        
        etudiant.getInscriptions().add(new CoursDTO("INF1035", "POO", 3));
        etudiant.getInscriptions().add(new CoursDTO("MAT1000", "Calcul", 4));
        
        // Sérialiser
        String json = jsonTool.toJson(etudiant);
        System.out.println("JSON généré:");
        System.out.println(json);
        
        // Désérialiser
        EtudiantDTO etudiant2 = jsonTool.toDTO(json, EtudiantDTO.class);
        System.out.println("\nDésérialisé:");
        System.out.println("Nom: " + etudiant2.getFirstName() + " " + etudiant2.getLastName());
        System.out.println("Nombre de cours: " + etudiant2.getInscriptions().size());
    }
}
```

### Exemple 2: API REST (Simulation)

```java
public class ApiResponse {
    private int status;
    private String message;
    private Object data;
    
    public ApiResponse() {}
    
    public ApiResponse(int status, String message, Object data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }
    
    // getters, setters...
}

public class Main {
    public static void main(String[] args) {
        JsonTool jsonTool = new JsonTool();
        
        // Créer une réponse d'API
        CoursDTO cours = new CoursDTO("INF1035", "POO", 3);
        ApiResponse response = new ApiResponse(200, "Success", cours);
        
        String json = jsonTool.toJson(response);
        System.out.println(json);
        // {"status":200,"message":"Success","data":{"code":"INF1035","nom":"POO","credits":3}}
    }
}
```

---

## Gestion des Erreurs

### Valeurs null

```java
// Sérialisation avec null
PersonneDTO personne = new PersonneDTO(null, 25);
String json = jsonTool.toJson(personne);
// {"nom":null,"age":25}

// Désérialisation avec null
String json2 = "{\"nom\":null,\"age\":30}";
PersonneDTO p2 = jsonTool.toDTO(json2, PersonneDTO.class);
// p2.getNom() retournera null
```

### Collections vides

```java
EtudiantDTO etudiant = new EtudiantDTO();
etudiant.setNom("Alice");
// inscriptions est une liste vide

String json = jsonTool.toJson(etudiant);
// {"nom":"Alice","inscriptions":[]}
```

### Constructeur par défaut manquant

```java
// ❌ ERREUR - Pas de constructeur par défaut
public class MauvaiseClasse {
    private String nom;
    
    // Seulement un constructeur avec paramètres
    public MauvaiseClasse(String nom) {
        this.nom = nom;
    }
}

// ✅ CORRECT - Ajouter un constructeur par défaut
public class BonneClasse {
    private String nom;
    
    public BonneClasse() {}  // Constructeur par défaut
    
    public BonneClasse(String nom) {
        this.nom = nom;
    }
}
```

---

## Bonnes Pratiques

### 1. Toujours créer un constructeur par défaut

```java
public class MonDTO {
    public MonDTO() {}  // ✅ Obligatoire pour la désérialisation
}
```

### 2. Initialiser les collections dans le constructeur

```java
public class EtudiantDTO {
    private List<CoursDTO> cours;
    
    public EtudiantDTO() {
        this.cours = new ArrayList<>();  // ✅ Bonne pratique
    }
}
```

### 3. Utiliser @FieldName pour des noms JSON clairs

```java
// ✅ Bon - Noms clairs en français dans le JSON
@FieldName(override = "prenom")
private String firstName;

// au lieu de "firstName" dans le JSON, on aura "prenom"
```

### 4. Utiliser @Ignore pour les données sensibles

```java
public class UserDTO {
    private String username;
    
    @Ignore
    private String password;  // ✅ Jamais sérialisé
}
```

### 5. Réutiliser la même instance de JsonTool

```java
// ✅ BON - Réutiliser pour profiter du cache
JsonTool jsonTool = new JsonTool();
jsonTool.toJson(obj1);
jsonTool.toJson(obj2);  // Utilise le cache

// ❌ MAUVAIS - Créer une nouvelle instance à chaque fois
new JsonTool().toJson(obj1);
new JsonTool().toJson(obj2);  // Pas de cache
```

### 6. Vider le cache si nécessaire

```java
JsonTool jsonTool = new JsonTool();

// Utiliser pendant longtemps...
for (int i = 0; i < 1000; i++) {
    jsonTool.toJson(monObjet);
}

// Vider le cache périodiquement
if (jsonTool.getCacheSize() > 100) {
    jsonTool.clearCache();
}
```

### 7. Tester la sérialisation/désérialisation

```java
// ✅ Toujours tester le cycle complet
MonDTO original = new MonDTO("valeur");
String json = jsonTool.toJson(original);
MonDTO copie = jsonTool.toDTO(json, MonDTO.class);

// Vérifier que les valeurs sont identiques
assert original.getValeur().equals(copie.getValeur());
```

---

## Limitations et Notes

### Limitations actuelles

1. **Types non supportés:**
   - Date, LocalDateTime (peuvent être ajoutés facilement)
   - Map<K,V> (non implémenté)
   - Types génériques complexes

2. **JSON:**
   - Parsing simple (peut ne pas gérer tous les cas edge)
   - Pas de validation JSON stricte

3. **Performance:**
   - Plus lent que Gson/Jackson (mais acceptable pour l'apprentissage)

### Quand utiliser cette bibliothèque

✅ **OUI:**
- Projets académiques
- Apprentissage de la POO
- Petits projets personnels
- Prototypes

❌ **NON:**
- Applications en production
- APIs REST haute performance
- Traitement de gros volumes de données

---

## Support et Contribution

Pour toute question ou problème:
1. Consultez le README.md
2. Regardez les exemples dans MainClass.java
3. Consultez le DIAGRAMME_CLASSES.md

Projet académique - INF1035 UQTR
