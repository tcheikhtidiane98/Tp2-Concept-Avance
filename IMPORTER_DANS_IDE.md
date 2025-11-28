# 🚀 Guide d'Importation dans un IDE Java

Ce guide vous explique comment importer et exécuter ce projet dans différents IDEs Java.

---

## 📁 Structure du Projet

```
jsonlib/
├── src/                          # Code source
│   └── com/company/
│       ├── jsonlib/             # Bibliothèque JSON
│       │   ├── annotations/     # Annotations @FieldName et @Ignore
│       │   ├── fields/          # Gestion des types de champs
│       │   ├── instrospectors/  # Sérialisation/Désérialisation
│       │   └── JsonTool.java    # Classe principale
│       └── test/                # Classes de test
│           ├── CoursDTO.java
│           ├── StudentDTO.java
│           ├── ProgramDTO.java
│           └── MainClass.java   # Point d'entrée
├── bin/                         # Fichiers compilés (générés)
├── lib/                         # Bibliothèques externes (vide)
├── doc/                         # Documentation
├── .idea/                       # Configuration IntelliJ IDEA
├── .settings/                   # Configuration Eclipse
├── .project                     # Fichier projet Eclipse
├── .classpath                   # Classpath Eclipse
└── jsonlib.iml                  # Module IntelliJ IDEA
```

---

## 🎯 IntelliJ IDEA

### Méthode 1: Ouvrir le projet existant

1. **Lancer IntelliJ IDEA**

2. **File → Open**

3. **Sélectionner le dossier du projet** `/app` (ou là où vous avez cloné le projet)

4. **Cliquer sur "OK"**

5. IntelliJ détectera automatiquement la configuration et chargera le projet

### Méthode 2: Importer depuis Git

1. **File → New → Project from Version Control**

2. **Entrer l'URL du dépôt Git**

3. **Cliquer sur "Clone"**

4. IntelliJ configurera automatiquement le projet

### Configuration du JDK

1. **File → Project Structure** (Ctrl+Alt+Shift+S)

2. **Project Settings → Project**

3. **Vérifier que le SDK est Java 17** (ou supérieur)

4. **Project language level:** 17 - Sealed types, always-strict floating-point semantics

5. **Cliquer sur "OK"**

### Exécuter le projet

1. **Naviguer vers:** `src/com/company/test/MainClass.java`

2. **Clic droit sur `MainClass.java`**

3. **Sélectionner:** "Run 'MainClass.main()'"

**OU**

1. **Ouvrir MainClass.java**

2. **Cliquer sur l'icône ▶️ verte** à gauche de `public static void main`

3. **Sélectionner:** "Run 'MainClass.main()'"

---

## 🔵 Eclipse

### Importer le projet

1. **Lancer Eclipse**

2. **File → Import**

3. **General → Existing Projects into Workspace**

4. **Cliquer sur "Next"**

5. **Select root directory:** Parcourir et sélectionner `/app`

6. **Cocher le projet "jsonlib"**

7. **Cliquer sur "Finish"**

### Configuration du JRE

1. **Clic droit sur le projet → Properties**

2. **Java Build Path → Libraries**

3. **Vérifier que JRE System Library est Java 17** ou supérieur

4. Si nécessaire, **Add Library → JRE System Library → JavaSE-17**

5. **Cliquer sur "OK"**

### Exécuter le projet

1. **Naviguer vers:** `src/com/company/test/MainClass.java`

2. **Clic droit sur `MainClass.java`**

3. **Run As → Java Application**

**OU**

1. **Sélectionner MainClass.java**

2. **Cliquer sur l'icône ▶️ Run** dans la barre d'outils

---

## 🌐 NetBeans

### Importer le projet

1. **Lancer NetBeans**

2. **File → Open Project**

3. **Parcourir vers `/app`**

4. **Sélectionner le dossier et cliquer sur "Open Project"**

### Configuration (si nécessaire)

1. **Clic droit sur le projet → Properties**

2. **Sources → Source/Binary Format:** Sélectionner **JDK 17**

3. **Cliquer sur "OK"**

### Exécuter le projet

1. **Clic droit sur le projet**

2. **Set as Main Project**

3. **Run → Run Project** (F6)

**OU**

1. **Naviguer vers:** `com.company.test.MainClass`

2. **Clic droit → Run File** (Shift+F6)

---

## 🖥️ Visual Studio Code

### Prérequis

Installer les extensions:
- **Extension Pack for Java** (Microsoft)
- **Language Support for Java(TM) by Red Hat**
- **Debugger for Java**

### Ouvrir le projet

1. **File → Open Folder**

2. **Sélectionner `/app`**

3. VS Code détectera automatiquement le projet Java

### Configuration

Un fichier `.vscode/launch.json` sera créé automatiquement.

### Exécuter le projet

1. **Ouvrir:** `src/com/company/test/MainClass.java`

2. **Cliquer sur "Run"** au-dessus de `public static void main`

