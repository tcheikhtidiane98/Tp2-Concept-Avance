# Bibliothèque JSON Serializer/Deserializer - Java

## 📋 Description

Bibliothèque Java orientée objet pour la **sérialisation** et **désérialisation** d'objets Java en format JSON, développée **sans utiliser de bibliothèques JSON externes** (Gson, Jackson, etc.).

## 🎯 Objectifs

- Convertir des objets Java (DTOs) en chaînes JSON
- Convertir des chaînes JSON en objets Java
- Support des annotations pour personnaliser la sérialisation
- Système de cache pour optimiser les performances
- Approche 100% orientée objet

## 🏗️ Architecture

### Structure du projet

```
/app/src/com/company/
├── jsonlib/
│   ├── annotations/
│   │   ├── FieldName.java      # Annotation pour renommer les champs
│   │   └── Ignore.java          # Annotation pour ignorer les champs
│   ├── fields/
│   │   ├── FieldInfo.java       # Classe abstraite de base
│   │   ├── SimpleTypeFieldInfo.java    # Gestion des types primitifs et String
│   │   ├── ObjectTypeFieldInfo.java    # Gestion des objets complexes
│   │   └── CollectionTypeFieldInfo.java # Gestion des collections et arrays
│   ├── instrospectors/
│   │   ├── Introspector.java            # Classe parent
│   │   ├── SerialisationIntrospector.java   # Sérialisation
│   │   └── DesrialisationIntrospector.java  # Désérialisation
│   └── JsonTool.java            # Classe façade principale
└── test/
    ├── CoursDTO.java            # DTO exemple simple
    ├── StudentDTO.java          # DTO avec List et annotations
    ├── ProgramDTO.java          # DTO avec Array et annotations
    └── MainClass.java           # Classe de démonstration
```

## 🚀 Utilisation

### 1. Création d'un objet JsonTool

```java
JsonTool jsonTool = new JsonTool();
```

### 2. Sérialisation (Objet → JSON)

```java
CoursDTO cours = new CoursDTO("INF1035", "POO", "Cours de programmation", 30);
String json = jsonTool.toJson(cours);
// Résultat: {"code":"INF1035","name":"POO","description":"Cours de programmation","maxStudents":30}
```

### 3. Désérialisation (JSON → Objet)

```java
String json = "{\"code\":\"INF1035\",\"name\":\"POO\",\"description\":\"Cours de programmation\",\"maxStudents\":30}";
CoursDTO cours = jsonTool.toDTO(json, CoursDTO.class);
```

## 🏷️ Annotations

### @FieldName

Permet de renommer un champ lors de la sérialisation/désérialisation.

```java
public class StudentDTO {
    @FieldName(override = "prenom")
    private String firstName;
    
    @FieldName(override = "nom")
    private String lastName;
}

// JSON généré: {"prenom":"Jean","nom":"Dupont",...}
```

### @Ignore

Permet d'exclure un champ de la sérialisation/désérialisation.

```java
public class UserDTO {
    private String username;
    
    @Ignore
    private String password;  // Ne sera pas sérialisé
}
```

## 📦 Types supportés

### Types simples
- Primitifs: `int`, `double`, `boolean`, `long`, `float`, `byte`, `short`
- Wrappers: `Integer`, `Double`, `Boolean`, `Long`, `Float`, `Byte`, `Short`
- `String`

### Types complexes
- **Objets imbriqués**: DTOs contenant d'autres DTOs
- **Collections**: `List<T>`, `Set<T>`, etc.
- **Arrays**: `T[]`

### Exemple complet

```java
// DTO avec tous les types
public class StudentDTO {
    private int id;                          // Type primitif
    
    @FieldName(override = "prenom")
    private String firstName;                 // String avec annotation
    
    private List<CoursDTO> inscriptions;      // Collection d'objets
}
```

## 🔧 Compilation et Exécution

### Compiler le projet

```bash
cd /app/src
javac com/company/jsonlib/annotations/*.java \
      com/company/jsonlib/fields/*.java \
      com/company/jsonlib/instrospectors/*.java \
      com/company/jsonlib/*.java \
      com/company/test/*.java
```

### Exécuter les tests

```bash
cd /app/src
java com.company.test.MainClass
```

## ✅ Tests

Le projet inclut 5 tests complets dans `MainClass.java`:

1. **TEST 1**: Sérialisation/Désérialisation d'un objet simple (CoursDTO)
2. **TEST 2**: Sérialisation/Désérialisation avec @FieldName (StudentDTO)
3. **TEST 3**: Sérialisation/Désérialisation avec List<CoursDTO>
4. **TEST 4**: Sérialisation/Désérialisation avec Array (ProgramDTO)
5. **TEST 5**: Test du système de cache

### Résultats des tests

```
✓ Tous les types simples (int, String, boolean)
✓ Objets imbriqués
✓ Collections (List)
✓ Arrays
✓ Annotations @FieldName
✓ Annotation @Ignore
✓ Système de cache
```

## 🎨 Fonctionnalités avancées

### Système de Cache

La classe `JsonTool` utilise un système de cache pour éviter d'analyser le même type plusieurs fois:

```java
JsonTool jsonTool = new JsonTool();

// Premier objet CoursDTO - analyse et mise en cache
jsonTool.toJson(cours1);

// Deuxième objet CoursDTO - utilise le cache (plus rapide!)
jsonTool.toJson(cours2);

// Vider le cache si nécessaire
jsonTool.clearCache();
```

### Introspection récursive

La bibliothèque gère automatiquement les objets imbriqués à n'importe quel niveau de profondeur:

```java
StudentDTO student = new StudentDTO();
student.addInscription(new CoursDTO(...));  // Objet imbriqué
student.addInscription(new CoursDTO(...));  // Autre objet imbriqué

String json = jsonTool.toJson(student);
// Sérialise automatiquement les objets CoursDTO imbriqués
```

## 📊 Exemples de sortie JSON

### Objet simple
```json
{
  "code": "INF1035",
  "name": "POO",
  "description": "Programmation Objet",
  "maxStudents": 30
}
```

### Objet avec annotations @FieldName
```json
{
  "id": 1,
  "prenom": "Jean",
  "nom": "Dupont",
  "age": 20,
  "gender": "M"
}
```

### Objet avec collection
```json
{
  "id": 2,
  "prenom": "Marie",
  "nom": "Martin",
  "inscriptions": [
    {"code": "INF1035", "name": "POO", "maxStudents": 30},
    {"code": "MAT1000", "name": "Mathématiques", "maxStudents": 40}
  ]
}
```

## 🔍 Détails techniques

### Pattern Strategy
Les classes `FieldInfo` utilisent le pattern Strategy pour gérer différents types de champs:
- `SimpleTypeFieldInfo` pour les types primitifs et String
- `ObjectTypeFieldInfo` pour les objets complexes
- `CollectionTypeFieldInfo` pour les collections et arrays

### Reflection API
La bibliothèque utilise l'API Reflection de Java pour:
- Analyser les champs des classes
- Accéder aux annotations
- Créer des instances dynamiquement
- Remplir les champs des objets

### Parsing JSON manuel
Le parsing JSON est fait manuellement sans bibliothèque externe:
- Analyse de la structure JSON avec des algorithmes personnalisés
- Gestion des guillemets, accolades, crochets
- Support des valeurs échappées

## 🎓 Concepts OOP utilisés

- ✅ **Héritage**: `FieldInfo` → `SimpleTypeFieldInfo`, `ObjectTypeFieldInfo`, `CollectionTypeFieldInfo`
- ✅ **Polymorphisme**: Méthodes abstraites `toJson()` et `fillField()`
- ✅ **Encapsulation**: Champs privés avec getters/setters
- ✅ **Abstraction**: Classe abstraite `FieldInfo` et `Introspector`
- ✅ **Composition**: `JsonTool` contient des `Introspector`
- ✅ **Annotations**: `@FieldName` et `@Ignore`
- ✅ **Generics**: `<T>` dans `toDTO(String json, Class<T> toType)`

## 📝 Conventions respectées

- ✅ Nommage des classes selon les spécifications
- ✅ Approche 100% orientée objet (pas de code procédural)
- ✅ Pas de bibliothèques JSON externes
- ✅ Structure de packages respectée

## 👥 Développé par

Projet de TP INF1035 - Programmation Orientée Objet avec Java8+

## 📄 Licence

Projet académique - UQTR

---

**Note**: Cette bibliothèque a été développée dans un contexte académique pour démontrer la maîtrise des concepts orientés objet. Pour une utilisation en production, considérez des bibliothèques comme Gson ou Jackson
