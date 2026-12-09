/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import scheduling.activities.*;
import scheduling.basicconstraints.*;

/**
 * Démonstration pour la Partie 1 :
 * - Activités concrètes
 * - Contraintes simples : precedence, meet
 * <p>
 * Affiche des cas satisfaits et non satisfaits.
 * </p>
 * 
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart1_Activities {
    private DemoPart1_Activities() {
    }

    /**
     * Point d'entrée de la démo.
     * 
     * @param args ignorés
     */
    public static void main(String[] args) {

        System.out.println("=== Démo Partie 1 — Activités concrètes & Contraintes ===");

        // --------------------------------------------------------------
        // Activités concrètes
        // --------------------------------------------------------------
        Activity prendreVelo = new Activity("Prendre le vélo", 5);
        Activity preparerSac = new Activity("Préparer le sac", 10);
        Activity allerCours = new Activity("Aller en cours", 20);

        System.out.println("Activity 1 : " + prendreVelo.getDescription()
                + " (durée = " + prendreVelo.getDuration() + ")");
        System.out.println("Activity 2 : " + preparerSac.getDescription()
                + " (durée = " + preparerSac.getDuration() + ")");
        System.out.println("Activity 3 : " + allerCours.getDescription()
                + " (durée = " + allerCours.getDuration() + ")");

        // --------------------------------------------------------------
        // Contraintes simples : PrecedenceConstraint
        // --------------------------------------------------------------
        PrecedenceConstraint c1 = new PrecedenceConstraint(preparerSac, prendreVelo);
        PrecedenceConstraint c2 = new PrecedenceConstraint(prendreVelo, allerCours);

        System.out.println("\n--- Tests PrecedenceConstraint ---");
        System.out.println("Cas 1 : sac à 480, vélo à 490 → "
                + c1.isSatisfied(480, 490));
        System.out.println("Cas 2 : sac à 480, vélo à 484 → "
                + c1.isSatisfied(480, 484));
        System.out.println("Cas 3 : vélo à 500, cours à 505 → "
                + c2.isSatisfied(500, 505));
        System.out.println("Cas 4 : vélo à 500, cours à 501 → "
                + c2.isSatisfied(500, 501));

        // --------------------------------------------------------------
        // Contraintes MeetConstraint
        // --------------------------------------------------------------
        MeetConstraint c3 = new MeetConstraint(prendreVelo, allerCours);

        System.out.println("\n--- Tests MeetConstraint ---");
        System.out.println("Cas 1 : vélo à 500, cours à 505 (OK) → "
                + c3.isSatisfied(500, 505));
        System.out.println("Cas 2 : vélo à 500, cours à 503 (NO) → "
                + c3.isSatisfied(500, 503));
        System.out.println("Cas 3 : vélo à 500, cours à 510 (NO) → "
                + c3.isSatisfied(500, 510));

        System.out.println("\n[OK] Fin de la démonstration de la Partie 1");
    }
}

