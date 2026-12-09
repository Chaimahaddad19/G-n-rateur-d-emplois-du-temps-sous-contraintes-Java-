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
 * Démonstration pour la Partie 7 :
 * <ul>
 * <li>Génération aléatoire d’emplois du temps</li>
 * <li>Sélection du meilleur planning parmi N tirages</li>
 * <li>Évaluation du nombre de contraintes satisfaites</li>
 * </ul>
 *
 * <p>
 * Arguments optionnels :
 * <ul>
 * <li>args[0] : graine (seed) de type long</li>
 * <li>args[1] : nombre d’essais (nbTrials) de type int</li>
 * </ul>
 * Si aucun argument n’est fourni :
 * - une graine aléatoire est générée,
 * - nbTrials = 200.
 * </p>
 *
 * <p>
 * Cette démo illustre exactement comment fonctionne la classe
 * {@link RandomScheduler}, et comment le {@link Verifier} peut être utilisé
 * pour mesurer la qualité d’un planning.
 * </p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class DemoPart7_RandomScheduler {

    /** Constructeur privé : classe utilitaire. */
    private DemoPart7_RandomScheduler() {
    }

    /**
     * Point d’entrée principal de la démonstration.
     *
     * @param args
     *             Arguments optionnels : seed et nbTrials.
     */
    public static void main(String[] args) {

        System.out.println("=== Démo Partie 7 — RandomScheduler ===");

        // ---------------------------------------------------------------------
        // 1) Lecture des arguments (ou valeurs par défaut)
        // ---------------------------------------------------------------------
        long randomSeed = new Random().nextLong(); // seed aléatoire par défaut
        int numberOfTrials = 200; // 200 essais par défaut

        try {
            if (args.length >= 1) {
                randomSeed = Long.parseLong(args[0]);
            }
            if (args.length >= 2) {
                numberOfTrials = Integer.parseInt(args[1]);
            }
        } catch (NumberFormatException ignored) {
            // Si parsing impossible → valeurs par défaut conservées
        }

        System.out.println("Seed utilisée = " + randomSeed);
        System.out.println("Nombre d'essais = " + numberOfTrials);

        Random randomGenerator = new Random(randomSeed);
        RandomScheduler randomScheduler = new RandomScheduler(randomGenerator);

        // ---------------------------------------------------------------------
        // 2) Définition du jeu d'activités (avec noms clairs)
        // ---------------------------------------------------------------------
        Activity activityPrepare = new Activity("Préparer le matériel", 10);
        Activity activityTest = new Activity("Tester l'installation", 15);
        Activity activityLaunch = new Activity("Lancer le système", 8);

        Set<Activity> allActivities = new HashSet<>();
        allActivities.add(activityPrepare);
        allActivities.add(activityTest);
        allActivities.add(activityLaunch);

        System.out.println("\n--- Activités ---");
        System.out.println("• " + activityPrepare.getDescription() + " (10 min)");
        System.out.println("• " + activityTest.getDescription() + " (15 min)");
        System.out.println("• " + activityLaunch.getDescription() + " (8 min)");

        // ---------------------------------------------------------------------
        // 3) Contraintes utilisées pour évaluer chaque planning
        // ---------------------------------------------------------------------


        Set<Constraint> constraints = new HashSet<>();
        constraints.add(new PrecedenceConstraint(activityPrepare, activityTest)); // Préparer avant Tester
        constraints.add(new PrecedenceConstraint(activityTest, activityLaunch)); // Tester avant Lancer

        System.out.println("\n--- Contraintes utilisées ---");
        System.out.println("1) Préparer le matériel → Tester l'installation");
        System.out.println("2) Tester l'installation → Lancer le système");

        // ---------------------------------------------------------------------
        // 4) Bornes temporelles pour la génération
        // ---------------------------------------------------------------------
        int dateMin = 400;
        int dateMax = 480;

        System.out.println("\nLes horaires aléatoires seront choisis dans l’intervalle : "
                + dateMin + " à " + dateMax + ".");

        // ---------------------------------------------------------------------
        // 5) Génération du meilleur planning (sur N essais)
        // ---------------------------------------------------------------------
        System.out.println("\n--- Génération et sélection du meilleur planning ---");
        System.out.println("[ATTENDU] Le meilleur planning doit respecter les précédences si possible.");

        Map<Activity, Integer> bestSchedule = randomScheduler.generateSchedule(allActivities, constraints, dateMin,
                dateMax, numberOfTrials);

        // ---------------------------------------------------------------------
        // 6) Affichage du planning retenu
        // ---------------------------------------------------------------------
              System.out.println("\nMeilleur planning trouvé :");

        bestSchedule.entrySet().stream().sorted(Comparator.comparingInt(Map.Entry::getValue)) // trier par date de début
                .forEach(entry -> {
                    Activity act = entry.getKey();
                    int start = entry.getValue();
                    int end = start + act.getDuration();
                    System.out.println(" - " + act.getDescription()
                            + " : début=" + start + " fin=" + end);
                });

        // ---------------------------------------------------------------------
        // 7) Vérification finale : combien de contraintes NON satisfaites ?
        // ---------------------------------------------------------------------
        Verifier verifier = new Verifier(constraints);
        int numberUnsatisfied = verifier.unsatisfied(bestSchedule).size();

        System.out.println("\n--- Vérification du planning ---");
        System.out.println("Contraintes non satisfaites = " + numberUnsatisfied
                + " / " + constraints.size());
        System.out.println("[ATTENDU] Idéalement : 0 (mais pas garanti selon les essais).");

        System.out.println("\n[OK] Fin de la démonstration Partie 7");
    }
}

