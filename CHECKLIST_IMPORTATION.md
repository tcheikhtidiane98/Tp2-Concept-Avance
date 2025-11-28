# ✅ Checklist d'Importation et Vérification

## 📋 Avant l'Importation

- [ ] Java 17 ou supérieur installé (`java -version`)
- [ ] IDE installé (IntelliJ IDEA / Eclipse / NetBeans / VS Code)
- [ ] Projet téléchargé/cloné dans un dossier local

---

## 📦 Importation dans l'IDE

### IntelliJ IDEA
- [ ] File → Open
- [ ] Sélectionner le dossier du projet
- [ ] Attendre l'indexation automatique
- [ ] Vérifier que "src" est marqué comme dossier source (bleu)

### Eclipse
- [ ] File → Import → Existing Projects into Workspace
- [ ] Sélectionner le dossier racine
- [ ] Cocher le projet "jsonlib"
- [ ] Cliquer sur Finish
- [ ] Vérifier que "src" contient les packages

### VS Code
- [ ] File → Open Folder
- [ ] Installer "Extension Pack for Java"
- [ ] Attendre la détection automatique
- [ ] Vérifier la présence de l'icône Java dans la barre latérale

---

## 🔍 Vérification de la Structure

Après importation, vérifier la présence de:

```
✅ src/com/company/jsonlib/
   ├── JsonTool.java
   ├── annotations/
   │   ├── FieldName.java
   │   └── Ignore.java
   ├── fields/
   │   ├── FieldInfo.java
   │   ├── SimpleTypeFieldInfo.java
   │   ├── ObjectTypeFieldInfo.java
   │   └── CollectionTypeFieldInfo.java
   └── instrospectors/
       ├── Introspector.java
       ├── SerialisationIntrospector.java
       └── DesrialisationIntrospector.java

✅ src/com/company/test/
   ├── CoursDTO.java
   ├── StudentDTO.java
   ├── ProgramDTO.java
   └── MainClass.java

✅ bin/ (sera créé après compilation)

✅ Configuration IDE:
   ├── .idea/ (IntelliJ)
   ├── .project (Eclipse)
   ├── .classpath (Eclipse)
   ├── .vscode/ (VS Code)
   └── jsonlib.iml (IntelliJ)
```

**Total attendu:** 14 fichiers Java

---

## 🔧 Configuration du Projet

### Vérifier le JDK

**IntelliJ:**
- [ ] File → Project Structure → Project
- [ ] SDK: Java 17 ou supérieur
- [ ] Language level: 17

**Eclipse:**
- [ ] Clic droit sur projet → Properties
- [ ] Java Build Path → Libraries
- [ ] JRE System Library: JavaSE-17

**VS Code:**
- [ ] Cmd/Ctrl + Shift + P
- [ ] "Java: Configure Java Runtime"
- [ ] Vérifier Java 17+

### Vérifier le Source Folder

- [ ] Le dossier "src" doit être marqué comme source folder
- [ ] Le dossier "bin" doit être l'output folder

---

## ⚙️ Compilation

### Dans l'IDE
- [ ] Build → Build Project (ou Cmd/Ctrl + F9)
- [ ] Aucune erreur de compilation
- [ ] Le dossier "bin" contient les fichiers .class

### En ligne de commande
```bash
cd /chemin/vers/projet
./build.sh
```

- [ ] Message: "✓ Compilation réussie!"
- [ ] Fichiers .class créés dans bin/

---

## ▶️ Exécution des Tests

### Méthode 1: Dans l'IDE

1. **Ouvrir:** `src/com/company/test/MainClass.java`
2. **Localiser:** `public static void main(String[] args)`
3. **Exécuter:**
   - IntelliJ: Clic droit → Run 'MainClass.main()'
   - Eclipse: Clic droit → Run As → Java Application
   - VS Code: Cliquer sur "Run" au-dessus de main()

### Méthode 2: En ligne de commande

```bash
./run.sh
```

---

## ✅ Résultats Attendus

Après exécution, vous devriez voir dans la console:

```
================================================================================
TEST 1: Sérialisation/Désérialisation d'un objet simple (CoursDTO)
================================================================================
Objet original:
CoursDTO{code='INF1035', name='Programmation Orientée Objet', ...}

JSON sérialisé:
{"code":"INF1035","name":"Programmation Orientée Objet",...}

Objet désérialisé:
CoursDTO{code='INF1035', name='Programmation Orientée Objet', ...}

Vérification:
Code match: true
Name match: true
Description match: true
MaxStudents match: true
```

**Et à la fin:**

```
================================================================================
TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS! ✓
================================================================================
```

### Checklist des Tests

- [ ] TEST 1: CoursDTO ✓
- [ ] TEST 2: @FieldName (prenom, nom) ✓
- [ ] TEST 3: List<CoursDTO> ✓
- [ ] TEST 4: Array (ProgramDTO) ✓
- [ ] TEST 5: Cache ✓

---

## 🧪 Tests Manuels

### Test de Sérialisation

Créer un nouveau fichier de test:

```java
import com.company.jsonlib.JsonTool;
import com.company.test.CoursDTO;

public class MonTest {
    public static void main(String[] args) {
        JsonTool tool = new JsonTool();
        CoursDTO cours = new CoursDTO("TEST", "Mon Cours", "Description", 25);
        
        String json = tool.toJson(cours);
        System.out.println(json);
        // Attendu: {"code":"TEST","name":"Mon Cours","description":"Description","maxStudents":25}
    }
}
```

- [ ] Compilation réussie
- [ ] Exécution réussie
- [ ] JSON correctement formaté

### Test de Désérialisation

```java
String json = "{\"code\":\"TEST\",\"name\":\"Mon Cours\",\"maxStudents\":25}";
CoursDTO cours = tool.toDTO(json, CoursDTO.class);
System.out.println(cours.getCode()); // Attendu: TEST
```

- [ ] Objet créé correctement
- [ ] Valeurs assignées correctement

---

## 🐛 Dépannage

### Problème: "Cannot find symbol"

**Solution:**
```bash
./clean.sh
./build.sh
```
Puis redémarrer l'IDE

### Problème: "Class not found: MainClass"

**Vérifier:**
- [ ] src est marqué comme source folder
- [ ] Le projet a été compilé
- [ ] bin contient les .class
- [ ] Le classpath inclut bin/

**Solution Eclipse:**
- Clic droit sur projet → Refresh
- Project → Clean → Clean All Projects

**Solution IntelliJ:**
- File → Invalidate Caches / Restart

### Problème: "Unsupported class file version"

**Cause:** Version Java incorrecte

**Solution:**
- Installer Java 17+
- Configurer le JDK dans l'IDE

### Problème: Caractères français mal affichés

**Solution:**
Ajouter à la VM options:
```
-Dfile.encoding=UTF-8
```

---

## 📊 Statistiques du Projet

Après importation réussie:

- **Fichiers Java:** 14
- **Packages:** 5 (annotations, fields, instrospectors, jsonlib, test)
- **Classes:** 10
- **Annotations:** 2
- **Tests:** 5 suites complètes

---

## 📚 Prochaines Étapes

Après vérification complète:

1. **Lire la documentation:**
   - [ ] README.md (vue d'ensemble)
   - [ ] GUIDE_UTILISATION.md (exemples)
   - [ ] DIAGRAMME_CLASSES.md (architecture)

2. **Explorer le code:**
   - [ ] JsonTool.java (classe principale)
   - [ ] SerialisationIntrospector.java
   - [ ] DesrialisationIntrospector.java

3. **Modifier et tester:**
   - [ ] Créer vos propres DTOs
   - [ ] Tester la sérialisation
   - [ ] Expérimenter avec les annotations

---

## ✅ Validation Finale

**Le projet est correctement importé si:**

- [x] Aucune erreur de compilation
- [x] Tous les packages sont visibles
- [x] MainClass.java peut être exécuté
- [x] Les 5 tests passent avec succès
- [x] Le message final "TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS! ✓" s'affiche

---

## 🎉 Félicitations!

Si tous les points ci-dessus sont cochés, votre projet est correctement importé et fonctionnel!

Vous pouvez maintenant:
- Utiliser la bibliothèque dans vos propres projets
- Modifier et étendre les fonctionnalités
- Créer vos propres DTOs et tests

**Bon développement! 🚀**
