/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import java.util.*;

import scheduling.activities.*;
import scheduling.constraints.*;
import scheduling.solvers.*;

/**
 * Démonstration pour la Partie 6 :
 * <ul>
 * <li>Interface {@link scheduling.constraints.Constraint} pour contraintes
 * d'arité quelconque</li>
 * <li>Contraintes génériques :
 * <ul>
 * <li>{@link PrecedenceConstraint}</li>
 * <li>{@link MeetConstraint}</li>
 * <li>{@link PrecedenceConstraintWithGap}</li>
 * <li>{@link UnaryConstraint}</li>
 * <li>{@link MaxSpanConstraint}</li>
 * </ul>
 * </li>
 * <li>Utilisation du {@link Verifier} pour détecter les contraintes non
 * satisfaites</li>
 * </ul>
 *
 * Cette démo crée un ensemble d’activités, applique plusieurs contraintes
 * génériques
 * (certaines satisfaites, d’autres non), et affiche pour chacune le résultat
 * attendu.
 *
 * L’objectif est d’illustrer exactement comment la partie 6 doit être utilisée.
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart6_GenericConstraintsAndVerifier {

    /** Constructeur privé : classe non instanciable. */
    private DemoPart6_GenericConstraintsAndVerifier() {
    }

    /**
     * Point d'entrée de la démonstration.
     *
     * @param args arguments de ligne de commande (ignorés ici)
     */
    public static void main(String[] args) {

        System.out.println("=== Démo Partie 6 — Contraintes génériques & Verifier ===");

        // ---------------------------------------------------------------------
        // 1) Déclaration des activités (noms explicites + durées)
        // ---------------------------------------------------------------------
        Activity activityPrepare = new Activity("Préparer le matériel", 10);
        Activity activityCheck = new Activity("Vérifier l'installation", 5);
        Activity activityStart = new Activity("Démarrer le système", 7);

        System.out.println("\n--- Activités utilisées ---");
        System.out.println("• " + activityPrepare.getDescription() + " (durée = 10)");
        System.out.println("• " + activityCheck.getDescription() + " (durée = 5)");
        System.out.println("• " + activityStart.getDescription() + " (durée = 7)");

        // ---------------------------------------------------------------------
        // 2) Définition des contraintes génériques
        // ---------------------------------------------------------------------
        Set<Constraint> constraints = new HashSet<>();

        // 2.1) Contrainte : Préparer le matériel doit précéder Vérifier installation
        Constraint constraintPrepareBeforeCheck = new PrecedenceConstraint(activityPrepare, activityCheck);
        constraints.add(constraintPrepareBeforeCheck);

        // 2.2) Contrainte : Vérifier installation meet Démarrer système
        Constraint constraintMeetCheckStart = new MeetConstraint(activityCheck, activityStart);
        constraints.add(constraintMeetCheckStart);

        // 2.3) Contrainte : Préparer doit commencer EXACTEMENT à 0
        Constraint constraintPrepareStartAt0 = new UnaryConstraint(activityPrepare, 0, 0);
        constraints.add(constraintPrepareStartAt0);

        // 2.4) Contrainte MaxSpan : toutes les activités doivent tenir dans 40 minutes
        Set<Activity> allActivitiesSet = new HashSet<>();
        allActivitiesSet.add(activityPrepare);
        allActivitiesSet.add(activityCheck);
        allActivitiesSet.add(activityStart);

        Constraint constraintSpan40 = new MaxSpanConstraint(allActivitiesSet, 40);
        constraints.add(constraintSpan40);

        // 2.5) Contrainte gap : Préparer → Démarrer doit respecter un gap entre 5 et 30
        // minutes
        Constraint constraintGapPrepareToStart = new PrecedenceConstraintWithGap(activityPrepare, activityStart, 5, 30);
        constraints.add(constraintGapPrepareToStart);

        // ---------------------------------------------------------------------
        // 3) Création d’un ensemble de dates (planning testé)
        // ---------------------------------------------------------------------
        System.out.println("\n--- Planning testé ---");
        Map<Activity, Integer> planning = new HashMap<>();

        planning.put(activityPrepare, 0); // commence à 0 → OK pour UnaryConstraint
        planning.put(activityCheck, 10); // commence après Préparer mais pas en meet !
        planning.put(activityStart, 15); // commence après Check, mais gap Prepare→Start = 15 → OK

        System.out.println("Préparer le matériel   : début = 0, fin = 10");
        System.out.println("Vérifier installation  : début = 10, fin = 15");
        System.out.println("Démarrer le système    : début = 15, fin = 22");

        // ---------------------------------------------------------------------
        // 4) Vérification des contraintes
        // ---------------------------------------------------------------------
        System.out.println("\n--- Résultats attendus ---");
        System.out.println("• Precedence(Préparer → Vérifier) : [ATTENDU: true]");
        System.out.println("• Meet(Vérifier ↣ Démarrer)       : [ATTENDU: false]");
        System.out.println("• Unary(Préparer @ 0)             : [ATTENDU: true]");
        System.out.println("• MaxSpan ≤ 40 min                : [ATTENDU: true]");
        System.out.println("• Gap(Préparer → Démarrer [5,30]) : [ATTENDU: true]");

        System.out.println("\n--- Vérification réelle avec Verifier.unsatisfied() ---");

        Verifier verifier = new Verifier(constraints);
        Set<Constraint> notSatisfied = verifier.unsatisfied(planning);

        System.out.println("Contraintes non satisfaites retournées par Verifier = ");
        System.out.println(notSatisfied);

        System.out.println("\n[NOTE] Si la contrainte Meet est la seule listée → démo réussie !");
        System.out.println("[OK] Fin démo Partie 6");
    }
}

