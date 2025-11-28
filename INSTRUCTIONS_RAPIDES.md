# 🚀 Instructions Rapides - JSON Library

## ✨ Le projet est prêt à l'emploi!

---

## 📦 Importer dans votre IDE

### IntelliJ IDEA
```
File → Open → Sélectionner le dossier /app
```

### Eclipse
```
File → Import → Existing Projects → Sélectionner /app
```

### VS Code
```
File → Open Folder → Sélectionner /app
```

---

## ▶️ Exécuter les Tests

### Dans l'IDE
1. Ouvrir: `src/com/company/test/MainClass.java`
2. Clic droit → Run

### En ligne de commande
```bash
./run.sh
```

---

## 📂 Structure Importante

```
src/com/company/
├── jsonlib/              ← Bibliothèque
│   ├── JsonTool.java     ← Classe principale
│   ├── annotations/      ← @FieldName, @Ignore
│   ├── fields/           ← Types de champs
│   └── instrospectors/   ← Sérialisation/Désérialisation
└── test/
    └── MainClass.java    ← POINT D'ENTRÉE ⭐
```

---

## ✅ Test de Fonctionnement

Après exécution, vous devriez voir:
```
TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS! ✓
```

---

## 📚 Documentation

- `README.md` - Documentation complète
- `IMPORTER_DANS_IDE.md` - Guide détaillé pour chaque IDE
- `LISEZMOI.txt` - Guide de démarrage rapide
- `GUIDE_UTILISATION.md` - Exemples d'utilisation

---

## 🛠️ Scripts Disponibles

```bash
./build.sh    # Compiler
./run.sh      # Exécuter
./clean.sh    # Nettoyer
```

---

## 💡 Utilisation Basique

```java
JsonTool jsonTool = new JsonTool();

// Sérialiser
String json = jsonTool.toJson(monObjet);

// Désérialiser
MonDTO obj = jsonTool.toDTO(json, MonDTO.class);
```

---

**C'est tout! Le projet est configuré et prêt. 🎉**
