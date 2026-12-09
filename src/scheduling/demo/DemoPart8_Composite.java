/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import java.util.*;

import scheduling.activities.*;
import scheduling.constraints.*;

/**
 * Démonstration pour la Partie 8 (optionnelle) :
 * <ul>
 * <li>Contraintes composites :
 * <ul>
 * <li>{@link NegationConstraint} : négation d’une contrainte</li>
 * <li>{@link DisjunctionConstraint} : disjonction de deux contraintes</li>
 * </ul>
 * </li>
 * </ul>
 *
 * <p>
 * Cette démo suppose que les classes de la partie 8 sont déjà implémentées :
 * <ul>
 * <li>{@code NegationConstraint}</li>
 * <li>{@code DisjunctionConstraint}</li>
 * </ul>
 * ainsi que les contraintes génériques de la partie 6 :
 * <ul>
 * <li>{@code PrecedenceConstraint}</li>
 * <li>{@code MeetConstraint}</li>
 * </ul>
 * </p>
 *
 * <p>
 * On illustre plusieurs scénarios en affichant, pour chaque contrainte
 * composite :
 * <ul>
 * <li>le résultat attendu,</li>
 * <li>le résultat réellement obtenu avec {@code isSatisfied(Map<...>)}.</li>
 * </ul>
 * </p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart8_Composite {

    /**
     * Constructeur privé : cette classe ne doit pas être instanciée.
     */
    private DemoPart8_Composite() {
    }

    /**
     * Point d'entrée de la démonstration.
     *
     * @param args arguments de la ligne de commande (ignorés ici)
     */
    public static void main(String[] args) {

        System.out.println("=== Démo Partie 8 — Contraintes composites ===");

        // ---------------------------------------------------------------------
        // 1) Définition de deux activités concrètes
        // ---------------------------------------------------------------------
        Activity activityFirst = new Activity("Préparer le document", 5);
        Activity activitySecond = new Activity("Envoyer le document", 5);

        System.out.println("\n--- Activités ---");
        System.out.println("• " + activityFirst.getDescription() + " (durée = "
                + activityFirst.getDuration() + ")");
        System.out.println("• " + activitySecond.getDescription() + " (durée = "
                + activitySecond.getDuration() + ")");

        // ---------------------------------------------------------------------
        // 2) Définition des contraintes de base
        // ---------------------------------------------------------------------
        // Contrainte de précédence : Préparer doit précéder Envoyer.
        Constraint precedenceConstraint = new PrecedenceConstraint(activityFirst, activitySecond);

        // Contrainte meet : Envoyer commence exactement quand Préparer finit.
        Constraint meetConstraint = new MeetConstraint(activityFirst, activitySecond);

        // Négation de la contrainte de précédence.
        Constraint negationOfPrecedence = new NegationConstraint(precedenceConstraint);

        // Disjonction : precedenceConstraint OR meetConstraint.
        Constraint disjunctionPrecedenceOrMeet = new DisjunctionConstraint(precedenceConstraint, meetConstraint);

        // On regroupe toutes les contraintes pour faciliter certains affichages.
        Set<Constraint> allConstraints = new HashSet<>();
        allConstraints.add(precedenceConstraint);
        allConstraints.add(meetConstraint);
        allConstraints.add(negationOfPrecedence);
        allConstraints.add(disjunctionPrecedenceOrMeet);

        System.out.println("\n--- Contraintes ---");
        System.out.println("1) PrecedenceConstraint      : Préparer le document → Envoyer le document");
        System.out.println("2) MeetConstraint            : fin(Préparer) == début(Envoyer)");
        System.out.println("3) NegationConstraint        : NON(PrecedenceConstraint)");
        System.out.println("4) DisjunctionConstraint     : PrecedenceConstraint OR MeetConstraint");

        // ---------------------------------------------------------------------
        // 3) Scénarios d’emplois du temps
        // ---------------------------------------------------------------------
        // Pour chaque scénario, on donne :
        // - les dates de début,
        // - les résultats attendus pour chaque contrainte,
        // - puis les résultats obtenus.

        // ===================== SCÉNARIO 1 =====================
        System.out.println("\n============================================================");
        System.out.println("SCÉNARIO 1 : ordre parfait avec meet");
        System.out.println("Préparer : début = 0,  fin = 5");
        System.out.println("Envoyer  : début = 5,  fin = 10");
        System.out.println("→ Precedence : vrai, Meet : vrai");
        System.out.println("  Negation(Precedence) : faux, Disjunction(Precedence, Meet) : vrai");
        System.out.println("============================================================");

        Map<Activity, Integer> scheduleScenario1 = new HashMap<>();
        scheduleScenario1.put(activityFirst, 0);
        scheduleScenario1.put(activitySecond, 5);

        for (Constraint constraint : allConstraints) {
            boolean satisfied = constraint.isSatisfied(scheduleScenario1);
            System.out.println(constraint.getClass().getSimpleName()
                    + " -> " + satisfied);
        }

        // ===================== SCÉNARIO 2 =====================
        System.out.println("\n============================================================");
        System.out.println("SCÉNARIO 2 : Envoyer commence trop tôt");
        System.out.println("Préparer : début = 0,  fin = 5");
        System.out.println("Envoyer  : début = 3,  fin = 8");
        System.out.println("→ Precedence : faux, Meet : faux");
        System.out.println("  Negation(Precedence) : vrai, Disjunction(Precedence, Meet) : faux");
        System.out.println("============================================================");

        Map<Activity, Integer> scheduleScenario2 = new HashMap<>();
        scheduleScenario2.put(activityFirst, 0);
        scheduleScenario2.put(activitySecond, 3);

        for (Constraint constraint : allConstraints) {
            boolean satisfied = constraint.isSatisfied(scheduleScenario2);
            System.out.println(constraint.getClass().getSimpleName()
                    + " -> " + satisfied);
        }

        // ===================== SCÉNARIO 3 =====================
        System.out.println("\n============================================================");
        System.out.println("SCÉNARIO 3 : Precedence vraie, mais pas meet");
        System.out.println("Préparer : début = 0,  fin = 5");
        System.out.println("Envoyer  : début = 10, fin = 15");
        System.out.println("→ Precedence : vrai, Meet : faux");
        System.out.println("  Negation(Precedence) : faux, Disjunction(Precedence, Meet) : vrai");
        System.out.println("============================================================");

        Map<Activity, Integer> scheduleScenario3 = new HashMap<>();
        scheduleScenario3.put(activityFirst, 0);
        scheduleScenario3.put(activitySecond, 10);

        for (Constraint constraint : allConstraints) {
            boolean satisfied = constraint.isSatisfied(scheduleScenario3);
            System.out.println(constraint.getClass().getSimpleName()
                    + " -> " + satisfied);
        }

        // ---------------------------------------------------------------------
        // 4) Remarque finale
        // ---------------------------------------------------------------------
        System.out.println("\n[NOTE]");
        System.out.println(" - NegationConstraint est satisfaite exactement lorsque");
        System.out.println("   la contrainte niée NE l'est pas.");
        System.out.println(" - DisjunctionConstraint est satisfaite si AU MOINS");
        System.out.println("   une des deux contraintes sous-jacentes est satisfaite.");
        System.out.println("\n[OK] Fin démo Partie 8");
    }
}

