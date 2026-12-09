package scheduling.solvers;

import java.util.*;
import scheduling.activities.*;
import scheduling.constraints.*;

/**
 * Générateur d'emplois du temps aléatoires.
 *
 * <p>Principe (partie 7) :
 * on tire aléatoirement une date de début pour chaque activité dans
 * l'intervalle {@code [minDate, maxDate]} puis on évalue le planning obtenu
 * au regard d'un ensemble de contraintes. En répétant ce tirage un certain
 * nombre de fois, on conserve le planning qui satisfait le plus de contraintes.</p>
 *
 * <p>Cette classe est volontairement simple : elle sert de point de départ
 * à des algorithmes plus avancés (recherche locale, métaheuristiques, etc.).</p>
 */
public class RandomScheduler {

    /**
     * Générateur pseudo-aléatoire utilisé pour tous les tirages.
     * Fourni par l'utilisateur afin de contrôler la reproductibilité (seed).
     */
    private  Random random;

    /**
     * Construit un planificateur aléatoire utilisant la source d'aléa donnée.
     *
     * @param random instance de {@link Random} à utiliser (non {@code null})
     * @throws NullPointerException si {@code random} vaut {@code null}
     */
    public RandomScheduler(Random random) {
        this.random = Objects.requireNonNull(random, "random must not be null");
    }

    /**
     * Génère un emploi du temps aléatoire.
     *
     * <p>Pour chaque activité de l'ensemble donné, on tire une date de début
     * aléatoire uniformément dans l'intervalle [minDate, maxDate], puis on
     * retourne une table associant chaque activité à sa date tirée.</p>
     *
     * @param activities ensemble des activités à planifier (non {@code null})
     * @param minDate    date minimale (incluse)
     * @param maxDate    date maximale (incluse)
     * @return une {@code Map<Activity, Integer>} représentant le planning généré
     * @throws NullPointerException     si {@code activities} vaut {@code null}
     * @throws IllegalArgumentException si {@code minDate > maxDate}
     */
    public Map<Activity, Integer> generateOneSchedule(Set<Activity> activities,
                                                      int minDate,
                                                      int maxDate) {
        Objects.requireNonNull(activities, "activities must not be null");
        if (minDate > maxDate) {
            throw new IllegalArgumentException("minDate must be <= maxDate");
        }

        Map<Activity, Integer> schedule = new HashMap<>();
        int dateRange = maxDate - minDate + 1;

        for (Activity act : activities) {
            int randomDate = minDate + this.random.nextInt(dateRange);
            schedule.put(act, randomDate);
        }

        return schedule;
    }


    /**
     * Génère nbTrials emplois du temps aléatoires et renvoie celui qui
     * satisfait le plus grand nombre de contraintes.
     *
     * @param activities  ensemble des activités (non {@code null})
     * @param constraints ensemble des contraintes (non {@code null})
     * @param minDate     date minimale (incluse)
     * @param maxDate     date maximale (incluse)
     * @param nbTrials    nombre de tirages aléatoires (> 0)
     * @return un planning maximisant le nombre de contraintes satisfaites
     * @throws NullPointerException     si activities ou constraints est {@code null}
     * @throws IllegalArgumentException si minDate > maxDate ou nbTrials <= 0
     */
    public Map<Activity, Integer> generateSchedule(Set<Activity> activities, Set<Constraint> constraints, int minDate, int maxDate, int nbTrials) {
        Objects.requireNonNull(activities, "activities must not be null");
        Objects.requireNonNull(constraints, "constraints must not be null");
        if (minDate > maxDate) {
            throw new IllegalArgumentException("minDate must be <= maxDate");
        }
        if (nbTrials <= 0) {
            throw new IllegalArgumentException("nbTrials must be > 0");
        }

        Verifier verifier = new Verifier(constraints);

        Map<Activity, Integer> bestSchedule = new HashMap<>();
        int bestSatisfied = -1;

        for (int i = 0; i < nbTrials; i++) {
            Map<Activity, Integer> current = generateOneSchedule(activities, minDate, maxDate);
            int unsatisfied = verifier.unsatisfied(current).size();
            int satisfied = constraints.size() - unsatisfied;

            // On garde le premier planning atteignant le score max (tie-break simple)
            if (satisfied > bestSatisfied) {
                bestSatisfied = satisfied;
                bestSchedule = current;

                // Optimal : toutes les contraintes satisfaites → on peut arrêter
                if (bestSatisfied == constraints.size()) {
                    break;
                }
            }
        }
        return bestSchedule;
    }

}