**OU**

1. **Run → Run Without Debugging** (Ctrl+F5)

---

## 🐧 Ligne de Commande

### Compilation

```bash
# Méthode 1: Script automatique
./build.sh

# Méthode 2: Manuel
cd src
javac -d ../bin com/company/jsonlib/annotations/*.java \
                com/company/jsonlib/fields/*.java \
                com/company/jsonlib/instrospectors/*.java \
                com/company/jsonlib/*.java \
                com/company/test/*.java
cd ..
```

### Exécution

```bash
# Méthode 1: Script automatique
./run.sh

# Méthode 2: Manuel
java -cp bin com.company.test.MainClass
```

### Nettoyage

```bash
./clean.sh
```

---

## 🔧 Scripts Fournis

Le projet inclut 3 scripts bash pour faciliter le développement:

### `build.sh`
Compile tout le projet et place les `.class` dans `bin/`

```bash
./build.sh
```

### `run.sh`
Compile (si nécessaire) et exécute les tests

```bash
./run.sh
```

### `clean.sh`
Supprime tous les fichiers compilés

```bash
./clean.sh
```

---

## ✅ Vérification de l'Installation

Une fois le projet importé, vous devriez voir:

### Dans l'explorateur de projet:
```
📁 jsonlib
  📁 src
    📁 com.company.jsonlib
      📁 annotations
        📄 FieldName.java
        📄 Ignore.java
      📁 fields
        📄 FieldInfo.java
        📄 SimpleTypeFieldInfo.java
        📄 ObjectTypeFieldInfo.java
        📄 CollectionTypeFieldInfo.java
      📁 instrospectors
        📄 Introspector.java
        📄 SerialisationIntrospector.java
        📄 DesrialisationIntrospector.java
      📄 JsonTool.java
    📁 com.company.test
      📄 CoursDTO.java
      📄 StudentDTO.java
      📄 ProgramDTO.java
      📄 MainClass.java
  📁 bin (généré après compilation)
```

### Exécution réussie:
Après avoir exécuté `MainClass`, vous devriez voir:

```
================================================================================
TEST 1: Sérialisation/Désérialisation d'un objet simple (CoursDTO)
================================================================================
...
================================================================================
TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS! ✓
================================================================================
```

---

## 🐛 Dépannage

### Erreur: "Java version not compatible"

**Solution:** Installer Java 17 ou supérieur
- [Télécharger OpenJDK 17](https://adoptium.net/)
- Configurer le JDK dans votre IDE

### Erreur: "Cannot find symbol"

**Solution:** Recompiler le projet
1. Nettoyer: `./clean.sh`
2. Recompiler: `./build.sh`
3. Relancer l'IDE

### Erreur: "Main class not found"

**Solution:** Vérifier la configuration
1. **IntelliJ:** Run → Edit Configurations → Main class: `com.company.test.MainClass`
2. **Eclipse:** Run Configurations → Main class: `com.company.test.MainClass`

### Le projet n'est pas reconnu comme projet Java

**Solution:**
1. Vérifier la présence de `src/` comme dossier source
2. Fermer et rouvrir le projet
3. Recharger/Refresh le projet dans l'IDE

---

## 📚 Documentation Supplémentaire

- **README.md** - Documentation principale
- **GUIDE_UTILISATION.md** - Guide d'utilisation détaillé
- **DIAGRAMME_CLASSES.md** - Architecture et diagrammes
- **LIVRABLE_FINAL.md** - Synthèse du projet

---

## 💡 Conseils

### Pour le développement:

1. **Compiler régulièrement** pour détecter les erreurs rapidement
2. **Utiliser le cache de l'IDE** pour de meilleures performances
3. **Activer les avertissements** pour un code de meilleure qualité

### Pour les tests:

1. **Exécuter MainClass.java** pour tous les tests
2. **Vérifier la console** pour les résultats
3. **Modifier les tests** dans MainClass selon vos besoins

### Bonnes pratiques IDE:

- **IntelliJ:** Activer "Auto-import" pour les imports automatiques
- **Eclipse:** Activer "Save Actions" pour formater automatiquement
- **Tous:** Utiliser le débogueur pour comprendre le flux d'exécution

---

## ⚙️ Configuration Avancée

### Variables d'environnement

```bash
export JAVA_HOME=/path/to/jdk-17
export PATH=$JAVA_HOME/bin:$PATH
```

### Encoding UTF-8

Ajouter à la VM options (si caractères français mal affichés):
```
-Dfile.encoding=UTF-8
```

### Augmenter la mémoire (optionnel)

```
-Xmx512m
```

---

## 📞 Support

Si vous rencontrez des problèmes:
1. Vérifiez que Java 17+ est installé: `java -version`
2. Consultez la section Dépannage ci-dessus
3. Vérifiez les logs de compilation
4. Essayez de recompiler depuis zéro

---

**Bon développement! 🚀**
