# Diagramme de Classes - Bibliothèque JSON Serializer/Deserializer

## Vue d'ensemble

```
┌─────────────────────────────────────────────────────────────────────┐
│                            JsonTool                                  │
│─────────────────────────────────────────────────────────────────────│
│ - serialisationCache: HashMap<Class<?>, SerialisationIntrospector> │
│ - deserialisationCache: HashMap<Class<?>, DesrialisationIntrospector>│
│─────────────────────────────────────────────────────────────────────│
│ + toJson(Object): String                                            │
│ + toDTO(String, Class<T>): T                                        │
│ + clearCache(): void                                                │
│ + getCacheSize(): int                                               │
└─────────────────────────────────────────────────────────────────────┘
           │                                    │
           │ utilise                            │ utilise
           ▼                                    ▼
┌──────────────────────────┐        ┌──────────────────────────┐
│  SerialisationIntrospector│        │ DesrialisationIntrospector│
└──────────────────────────┘        └──────────────────────────┘
           │                                    │
           │ hérite                             │ hérite
           ▼                                    ▼
┌─────────────────────────────────────────────────────────┐
│                    Introspector                          │
│─────────────────────────────────────────────────────────│
│ # dtoType: Class<?>                                     │
│ # simpleFields: List<FieldInfo>                         │
│ # objectFields: List<FieldInfo>                         │
│ # collectionFields: List<FieldInfo>                     │
│─────────────────────────────────────────────────────────│
│ + getDtoType(): Class<?>                                │
│ + getSimpleFields(): List<FieldInfo>                    │
│ + getObjectFields(): List<FieldInfo>                    │
│ + getCollectionFields(): List<FieldInfo>                │
└─────────────────────────────────────────────────────────┘
                            │
                            │ contient
                            ▼
┌─────────────────────────────────────────────────────────┐
│                    FieldInfo (abstract)                  │
│─────────────────────────────────────────────────────────│
│ - name: String                                          │
│ - overrideAnnotation: FieldName                         │
│ - ignoredAnnotation: Ignore                             │
│ - field: Field                                          │
│─────────────────────────────────────────────────────────│
│ + getName(): String                                     │
│ + getOriginalName(): String                             │
│ + isIgnored(): boolean                                  │
│ + getField(): Field                                     │
│ + getValue(Object): Object                              │
│ + fillField(Object, Object): void (abstract)            │
│ + toJson(Object): String (abstract)                     │
└─────────────────────────────────────────────────────────┘
           │                │                  │
           │ hérite         │ hérite           │ hérite
           ▼                ▼                  ▼
┌──────────────────┐ ┌──────────────────┐ ┌──────────────────────┐
│SimpleTypeFieldInfo│ │ObjectTypeFieldInfo│ │CollectionTypeFieldInfo│
│──────────────────│ │──────────────────│ │──────────────────────│
│                  │ │ - reflector:     │ │ - reflector:         │
│                  │ │   Serialisation- │ │   Serialisation-     │
│                  │ │   Introspector   │ │   Introspector       │
│──────────────────│ │──────────────────│ │──────────────────────│
│ + fillField()    │ │ + fillField()    │ │ + fillField()        │
│ + toJson()       │ │ + toJson()       │ │ + toJson()           │
└──────────────────┘ └──────────────────┘ └──────────────────────┘
```

## Annotations

```
┌─────────────────────────┐         ┌─────────────────────────┐
│   @FieldName            │         │   @Ignore               │
│─────────────────────────│         │─────────────────────────│
│ + override(): String    │         │ (marker annotation)     │
└─────────────────────────┘         └─────────────────────────┘
```

## DTOs Exemples

```
┌─────────────────────────┐
│      CoursDTO           │
│─────────────────────────│
│ - code: String          │
│ - name: String          │
│ - description: String   │
│ - maxStudents: int      │
│─────────────────────────│
│ + getters/setters       │
└─────────────────────────┘

┌─────────────────────────────────┐
│      StudentDTO                 │
│─────────────────────────────────│
│ - id: int                       │
│ - @FieldName("prenom")          │
│   firstName: String             │
│ - @FieldName("nom")             │
│   lastName: String              │
│ - age: int                      │
│ - gender: String                │
│ - inscriptions: List<CoursDTO>  │
│─────────────────────────────────│
│ + getters/setters               │
│ + addInscription(CoursDTO)      │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│      ProgramDTO                 │
│─────────────────────────────────│
│ - name: String                  │
│ - code: String                  │
│ - @FieldName("domaine")         │
│   domain: int                   │
│ - @FieldName("limite")          │
│   limited: boolean              │
│ - composition: CoursDTO[]       │
│─────────────────────────────────│
│ + getters/setters               │
└─────────────────────────────────┘
```

