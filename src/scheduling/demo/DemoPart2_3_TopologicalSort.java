/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Démonstration pour les Parties 2–3 :
 *  - Tri topologique (brute force)
 *  - Planification au plus tôt
 * Utilise les classes des packages basictopologicalsort et basicconstraints.
 */
package scheduling.demo;

import java.util.*;

import scheduling.activities.Activity;
import scheduling.basicconstraints.PrecedenceConstraint;
import scheduling.basictopologicalsort.TopologicalSorter;

/**
 * Démonstration pour les Parties 2–3 (version "basique") :
 * - Tri topologique brute force
 * - Construction d'un planning au plus tôt
 * <p>
 * Scénario : routine du matin avant d'aller au travail.
 * </p>
 * 
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart2_3_TopologicalSort {

    /** Constructeur privé : classe utilitaire, non instanciable. */
    private DemoPart2_3_TopologicalSort() {
    }

    /**
     * Point d'entrée de la démo.
     * 
     * @param args ignorés
     */
    public static void main(String[] args) {
        System.out.println("=== Démo Parties 2–3 — Tri topologique & planning (version basique) ===");

        // --------------------------------------------------------------------
        // 1) Définition des activités (routine du matin)
        // --------------------------------------------------------------------
        Activity seLever = new Activity("Se lever", 1);
        Activity petitDejeuner = new Activity("Prendre un petit déjeuner", 15);
        Activity seBrosserDents = new Activity("Se brosser les dents", 3);
        Activity prendreDouche = new Activity("Prendre une douche", 10);
        Activity sHabiller = new Activity("S'habiller", 2);
        Activity allerTravail = new Activity("Aller au travail", 15);

        HashSet<Activity> activities = new HashSet<>();
        activities.add(seLever);
        activities.add(petitDejeuner);
        activities.add(seBrosserDents);
        activities.add(prendreDouche);
        activities.add(sHabiller);
        activities.add(allerTravail);

        System.out.println("\n--- Activités ---");
        for (Activity a : activities) {
            System.out.println("• " + a.getDescription()
                    + " (durée = " + a.getDuration() + ")");
        }

        // --------------------------------------------------------------------
        // 2) Contraintes de précédence (basicconstraints.PrecedenceConstraint)
        // --------------------------------------------------------------------
        HashSet<PrecedenceConstraint> constraints = new HashSet<>();

        // Se lever avant petit-déjeuner et avant s'habiller
        constraints.add(new PrecedenceConstraint(seLever, petitDejeuner));
        constraints.add(new PrecedenceConstraint(seLever, sHabiller));

        // Petit-déjeuner avant brossage de dents et avant aller au travail
        constraints.add(new PrecedenceConstraint(petitDejeuner, seBrosserDents));
        constraints.add(new PrecedenceConstraint(petitDejeuner, allerTravail));

        // Douche avant s'habiller
        constraints.add(new PrecedenceConstraint(prendreDouche, sHabiller));

        // Brossage de dents avant aller au travail
        constraints.add(new PrecedenceConstraint(seBrosserDents, allerTravail));

        // Se lever avant la douche
        constraints.add(new PrecedenceConstraint(seLever, prendreDouche));

        System.out.println("\n--- Contraintes de précédence ---");
        System.out.println("(Voir le code pour le détail des relations.)");

        // --------------------------------------------------------------------
        // 3) Tri topologique (brute force)
        // --------------------------------------------------------------------
        TopologicalSorter sorter = new TopologicalSorter();

        System.out.println("\n--- Tri topologique (bruteForceSort) ---");
        ArrayList<Activity> ordre = sorter.bruteForceSort(activities, constraints);

        if (ordre == null) {
            System.out.println("Aucun ordre compatible avec toutes les contraintes (cycle détecté).");
        } else {
            System.out.println("Ordre trouvé :");
            int i = 1;
            for (Activity a : ordre) {
                System.out.println("  " + (i++) + ") " + a.getDescription());
            }
        }

        // --------------------------------------------------------------------
        // 4) Construction d'un planning au plus tôt (schedule)
        // --------------------------------------------------------------------
        System.out.println("\n--- Planning au plus tôt (schedule) ---");
        int startTime = 500; // par exemple : minute 500 de la journée

        HashMap<Activity, Integer> planning = sorter.schedule(activities, constraints, startTime);

        if (planning == null) {
            System.out.println("Impossible de construire un planning : contraintes incompatibles.");
        } else {
            // On trie les activités par heure de début pour un affichage lisible
            ArrayList<Map.Entry<Activity, Integer>> entries = new ArrayList<>(planning.entrySet());
            entries.sort(Comparator.comparingInt(Map.Entry::getValue));

            for (Map.Entry<Activity, Integer> entry : entries) {
                Activity a = entry.getKey();
                int debut = entry.getValue();
                int fin = debut + a.getDuration();
                System.out.println("• " + a.getDescription()
                        + " : début = " + debut
                        + ", fin = " + fin);
            }
        }

        System.out.println("\n[OK] Fin démo Parties 2–3 (basictopologicalsort/basicconstraints)");
    }
}

