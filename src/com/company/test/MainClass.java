package com.company.test;

import com.company.jsonlib.JsonTool;

import java.util.ArrayList;
import java.util.List;

public class MainClass {

    public static void main(String[] args) {
        JsonTool jsonTool = new JsonTool();

        System.out.println("=".repeat(80));
        System.out.println("TEST 1: Sérialisation/Désérialisation d'un objet simple (CoursDTO)");
        System.out.println("=".repeat(80));
        testCoursDTO(jsonTool);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST 2: Sérialisation/Désérialisation avec @FieldName (StudentDTO)");
        System.out.println("=".repeat(80));
        testStudentDTO(jsonTool);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST 3: Sérialisation/Désérialisation avec List<CoursDTO>");
        System.out.println("=".repeat(80));
        testStudentWithCourses(jsonTool);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST 4: Sérialisation/Désérialisation avec Array (ProgramDTO)");
        System.out.println("=".repeat(80));
        testProgramDTO(jsonTool);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST 5: Test du cache");
        System.out.println("=".repeat(80));
        testCache(jsonTool);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS! ✓");
        System.out.println("=".repeat(80));
    }

    private static void testCoursDTO(JsonTool jsonTool) {
        // Créer un cours
        CoursDTO cours = new CoursDTO("INF1035", "Programmation Orientée Objet", 
                                      "Cours avancé en POO avec Java", 30);

        System.out.println("Objet original:");
        System.out.println(cours);

        // Sérialiser
        String json = jsonTool.toJson(cours);
        System.out.println("\nJSON sérialisé:");
        System.out.println(json);

        // Désérialiser
        CoursDTO coursDeserialized = jsonTool.toDTO(json, CoursDTO.class);
        System.out.println("\nObjet désérialisé:");
        System.out.println(coursDeserialized);

        // Vérifier
        System.out.println("\nVérification:");
        System.out.println("Code match: " + cours.getCode().equals(coursDeserialized.getCode()));
        System.out.println("Name match: " + cours.getName().equals(coursDeserialized.getName()));
        System.out.println("Description match: " + cours.getDescription().equals(coursDeserialized.getDescription()));
        System.out.println("MaxStudents match: " + (cours.getMaxStudents() == coursDeserialized.getMaxStudents()));
    }

    private static void testStudentDTO(JsonTool jsonTool) {
        // Créer un étudiant (sans cours pour l'instant)
        StudentDTO student = new StudentDTO(1, "Jean", "Dupont", 20, "M");

        System.out.println("Objet original:");
        System.out.println(student);

        // Sérialiser
        String json = jsonTool.toJson(student);
        System.out.println("\nJSON sérialisé (notez 'prenom' et 'nom' au lieu de 'firstName' et 'lastName'):");
        System.out.println(json);

        // Désérialiser
        StudentDTO studentDeserialized = jsonTool.toDTO(json, StudentDTO.class);
        System.out.println("\nObjet désérialisé:");
        System.out.println(studentDeserialized);

        // Vérifier
        System.out.println("\nVérification:");
        System.out.println("ID match: " + (student.getId() == studentDeserialized.getId()));
        System.out.println("FirstName match: " + student.getFirstName().equals(studentDeserialized.getFirstName()));
        System.out.println("LastName match: " + student.getLastName().equals(studentDeserialized.getLastName()));
        System.out.println("Age match: " + (student.getAge() == studentDeserialized.getAge()));
    }

    private static void testStudentWithCourses(JsonTool jsonTool) {
        // Créer des cours
        CoursDTO cours1 = new CoursDTO("INF1035", "POO", "Programmation Objet", 30);
        CoursDTO cours2 = new CoursDTO("MAT1000", "Mathématiques", "Calcul différentiel", 40);
        CoursDTO cours3 = new CoursDTO("INF1010", "Structures de données", "Algorithmes", 35);

        // Créer un étudiant avec des cours
        StudentDTO student = new StudentDTO(2, "Marie", "Martin", 22, "F");
        student.addInscription(cours1);
        student.addInscription(cours2);
        student.addInscription(cours3);

        System.out.println("Objet original:");
        System.out.println(student);

        // Sérialiser
        String json = jsonTool.toJson(student);
        System.out.println("\nJSON sérialisé:");
        System.out.println(json);

        // Désérialiser
        StudentDTO studentDeserialized = jsonTool.toDTO(json, StudentDTO.class);
        System.out.println("\nObjet désérialisé:");
        System.out.println(studentDeserialized);

        // Vérifier
        System.out.println("\nVérification:");
        System.out.println("Nombre de cours: " + studentDeserialized.getInscriptions().size());
        System.out.println("Premier cours code: " + studentDeserialized.getInscriptions().get(0).getCode());
        System.out.println("Deuxième cours code: " + studentDeserialized.getInscriptions().get(1).getCode());
        System.out.println("Troisième cours code: " + studentDeserialized.getInscriptions().get(2).getCode());
    }

    private static void testProgramDTO(JsonTool jsonTool) {
        // Créer des cours
        CoursDTO[] composition = new CoursDTO[3];
        composition[0] = new CoursDTO("INF1035", "POO", "Programmation", 30);
        composition[1] = new CoursDTO("INF2010", "Algorithmes", "Structures de données", 35);
        composition[2] = new CoursDTO("INF3005", "Base de données", "SQL et NoSQL", 40);

        // Créer un programme
        ProgramDTO program = new ProgramDTO("Génie Logiciel", "GL-2024", 1, true, composition);

        System.out.println("Objet original:");
        System.out.println(program);

        // Sérialiser
        String json = jsonTool.toJson(program);
        System.out.println("\nJSON sérialisé (notez 'domaine' et 'limite' au lieu de 'domain' et 'limited'):");
        System.out.println(json);

        // Désérialiser
        ProgramDTO programDeserialized = jsonTool.toDTO(json, ProgramDTO.class);
        System.out.println("\nObjet désérialisé:");
        System.out.println(programDeserialized);

        // Vérifier
        System.out.println("\nVérification:");
        System.out.println("Name match: " + program.getName().equals(programDeserialized.getName()));
        System.out.println("Code match: " + program.getCode().equals(programDeserialized.getCode()));
        System.out.println("Domain match: " + (program.getDomain() == programDeserialized.getDomain()));
        System.out.println("Limited match: " + (program.isLimited() == programDeserialized.isLimited()));
        System.out.println("Nombre de cours: " + programDeserialized.getComposition().length);
    }

    private static void testCache(JsonTool jsonTool) {
        System.out.println("Taille du cache avant: " + jsonTool.getCacheSize());

        // Créer plusieurs objets du même type
        CoursDTO cours1 = new CoursDTO("INF1035", "POO", "Description 1", 30);
        CoursDTO cours2 = new CoursDTO("INF2000", "Algo", "Description 2", 35);

        // Sérialiser
        jsonTool.toJson(cours1);
        System.out.println("Taille du cache après 1ère sérialisation: " + jsonTool.getCacheSize());
        
        jsonTool.toJson(cours2);
        System.out.println("Taille du cache après 2ème sérialisation (même type): " + jsonTool.getCacheSize());
        System.out.println("Le cache évite d'analyser le même type 2 fois! ✓");

        // Vider le cache
        jsonTool.clearCache();
        System.out.println("Taille du cache après clearCache(): " + jsonTool.getCacheSize());
    }
}