## Relations entre les classes

### Héritage
- `SerialisationIntrospector` ➜ `Introspector`
- `DesrialisationIntrospector` ➜ `Introspector`
- `SimpleTypeFieldInfo` ➜ `FieldInfo`
- `ObjectTypeFieldInfo` ➜ `FieldInfo`
- `CollectionTypeFieldInfo` ➜ `FieldInfo`

### Composition/Agrégation
- `JsonTool` ◆──── `SerialisationIntrospector` (cache)
- `JsonTool` ◆──── `DesrialisationIntrospector` (cache)
- `Introspector` ◆──── `List<FieldInfo>`
- `ObjectTypeFieldInfo` ◆──── `SerialisationIntrospector`
- `CollectionTypeFieldInfo` ◆──── `SerialisationIntrospector`

### Utilisation
- `FieldInfo` ──► `FieldName` (annotation)
- `FieldInfo` ──► `Ignore` (annotation)
- `FieldInfo` ──► `Field` (java.lang.reflect)

## Flux de Sérialisation

```
1. JsonTool.toJson(Object o)
        │
        ▼
2. Vérifier cache → SerialisationIntrospector existe?
        │                            │
        │ Non                        │ Oui
        ▼                            ▼
3. Créer nouveau              Utiliser cache
   SerialisationIntrospector
        │
        ▼
4. Analyser l'objet avec Reflection
        │
        ▼
5. Classifier les champs:
   - simpleFields
   - objectFields
   - collectionFields
        │
        ▼
6. Pour chaque champ:
   - Vérifier @Ignore → ignorer
   - Appliquer @FieldName → renommer
   - Appeler toJson() approprié
        │
        ▼
7. Construire la chaîne JSON
        │
        ▼
8. Retourner JSON
```

## Flux de Désérialisation

```
1. JsonTool.toDTO(String json, Class<T> toType)
        │
        ▼
2. Vérifier cache → DesrialisationIntrospector existe?
        │                            │
        │ Non                        │ Oui
        ▼                            ▼
3. Créer nouveau              Utiliser cache
   DesrialisationIntrospector
        │
        ▼
4. Analyser la classe cible avec Reflection
        │
        ▼
5. Classifier les champs:
   - simpleFields
   - objectFields
   - collectionFields
        │
        ▼
6. Parser le JSON manuellement
        │
        ▼
7. Créer une instance de la classe cible
        │
        ▼
8. Pour chaque champ:
   - Vérifier @Ignore → ignorer
   - Chercher @FieldName → utiliser override
   - Trouver la valeur dans JSON
   - Appeler fillField() approprié
        │
        ▼
9. Retourner l'objet rempli
```

## Patterns de conception utilisés

### 1. Strategy Pattern
Les classes `SimpleTypeFieldInfo`, `ObjectTypeFieldInfo`, et `CollectionTypeFieldInfo` implémentent différentes stratégies pour gérer les types de champs.

### 2. Template Method Pattern
La classe abstraite `FieldInfo` définit la structure commune, et les sous-classes implémentent les détails spécifiques.

### 3. Facade Pattern
`JsonTool` agit comme une façade simple pour cacher la complexité de la sérialisation/désérialisation.

### 4. Cache Pattern
Utilisation de HashMap pour éviter de ré-analyser les mêmes types.

## Concepts OOP démontrés

✅ **Abstraction**: Classes abstraites `FieldInfo` et `Introspector`
✅ **Encapsulation**: Champs privés, accès via getters/setters
✅ **Héritage**: Hiérarchie de classes avec réutilisation
✅ **Polymorphisme**: Méthodes abstraites redéfinies
✅ **Composition**: Objets contenant d'autres objets
✅ **Annotations**: Métadonnées pour modifier le comportement
✅ **Generics**: Type paramétré <T> pour la flexibilité
✅ **Reflection**: Introspection dynamique des classes
