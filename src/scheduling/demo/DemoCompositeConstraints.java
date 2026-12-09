/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import java.util.HashMap;
import java.util.Map;

import scheduling.activities.*;
import scheduling.constraints.*;

/**
 * Démonstrations rapides des contraintes composites (Partie 8).
 * <p>
 * Cette démo illustre :
 * </p>
 * <ul>
 * <li>{@link PrecedenceConstraint} : une activité doit précéder une autre</li>
 * <li>{@link MeetConstraint} : une activité commence exactement quand l'autre
 * finit</li>
 * <li>{@link NegationConstraint} : négation d'une autre contrainte</li>
 * <li>{@link DisjunctionConstraint} : disjonction logique de deux
 * contraintes</li>
 * </ul>
 *
 * <p>
 * On utilise un petit scénario du matin :
 * « Se lever », « Petit-déjeuner », « Aller au cours ».
 * </p>
 *
 * <p>
 * Pour chaque cas testé, le programme affiche :
 * <ul>
 * <li>les dates de début retenues pour chaque activité ;</li>
 * <li>les valeurs attendues pour C1 (precedence), C2 (meet), ¬C1 et (C1 V C2)
 * ;</li>
 * <li>les valeurs réellement obtenues via {@code isSatisfied}.</li>
 * </ul>
 * </p>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public final class DemoCompositeConstraints {

    /**
     * Point d'entrée de la démo des contraintes composites.
     *
     * @param args arguments de la ligne de commande (ignorés ici)
     */
    public static void main(String[] args) {
        System.out.println("=== Démo Partie 8 — Contraintes composites (demo rapide) ===");

        // ---------------------------------------------------------------------
        // 1) Définition des activités (scénario du matin)
        // ---------------------------------------------------------------------
        Activity activityWakeUp = new Activity("Se lever", 5);
        Activity activityBreakfast = new Activity("Petit-déjeuner", 15);
        Activity activityGoToClass = new Activity("Aller au cours", 10);

        System.out.println("\n--- Activités ---");
        System.out.println("• " + activityWakeUp.getDescription() + " (durée = " + activityWakeUp.getDuration() + ")");
        System.out.println(
                "• " + activityBreakfast.getDescription() + " (durée = " + activityBreakfast.getDuration() + ")");
        System.out.println(
                "• " + activityGoToClass.getDescription() + " (durée = " + activityGoToClass.getDuration() + ")");

        // ---------------------------------------------------------------------
        // 2) Contraintes de base et contraintes composites
        // ---------------------------------------------------------------------
        // C1 : Se lever avant Petit-déjeuner (precedence)
        Constraint precedenceWakeBeforeBreakfast = new PrecedenceConstraint(activityWakeUp, activityBreakfast);

        // C2 : Petit-déjeuner meet Aller au cours
        // (le cours commence exactement quand le petit-déjeuner se termine)
        Constraint meetBreakfastAndClass = new MeetConstraint(activityBreakfast, activityGoToClass);

        // ¬C1 : négation de la contrainte de précédence
        Constraint negationOfPrecedence = new NegationConstraint(precedenceWakeBeforeBreakfast);

        // C1 V C2 : disjonction entre la précédence et le meet
        Constraint disjunctionPrecedenceOrMeet = new DisjunctionConstraint(precedenceWakeBeforeBreakfast,
                meetBreakfastAndClass);

        System.out.println("\n--- Contraintes ---");
        System.out.println("C1  : Precedence(Se lever → Petit-déjeuner)");
        System.out.println("C2  : Meet(Petit-déjeuner ↣ Aller au cours)");
        System.out.println("¬C1 : NegationConstraint(C1)");
        System.out.println("C1VC2 : DisjunctionConstraint(C1, C2)");

        // Map commune pour les différents scénarios
        Map<Activity, Integer> schedule = new HashMap<>();

        // =====================================================================
        // CAS 1 : C1 vraie, C2 fausse
        // =====================================================================
        System.out.println("\n============================================================");
        System.out.println("CAS 1 : C1 vraie, C2 fausse");
        System.out.println("Se lever        : début = 0,  fin = 5");
        System.out.println("Petit-déjeuner  : début = 10, fin = 25");
        System.out.println("Aller au cours  : début = 40, fin = 50");
        System.out.println("→ ATTENDU :");
        System.out.println("   C1  (precedence)        = true");
        System.out.println("   C2  (meet)              = false");
        System.out.println("   ¬C1 (negation)          = false");
        System.out.println("   (C1VC2) (disjunction)   = true");
        System.out.println("============================================================");

        schedule.clear();
        schedule.put(activityWakeUp, 0);
        schedule.put(activityBreakfast, 10); // commence après la fin du réveil → C1 vraie
        schedule.put(activityGoToClass, 40); // ne commence pas en meet avec le petit-déj → C2 fausse

        boolean c1_case1 = precedenceWakeBeforeBreakfast.isSatisfied(schedule);
        boolean c2_case1 = meetBreakfastAndClass.isSatisfied(schedule);
        boolean notC1_case1 = negationOfPrecedence.isSatisfied(schedule);
        boolean disj_case1 = disjunctionPrecedenceOrMeet.isSatisfied(schedule);

        System.out.println("Résultats obtenus :");
        System.out.println("  C1      = " + c1_case1);
        System.out.println("  C2      = " + c2_case1);
        System.out.println("  ¬C1     = " + notC1_case1);
        System.out.println("  (C1VC2) = " + disj_case1);

        // =====================================================================
        // CAS 2 : C1 fausse, C2 vraie
        // =====================================================================
        System.out.println("\n============================================================");
        System.out.println("CAS 2 : C1 fausse, C2 vraie");
        System.out.println("Se lever        : début = 10, fin = 15");
        System.out.println("Petit-déjeuner  : début = 10, fin = 25");
        System.out.println("Aller au cours  : début = 25, fin = 35");
        System.out.println("→ ATTENDU :");
        System.out.println("   C1  (precedence)        = false  (Se lever ne précède pas le petit-déj)");
        System.out.println("   C2  (meet)              = true   (cours commence à la fin du petit-déj)");
        System.out.println("   ¬C1 (negation)          = true");
        System.out.println("   (C1VC2) (disjunction)   = true");
        System.out.println("============================================================");

        schedule.clear();
        schedule.put(activityWakeUp, 10); // commence en même temps que le petit-déj → C1 fausse
        schedule.put(activityBreakfast, 10); // 10..25
        schedule.put(activityGoToClass, 25); // commence exactement à la fin du petit-déj → C2 vraie

        boolean c1_case2 = precedenceWakeBeforeBreakfast.isSatisfied(schedule);
        boolean c2_case2 = meetBreakfastAndClass.isSatisfied(schedule);
        boolean notC1_case2 = negationOfPrecedence.isSatisfied(schedule);
        boolean disj_case2 = disjunctionPrecedenceOrMeet.isSatisfied(schedule);

        System.out.println("Résultats obtenus :");
        System.out.println("  C1      = " + c1_case2);
        System.out.println("  C2      = " + c2_case2);
        System.out.println("  ¬C1     = " + notC1_case2);
        System.out.println("  (C1VC2) = " + disj_case2);

        // =====================================================================
        // CAS 3 : C1 fausse, C2 fausse
        // =====================================================================
        System.out.println("\n============================================================");
        System.out.println("CAS 3 : C1 fausse, C2 fausse");
        System.out.println("Se lever        : début = 10, fin = 15");
        System.out.println("Petit-déjeuner  : début = 10, fin = 25");
        System.out.println("Aller au cours  : début = 26, fin = 36");
        System.out.println("→ ATTENDU :");
        System.out.println("   C1  (precedence)        = false");
        System.out.println("   C2  (meet)              = false");
        System.out.println("   ¬C1 (negation)          = true");
        System.out.println("   (C1VC2) (disjunction)   = false");
        System.out.println("============================================================");

        schedule.clear();
        schedule.put(activityWakeUp, 10); // toujours pas avant le petit-déj
        schedule.put(activityBreakfast, 10); // 10..25
        schedule.put(activityGoToClass, 26); // commence après 25 → pas un meet exact

        boolean c1_case3 = precedenceWakeBeforeBreakfast.isSatisfied(schedule);
        boolean c2_case3 = meetBreakfastAndClass.isSatisfied(schedule);
        boolean notC1_case3 = negationOfPrecedence.isSatisfied(schedule);
        boolean disj_case3 = disjunctionPrecedenceOrMeet.isSatisfied(schedule);

        System.out.println("Résultats obtenus :");
        System.out.println("  C1      = " + c1_case3);
        System.out.println("  C2      = " + c2_case3);
        System.out.println("  ¬C1     = " + notC1_case3);
        System.out.println("  (C1VC2) = " + disj_case3);

        System.out.println("\n[OK] Fin démo DemoCompositeConstraints (Partie 8)");
    }
}

