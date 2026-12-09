/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

import scheduling.activities.*;
import scheduling.factoredconstraints.*;
import scheduling.factoredtopologicalsort.*;

import java.util.*;

/**
 * Démonstration pour la Partie 5 du fil rouge :
 * <ul>
 * <li>Utilisation des contraintes factorisées :
 * <ul>
 * <li>{@link scheduling.factoredconstraints.PrecedenceConstraint}</li>
 * <li>{@link scheduling.factoredconstraints.MeetConstraint}</li>
 * <li>{@link scheduling.factoredconstraints.PrecedenceConstraintWithGap}</li>
 * </ul>
 * </li>
 * <li>Tri topologique et planification au plus tôt avec
 * {@link scheduling.factoredtopologicalsort.TopologicalSorter}</li>
 * </ul>
 * <p>
 * Cette démo illustre :
 * <ul>
 * <li>Le comportement de chaque type de contrainte sur des exemples
 * simples,</li>
 * <li>Plusieurs cas de test (satisfaits / non satisfaits) en affichant le
 * résultat attendu,</li>
 * <li>La construction d'un ordre topologique et d'un planning cohérent avec les
 * contraintes.</li>
 * </ul>
 * </p>
 * 
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart5_Factored {

    /**
     * Constructeur privé : cette classe ne doit pas être instanciée.
     * <p>
     * Elle ne contient qu'une méthode {@code main} utilisée comme point d'entrée.
     * </p>
     */
    private DemoPart5_Factored() {
    }

    /**
     * Point d'entrée de la démonstration de la Partie 5.
     *
     * @param args arguments de la ligne de commande (ignorés ici)
     */
    public static void main(String[] args) {

        System.out.println("=== Démo Partie 5 — Contraintes factorisées ===");

        // =====================================================================
        // 1) Exemple simple : deux activités (échauffement + séance de sport)
        // =====================================================================
        // On définit deux activités avec des durées explicites.
        Activity activityWarmUp = new Activity("Échauffement", 10); // 10 minutes
        Activity activitySport = new Activity("Séance de sport", 5); // 5 minutes

        // Contrainte de précédence factorisée :
        // activityWarmUp doit se terminer au plus tard au moment où activitySport
        // commence.
        PrecedenceConstraint constraintWarmUpBeforeSport = new PrecedenceConstraint(activityWarmUp, activitySport);

        // Contrainte "meet" factorisée :
        // activitySport doit commencer exactement quand activityWarmUp se termine.
        MeetConstraint constraintMeetWarmUpAndSport = new MeetConstraint(activityWarmUp, activitySport);

        // Contrainte de précédence avec délai factorisée :
        // activitySport doit commencer entre 2 et 30 minutes après la fin de
        // activityWarmUp.
        PrecedenceConstraintWithGap constraintGapWarmUpToSport = new PrecedenceConstraintWithGap(activityWarmUp,
                activitySport, 2, 30);

        System.out.println();
        System.out.println("------------------------------------------------------------");
        System.out.println("[1] Tests des contraintes factorisées sur Échauffement(10) et Séance de sport(5)");
        System.out.println("Rappel : isSatisfied(dateDébutÉchauffement, dateDébutSport)");
        System.out.println("------------------------------------------------------------");

        // ---------------------------------------------------------------------
        // 1.1) Tests sur PrecedenceConstraint
        // ---------------------------------------------------------------------
        System.out.println("\n[1.1] PrecedenceConstraint (Échauffement doit précéder la Séance de sport)");

        // Cas 1 : Échauffement 0..10, Sport 10..15 → sport commence juste après →
        // contrainte satisfaite
        System.out.println(
                "[ATTENDU: true]  Échauffement: 0..10, Sport: 10..15 (sport commence à la fin de l'échauffement)");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport.isSatisfied(0, 10));

        // Cas 2 : Échauffement 0..10, Sport 9..14 → sport commence avant la fin →
        // contrainte NON satisfaite
        System.out.println(
                "[ATTENDU: false] Échauffement: 0..10, Sport:  9..14 (sport commence avant la fin de l'échauffement)");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport.isSatisfied(0, 9));

        // Cas 3 : Échauffement 5..15, Sport 20..25 → sport commence plus tard →
        // contrainte satisfaite
        System.out.println("[ATTENDU: true]  Échauffement: 5..15, Sport: 20..25 (sport commence après l'échauffement)");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport.isSatisfied(5, 20));

        // ---------------------------------------------------------------------
        // 1.2) Tests sur MeetConstraint
        // ---------------------------------------------------------------------
        System.out.println("\n[1.2] MeetConstraint (fin de l'Échauffement == début de la Séance de sport)");

        // Cas 1 : fin échauffement = 10, début sport = 10 → meet OK
        System.out.println("[ATTENDU: true]  fin(Échauffement)=10, début(Sport)=10 → meet exact");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpAndSport.isSatisfied(0, 10));

        // Cas 2 : fin échauffement = 10, début sport = 9 → sport commence trop tôt →
        // meet NON satisfait
        System.out.println("[ATTENDU: false] fin(Échauffement)=10, début(Sport)= 9 → sport commence trop tôt");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpAndSport.isSatisfied(0, 9));

        // Cas 3 : fin échauffement = 12, début sport = 12 → meet OK
        System.out.println("[ATTENDU: true]  fin(Échauffement)=12, début(Sport)=12 → meet exact à un autre horaire");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpAndSport.isSatisfied(2, 12));

        // ---------------------------------------------------------------------
        // 1.3) Tests sur PrecedenceConstraintWithGap
        // ---------------------------------------------------------------------
        System.out.println("\n[1.3] PrecedenceConstraintWithGap (gap entre 2 et 30 minutes)");

        System.out.println(
                "Délai autorisé entre la fin de l'Échauffement et le début de la Séance de sport : [2 ; 30] minutes.");

        // Rappel : gap = début(Sport) - fin(Échauffement)

        // Cas 1 : Échauffement 0..10, Sport 14..19 → gap = 4 → dans [2,30] → contrainte
        // satisfaite
        System.out.println("[ATTENDU: true]  gap = 4 (Sport commence 4 minutes après la fin de l'Échauffement)");
        System.out.println("  Résultat = " +
                constraintGapWarmUpToSport.isSatisfied(0, 14));

        // Cas 2 : Échauffement 0..10, Sport 11..16 → gap = 1 → trop court → NON
        // satisfait
        System.out.println("[ATTENDU: false] gap = 1 (trop court, strictement inférieur à 2)");
        System.out.println("  Résultat = " +
                constraintGapWarmUpToSport.isSatisfied(0, 11));

        // Cas 3 : Échauffement 0..10, Sport 50..55 → gap = 40 → trop long → NON
        // satisfait
        System.out.println("[ATTENDU: false] gap = 40 (trop long, strictement supérieur à 30)");
        System.out.println("  Résultat = " +
                constraintGapWarmUpToSport.isSatisfied(0, 50));

        System.out.println();
        System.out.println("------------------------------------------------------------");
        System.out.println("[2] Mini problème à 3 activités : Échauffement → Sport → Étirements");
        System.out.println("------------------------------------------------------------");

        // =====================================================================
        // 2) Mini problème à 3 activités : échauffement → sport → étirements
        // =====================================================================

        // Troisième activité : étirements après la séance de sport
        Activity activityStretching = new Activity("Étirements", 8); // 8 minutes

        // Contrainte : Échauffement doit précéder Sport
        PrecedenceConstraint constraintWarmUpBeforeSport_2 = new PrecedenceConstraint(activityWarmUp, activitySport);

        // Contrainte : Sport doit précéder Étirements
        PrecedenceConstraint constraintSportBeforeStretching = new PrecedenceConstraint(activitySport,
                activityStretching);

        // Contrainte : Échauffement meet Sport (sport commence exactement à la fin de
        // l'échauffement)
        MeetConstraint constraintMeetWarmUpSport_2 = new MeetConstraint(activityWarmUp, activitySport);

        // ------------------------ Cas 1 ------------------------------
        System.out.println("\nCas 1 : horaires cohérents pour les trois activités");
        System.out.println("Échauffement : début=0,  fin=10");
        System.out.println("Sport        : début=10, fin=15");
        System.out.println("Étirements   : début=15, fin=23");

        System.out.println("[ATTENDU: true]  Échauffement -> Sport");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport_2.isSatisfied(0, 10));

        System.out.println("[ATTENDU: true]  Sport -> Étirements");
        System.out.println("  Résultat = " +
                constraintSportBeforeStretching.isSatisfied(10, 15));

        System.out.println("[ATTENDU: true]  Échauffement meet Sport");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpSport_2.isSatisfied(0, 10));

        // ------------------------ Cas 2 ------------------------------
        System.out.println("\nCas 2 : Sport commence trop tôt par rapport à l'Échauffement");
        System.out.println("Échauffement : début=0,  fin=10");
        System.out.println("Sport        : début=9,  fin=14");
        System.out.println("Étirements   : début=20, fin=28");

        System.out.println("[ATTENDU: false] Échauffement -> Sport (Sport commence avant la fin de l'Échauffement)");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport_2.isSatisfied(0, 9));

        System.out.println("[ATTENDU: true]  Sport -> Étirements");
        System.out.println("  Résultat = " +
                constraintSportBeforeStretching.isSatisfied(9, 20));

        System.out.println("[ATTENDU: false] Échauffement meet Sport (les horaires ne coïncident pas)");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpSport_2.isSatisfied(0, 9));

        // ------------------------ Cas 3 ------------------------------
        System.out.println("\nCas 3 : Étirements commencent trop tôt par rapport au Sport");
        System.out.println("Échauffement : début=0,  fin=10");
        System.out.println("Sport        : début=10, fin=15");
        System.out.println("Étirements   : début=12, fin=20");

        System.out.println("[ATTENDU: true]  Échauffement -> Sport");
        System.out.println("  Résultat = " +
                constraintWarmUpBeforeSport_2.isSatisfied(0, 10));

        System.out.println("[ATTENDU: false] Sport -> Étirements (Étirements commencent avant la fin du Sport)");
        System.out.println("  Résultat = " +
                constraintSportBeforeStretching.isSatisfied(10, 12));

        System.out.println("[ATTENDU: true]  Échauffement meet Sport");
        System.out.println("  Résultat = " +
                constraintMeetWarmUpSport_2.isSatisfied(0, 10));

        System.out.println();
        System.out.println("------------------------------------------------------------");
        System.out.println("[3] Tri topologique et planification (version factored, Partie 5)");
        System.out.println("------------------------------------------------------------");

        // =====================================================================
        // 3) Tri topologique et planning (version factorisée, Partie 5)
        // =====================================================================

        // Ensemble des activités concernées par le problème global.
        HashSet<Activity> allActivities = new HashSet<>();
        allActivities.add(activityWarmUp);
        allActivities.add(activitySport);
        allActivities.add(activityStretching);

        // Ensemble des contraintes de précédence à donner au TopologicalSorter.
        HashSet<PrecedenceConstraint> allPrecedenceConstraints = new HashSet<>();
        allPrecedenceConstraints.add(new PrecedenceConstraint(activityWarmUp, activitySport));
        allPrecedenceConstraints.add(new PrecedenceConstraint(activitySport, activityStretching));

        // Création du tri topologique (version factored).
        TopologicalSorter topologicalSorter = new TopologicalSorter();

        // Appel de la méthode bruteForceSort :
        // - renvoie un ordre d'activités respectant toutes les contraintes,
        // - ou null si aucune solution n'existe (cycle dans le graphe).
        System.out.println("\nOrdre topologique attendu (un exemple possible) :");
        System.out.println("  Échauffement → Séance de sport → Étirements");

        ArrayList<Activity> topologicalOrder = topologicalSorter.bruteForceSort(allActivities,
                allPrecedenceConstraints);

        System.out.println("Ordre topologique obtenu = " + topologicalOrder);

        // Construction d'un planning au plus tôt en utilisant cet ordre.
        int startTime = 400; // par exemple, minute 400 de la journée
        System.out.println("\nPlanning au plus tôt, avec début de la première activité à " + startTime);

        HashMap<Activity, Integer> schedule = topologicalSorter.schedule(allActivities, allPrecedenceConstraints,
                startTime);

        // Affichage des horaires pour chaque activité dans l'ordre topologique calculé.
        for (Activity activity : topologicalOrder) {
            int activityStart = schedule.get(activity);
            int activityEnd = activityStart + activity.getDuration();
            System.out.println(" - " + activity.getDescription()
                    + " : début = " + activityStart
                    + ", fin = " + activityEnd);
        }

        System.out.println("\n[OK] Fin démo Partie 5");
    }
}

