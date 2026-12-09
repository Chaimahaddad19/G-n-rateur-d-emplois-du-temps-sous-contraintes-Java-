package scheduling;

import java.util.*;

import scheduling.activities.*;
import scheduling.constraints.*;
import scheduling.solvers.*;

/**
 * App : exemple concret de génération d'un emploi du temps complet
 * à partir d'activités et de contraintes.
 *
 * <p>
 * Cette classe illustre l'utilisation combinée :
 * </p>
 * <ul>
 * <li>des activités ({@link Activity})</li>
 * <li>des contraintes génériques ({@code scheduling.constraints.*})</li>
 * <li>du solveur aléatoire {@link RandomScheduler}</li>
 * <li>du vérificateur {@link Verifier}</li>
 * </ul>
 *
 * <p>
 * Scénario choisi : une journée type d'étudiant (lundi) avec :
 * </p>
 * <ul>
 * <li>Se lever</li>
 * <li>Petit-déjeuner</li>
 * <li>Aller à la fac</li>
 * <li>Cours de POO</li>
 * <li>Pause déjeuner</li>
 * <li>TD de maths</li>
 * <li>Retour à la maison</li>
 * <li>Révisions du jour</li>
 * </ul>
 *
 * <p>
 * On définit ensuite des contraintes (ordre, horaires, durée globale)
 * et on demande à {@link RandomScheduler} de chercher un planning qui
 * les respecte le mieux possible dans une plage horaire donnée.
 * </p>
 *
 * <p>
 * Utilisation :
 * </p>
 * 
 * <pre>
 *   java scheduling.App
 * </pre>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public final class App {

    /**
     * Constructeur privé : cette classe ne doit pas être instanciée.
     */
    private App() {
    }

    /**
     * Point d'entrée principal de l'exemple concret.
     *
     * @param args ignorés
     */
    public static void main(String[] args) {

        // ============================================================
        // 1) Présentation générale
        // ============================================================
        System.out.println("============================================================");
        System.out.println("=== App — Exemple concret de génération d'emploi du temps ===");
        System.out.println("============================================================\n");

        System.out.println("Scénario : une journée type d'étudiant (lundi).");
        System.out.println("Unités de temps : minutes depuis minuit (ex : 8h00 = 480).");

        // ============================================================
        // 2) Définition des activités de la journée
        // ============================================================
        // Chaque activité a une description et une durée (en minutes).

        Activity activityWakeUp = new Activity("Se lever", 20); // 20 min
        Activity activityBreakfast = new Activity("Petit-déjeuner", 20); // 20 min
        Activity activityGoToUni = new Activity("Aller à la fac", 30); // 30 min
        Activity activityOOPLecture = new Activity("Cours de POO", 120); // 2h
        Activity activityLunchBreak = new Activity("Pause déjeuner", 60); // 1h
        Activity activityMathTD = new Activity("TD de maths", 120); // 2h
        Activity activityGoHome = new Activity("Retour à la maison", 30); // 30 min
        Activity activityRevision = new Activity("Révisions du jour", 90); // 1h30

        // Ensemble de toutes les activités à planifier
        Set<Activity> activities = new HashSet<>();
        activities.add(activityWakeUp);
        activities.add(activityBreakfast);
        activities.add(activityGoToUni);
        activities.add(activityOOPLecture);
        activities.add(activityLunchBreak);
        activities.add(activityMathTD);
        activities.add(activityGoHome);
        activities.add(activityRevision);

        System.out.println("\n--- Activités de la journée ---");
        for (Activity a : activities) {
            System.out.println("• " + a.getDescription() + " (durée = " + a.getDuration() + " min)");
        }

        // ============================================================
        // 3) Définition des contraintes génériques
        // ============================================================
        // On va combiner plusieurs types de contraintes :
        // - PrecedenceConstraint
        // - MeetConstraint
        // - UnaryConstraint
        // - MaxSpanConstraint
        // - PrecedenceConstraintWithGap

        Set<Constraint> constraints = new HashSet<>();

        // ------------------------------------------------------------
        // 3.1) Contraintes de précédence (ordre logique de la journée)
        // ------------------------------------------------------------
        // Se lever -> Petit-déjeuner -> Aller à la fac -> Cours POO -> Pause déjeuner
        // -> TD de maths -> Retour à la maison -> Révisions

        constraints.add(new PrecedenceConstraint(activityWakeUp, activityBreakfast));
        constraints.add(new PrecedenceConstraint(activityBreakfast, activityGoToUni));
        constraints.add(new PrecedenceConstraint(activityGoToUni, activityOOPLecture));
        constraints.add(new PrecedenceConstraint(activityOOPLecture, activityLunchBreak));
        constraints.add(new PrecedenceConstraint(activityLunchBreak, activityMathTD));
        constraints.add(new PrecedenceConstraint(activityMathTD, activityGoHome));
        constraints.add(new PrecedenceConstraint(activityGoHome, activityRevision));

        // ------------------------------------------------------------
        // 3.2) Contrainte Meet : le cours de POO finit quand la pause déjeuner commence
        // ------------------------------------------------------------
        // Ici, on impose que la pause déjeuner commence exactement à la fin du cours de
        // POO.
        constraints.add(new MeetConstraint(activityOOPLecture, activityLunchBreak));

        // ------------------------------------------------------------
        // 3.3) Contraintes Unary : fixent des fenêtres de démarrage
        // ------------------------------------------------------------
        // On fixe des créneaux "raisonnables" pour certaines activités :
        //
        // - Se lever : entre 7h00 (420) et 8h00 (480)
        // - Cours de POO : entre 8h30 (510) et 10h00 (600)
        // - TD de maths : entre 14h00 (840) et 16h00 (960)

        constraints.add(new UnaryConstraint(activityWakeUp, 420, 480));
        constraints.add(new UnaryConstraint(activityOOPLecture, 510, 600));
        constraints.add(new UnaryConstraint(activityMathTD, 840, 960));

        // ------------------------------------------------------------
        // 3.4) MaxSpanConstraint : journée entre 7h et 20h max
        // ------------------------------------------------------------
        // On impose que l'ensemble des activités de la journée tienne dans un
        // "intervalle global" d'au plus 13 heures (de 7h à 20h ≈ 780 min).
        // Pour simplifier, on met maxSpan = 13 * 60 = 780 minutes.
        constraints.add(new MaxSpanConstraint(activities, 13 * 60));

        // ------------------------------------------------------------
        // 3.5) PrecedenceConstraintWithGap :
        // Temps libre minimum entre retour à la maison et révisions
        // ------------------------------------------------------------
        // On impose, par exemple :
        // - au moins 30 minutes entre la fin du retour à la maison
        // et le début des révisions (pause, goûter, souffler)
        // - au plus 3 heures d'écart (sinon on décale trop tard)
        constraints.add(new PrecedenceConstraintWithGap(
                activityGoHome,
                activityRevision,
                30, // gapMin
                3 * 60 // gapMax = 180 minutes
        ));

        System.out.println("\n--- Contraintes définies ---");
        System.out.println("• Ordre logique (precedence) pour toute la journée");
        System.out.println("• Meet : fin du cours de POO == début de la pause déjeuner");
        System.out.println("• Unary : créneaux de départ pour Se lever, Cours de POO, TD de maths");
        System.out.println("• MaxSpan : toute la journée tient dans un intervalle de 13h");
        System.out.println("• Gap : 30 à 180 min entre Retour à la maison et Révisions");

        // ============================================================
        // 4) Paramètres de génération du planning
        // ============================================================
        // On choisit une fenêtre horaire globale (par ex. entre 7h et 22h).
        // Les instants sont en minutes depuis minuit.
        int minDate = 7 * 60; // 7h00 = 420
        int maxDate = 22 * 60; // 22h00 = 1320

        // Nombre d'essais aléatoires pour le RandomScheduler
        int numberOfTrials = 500;

        // Graine pour Random (fixée pour reproductibilité, mais on pourrait en choisir
        // une aléatoire)
        long seed = 123456L;

        System.out.println("\n--- Paramètres de génération ---");
        System.out.println("Fenêtre temporelle globale : " + minDate + " à " + maxDate + " (7h00 à 22h00)");
        System.out.println("Nombre d'essais (nbTrials) : " + numberOfTrials);
        System.out.println("Seed utilisée pour Random  : " + seed);

        // ============================================================
        // 5) Génération du planning avec RandomScheduler
        // ============================================================
        RandomScheduler randomScheduler = new RandomScheduler(new java.util.Random(seed));

        System.out.println("\n=== Génération du planning (RandomScheduler) ===");
        System.out.println("[ATTENDU] Le planning doit respecter autant de contraintes que possible.");

        // Appel au générateur :
        // - activities : ensemble des activités
        // - constraints : contraintes à essayer de satisfaire
        // - minDate, maxDate : bornes temporelles
        // - numberOfTrials : nombre d'essais aléatoires
        Map<Activity, Integer> schedule = randomScheduler.generateSchedule(activities, constraints, minDate, maxDate,
                numberOfTrials);

        // ============================================================
        // 6) Affichage du planning final
        // ============================================================
        System.out.println("\n--- Emploi du temps proposé ---");

        // On trie les activités par heure de début avant de les afficher.
        schedule.entrySet().stream()
                .sorted(Comparator.comparingInt(Map.Entry::getValue))
                .forEach(entry -> {
                    Activity act = entry.getKey();
                    int start = entry.getValue();
                    int end = start + act.getDuration();

                    // Conversion simple en "HH:MM" pour plus de lisibilité
                    String startStr = minutesToTime(start);
                    String endStr = minutesToTime(end);

                    System.out.println(" - " + act.getDescription()
                            + " : " + startStr + " → " + endStr
                            + " (durée " + act.getDuration() + " min)");
                });

        // ============================================================
        // 7) Vérification des contraintes avec Verifier
        // ============================================================
        System.out.println("\n=== Vérification des contraintes (Verifier) ===");
        Verifier verifier = new Verifier(constraints);

        // Ensemble des contraintes non satisfaites pour ce planning
        Set<Constraint> unsatisfied = verifier.unsatisfied(schedule);

        if (unsatisfied.isEmpty()) {
            System.out.println("Toutes les contraintes sont satisfaites ");
        } else {
            System.out.println("Contraintes NON satisfaites : " + unsatisfied.size());
            for (Constraint c : unsatisfied) {
                System.out.println(" - " + c);
            }
        }

        System.out.println("\n=== Fin de l'exemple concret (App) ===");
    }

    /**
     * Convertit un nombre de minutes depuis minuit en chaîne "HH:MM".
     * <p>
     * Exemple : 480 → "08:00"
     * </p>
     *
     * @param minutes nombre de minutes depuis 00:00
     * @return une chaîne de la forme "HH:MM"
     */
    private static String minutesToTime(int minutes) {
        int h = minutes / 60;
        int m = minutes % 60;
        // Formatage avec zéro devant si besoin (ex : 8 → "08")
        return String.format("%02d:%02d", h, m);
    }
}

