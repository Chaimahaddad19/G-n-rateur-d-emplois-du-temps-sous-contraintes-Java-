package scheduling.constraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Contrainte vérifiant qu'un ensemble d'activités se déroule
 * entièrement dans une plage de temps maximale donnée ({@code maxDuration}).
 *
 * <p>
 * Le "span" (durée totale) est calculé comme la différence entre
 * la date de fin la plus tardive et la date de début la plus précoce
 * parmi toutes les activités de l'ensemble.
 * </p>
 *
 * <p>
 * Exemple : si les activités se déroulent respectivement sur les intervalles
 * [10, 20] et [25, 30], alors le "span" est 30 - 10 = 20.
 * Si {@code maxDuration} = 25, la contrainte est satisfaite.
 * </p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 * @version 1.0
 * @since Partie 6 — Contraintes d’arité quelconque
 */
public class MaxSpanConstraint implements Constraint {

    /** Ensemble des activités concernées par cette contrainte. */
    private final Set<Activity> activities;

    /** Durée maximale autorisée (en unités arbitraires). */
    private final int maxDuration;

    /**
     * Construit une nouvelle contrainte de durée maximale (MaxSpan).
     *
     * @param activities ensemble des activités concernées
     * @param maxDuration durée maximale autorisée (span)
     * @throws NullPointerException si {@code activities} vaut {@code null}
     */
    public MaxSpanConstraint(Set<Activity> activities, int maxDuration) {
        // Copie défensive pour éviter les effets de bord
        this.activities = new HashSet<>(Objects.requireNonNull(activities, "activities must not be null"));
        this.maxDuration = maxDuration;
    }

    /**
     * Retourne une copie de l'ensemble des activités concernées.
     *
     * <p>
     * Une nouvelle instance de {@link HashSet} est renvoyée pour
     * préserver l'encapsulation et éviter qu'un appelant ne modifie
     * directement l'ensemble interne de la contrainte.
     * </p>
     *
     * @return un {@link Set} contenant les activités de la contrainte
     */
    @Override
    public Set<Activity> getActivities() {
        return new HashSet<>(this.activities);
    }

    /**
     * Vérifie si cette contrainte est satisfaite par le planning fourni.
     *
     * <p>
     * Le "span" (durée totale couverte par toutes les activités) est calculé
     * comme la différence entre la fin la plus tardive et le début le plus précoce.
     * La contrainte est satisfaite si {@code span <= maxDuration}.
     * </p>
     *
     * <p>
     * Règles :
     * <ul>
     *     <li>Si {@code activities} est vide → contrainte toujours satisfaite.</li>
     *     <li>Si une activité n’a pas de date dans le {@code schedule} → contrainte violée.</li>
     * </ul>
     * </p>
     *
     * @param schedule le planning ({@code Map<Activity, Integer>})
     * @return {@code true} si le "span" est inférieur ou égal à {@code maxDuration},
     *         {@code false} sinon
     */
    @Override
    public boolean isSatisfied(Map<Activity, Integer> schedule) {
        if (this.activities.isEmpty()) {
            return true; // Aucune activité => contrainte triviale
        }

        int minStartTime = Integer.MAX_VALUE;
        int maxEndTime = Integer.MIN_VALUE;

        for (Activity act : this.activities) {
            Integer startTime = schedule.get(act);
            if (startTime == null) {
                return false; // Activité non planifiée
            }

            int endTime = startTime + act.getDuration();
            if (startTime < minStartTime) minStartTime = startTime;
            if (endTime > maxEndTime) maxEndTime = endTime;
        }

        int totalSpan = maxEndTime - minStartTime;
        return totalSpan <= this.maxDuration;
    }
}

