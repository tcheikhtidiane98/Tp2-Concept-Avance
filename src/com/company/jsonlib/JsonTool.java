package com.company.jsonlib;

import com.company.jsonlib.instrospectors.DesrialisationIntrospector;
import com.company.jsonlib.instrospectors.Introspector;
import com.company.jsonlib.instrospectors.SerialisationIntrospector;

import java.util.HashMap;

public class JsonTool {
    // Permettra d'éviter d'analyser un type 2x.
    // stocker ici les types rencontrés
    private HashMap<Class<?>, Introspector> introspectorHashMap;

    public JsonTool() {
        introspectorHashMap = new HashMap<>();
    }

    /**
     * Sérialise un objet en JSON
     * @param o L'objet à sérialiser
     * @return La chaîne JSON
     */
    public String toJson(Object o) {
        if (o == null) {
            return "null";
        }

        Class<?> objectType = o.getClass();

        // Vérifier si le type a déjà été analysé (cache)
        SerialisationIntrospector introspector;
        if (introspectorHashMap.containsKey(objectType)) {
            introspector = (SerialisationIntrospector) introspectorHashMap.get(objectType);
        } else {
            // Créer un nouvel introspector et le mettre en cache
            introspector = new SerialisationIntrospector(o);
            introspectorHashMap.put(objectType, introspector);
        }

        return introspector.toJson(o);
    }

    /**
     * Désérialise une chaîne JSON en objet
     * @param jsonString La chaîne JSON
     * @param toType Le type de classe cible
     * @return L'objet désérialisé
     */
    public <T> T toDTO(String jsonString, Class<T> toType) {
        if (jsonString == null || jsonString.trim().isEmpty()) {
            return null;
        }

        // Vérifier si le type a déjà été analysé (cache)
        DesrialisationIntrospector introspector;
        if (introspectorHashMap.containsKey(toType)) {
            introspector = (DesrialisationIntrospector) introspectorHashMap.get(toType);
        } else {
            // Créer un nouvel introspector et le mettre en cache
            introspector = new DesrialisationIntrospector(toType);
            introspectorHashMap.put(toType, introspector);
        }

        return introspector.toDTO(jsonString, toType);
    }

    /**
     * Vide le cache des introspectors
     */
    public void clearCache() {
        introspectorHashMap.clear();
    }

    /**
     * Retourne la taille du cache
     */
    public int getCacheSize() {
        return introspectorHashMap.size();
    }
}
