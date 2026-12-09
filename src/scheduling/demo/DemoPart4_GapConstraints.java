/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import scheduling.activities.*;
import scheduling.basicconstraints.*;

/**
 * Démonstration pour la Partie 4 :
 * - Contraintes de précédence avec délai (min/max)
 * <p>
 * On illustre ici différents scénarios où une activité doit suivre une autre
 * dans un intervalle de temps donné, avec indication du résultat attendu.
 * </p>
 * 
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart4_GapConstraints {

    /** Constructeur privé : classe utilitaire, non instanciable. */
    private DemoPart4_GapConstraints() {
    }

    /**
     * Point d'entrée de la démo.
     * 
     * @param args ignorés
     */
    public static void main(String[] args) {
        System.out.println("=== Démo Partie 4 — Contraintes de précédence avec délai ===");

        // --------------------------------------------------------------------
        // 1) Exemple CM / TP avec délai min et max
        // --------------------------------------------------------------------
        Activity cm = new Activity("CM de POO", 120); // 2h
        Activity tp = new Activity("TP de POO", 180); // 3h

        int minDelay = 15;
        int maxDelay = 7 * 24 * 60; // 7 jours en minutes

        PrecedenceConstraintWithGap cmTpConstraint = new PrecedenceConstraintWithGap(cm, tp, minDelay, maxDelay);

        System.out.println("\n--- Scénario 1 : CM puis TP ---");
        System.out.println("CM : \"" + cm.getDescription() + "\" (durée = " + cm.getDuration() + ")");
        System.out.println("TP : \"" + tp.getDescription() + "\" (durée = " + tp.getDuration() + ")");
        System.out.println("Délai autorisé entre fin du CM et début du TP : ["
                + minDelay + " ; " + maxDelay + "] minutes");

        // CM commence à 0 → finit à 120
        // On va tester toutes les situations intéressantes :

        // 1) Délai trop court : 1 minute ( < minDelay )
        // Attendu : false
        System.out.println("\n[ATTENDU: false] délai = 1 (trop court)");
        System.out.println("isSatisfied(0, 121) = "
                + cmTpConstraint.isSatisfied(0, 121));

        // 2) Délai exactement minDelay : 15
        // Attendu : true
        System.out.println("\n[ATTENDU: true] délai = 15 (borne minimale)");
        System.out.println("isSatisfied(0, 135) = "
                + cmTpConstraint.isSatisfied(0, 135));

        // 3) Délai intermédiaire : 100 (entre minDelay et maxDelay)
        // Attendu : true
        int middleDelayStart = 120 + 100; // début du TP
        System.out.println("\n[ATTENDU: true] délai = 100 (entre min et max)");
        System.out.println("isSatisfied(0, " + middleDelayStart + ") = "
                + cmTpConstraint.isSatisfied(0, middleDelayStart));

        // 4) Délai exactement maxDelay
        // Attendu : true
        int lateStart = 120 + maxDelay; // juste à la limite haute
        System.out.println("\n[ATTENDU: true] délai = maxDelay (borne maximale)");
        System.out.println("isSatisfied(0, " + lateStart + ") = "
                + cmTpConstraint.isSatisfied(0, lateStart));

        // 5) Délai au-delà de maxDelay
        // Attendu : false
        System.out.println("\n[ATTENDU: false] délai > maxDelay (trop tard)");
        System.out.println("isSatisfied(0, " + (lateStart + 1) + ") = "
                + cmTpConstraint.isSatisfied(0, lateStart + 1));

        // --------------------------------------------------------------------
        // 2) Exemple plat chaud / manger (délai uniquement max)
        // --------------------------------------------------------------------
        Activity cuirePlat = new Activity("Cuire le plat", 30);
        Activity mangerPlat = new Activity("Manger le plat", 20);

        // On doit manger au plus 5 minutes après la fin de la cuisson : [0 ; 5]
        PrecedenceConstraintWithGap cuisineConstraint = new PrecedenceConstraintWithGap(cuirePlat, mangerPlat, 0, 5);

        System.out.println("\n--- Scénario 2 : Cuire puis manger un plat chaud ---");
        System.out.println("Activité 1 : " + cuirePlat.getDescription()
                + " (durée = " + cuirePlat.getDuration() + ")");
        System.out.println("Activité 2 : " + mangerPlat.getDescription()
                + " (durée = " + mangerPlat.getDuration() + ")");
        System.out.println("Délai autorisé entre fin de cuisson et début du repas : [0 ; 5] minutes");

        // Cuisson commence à 100 → finit à 130

        // 1) Manger immédiatement (délai 0)
        // Attendu : true
        System.out.println("\n[ATTENDU: true] délai = 0 (juste à la fin de la cuisson)");
        System.out.println("isSatisfied(100, 130) = "
                + cuisineConstraint.isSatisfied(100, 130));

        // 2) Manger 3 minutes après
        // Attendu : true
        System.out.println("\n[ATTENDU: true] délai = 3 (dans l'intervalle)");
        System.out.println("isSatisfied(100, 133) = "
                + cuisineConstraint.isSatisfied(100, 133));

        // 3) Manger 5 minutes après (borne max)
        // Attendu : true
        System.out.println("\n[ATTENDU: true] délai = 5 (borne maximale)");
        System.out.println("isSatisfied(100, 135) = "
                + cuisineConstraint.isSatisfied(100, 135));

        // 4) Manger 6 minutes après (trop tard)
        // Attendu : false
        System.out.println("\n[ATTENDU: false] délai = 6 (trop tard)");
        System.out.println("isSatisfied(100, 136) = "
                + cuisineConstraint.isSatisfied(100, 136));

        System.out.println("\n[OK] Fin démo Partie 4");
    }
}

