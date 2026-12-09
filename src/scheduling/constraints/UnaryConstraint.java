package scheduling.constraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Contrainte unaire vérifiant que la date de début d'une activité
 * est dans un intervalle [minDate, maxDate].
 *
 * <p>
 * Une contrainte unaire ne concerne qu’une seule activité. Elle est satisfaite
 * si la date de début de cette activité (selon le planning fourni)
 * appartient à l’intervalle inclusif [minDate, maxDate].
 * </p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 * @version 1.0
 * @since Partie 6 — Contraintes d’arité quelconque
 */
public class UnaryConstraint implements Constraint {

    /** Activité concernée par la contrainte. */
    private final Activity activity;

    /** Date minimale autorisée (incluse). */
    private final int minDate;

    /** Date maximale autorisée (incluse). */
    private final int maxDate;

    /**
     * Construit une nouvelle contrainte unaire.
     *
     * @param activity l'activité concernée
     * @param minDate  date de début minimale autorisée (incluse)
     * @param maxDate  date de début maximale autorisée (incluse)
     * @throws NullPointerException si {@code activity} vaut {@code null}
     */
    public UnaryConstraint(Activity activity, int minDate, int maxDate) {
        this.activity = Objects.requireNonNull(activity, "activity must not be null");
        this.minDate = minDate;
        this.maxDate = maxDate;
    }

    /**
     * Retourne l’ensemble des activités concernées par cette contrainte.
     *
     * <p>
     * Comme il s’agit d’une contrainte unaire, cet ensemble ne contient
     * qu’une seule activité.
     * </p>
     *
     * @return un {@link Set} contenant uniquement l’activité concernée
     */
    @Override
    public Set<Activity> getActivities() {
        Set<Activity> activities = new HashSet<>();
        activities.add(this.activity);
        return activities;
    }

    /**
     * Vérifie si cette contrainte est satisfaite par le planning fourni.
     *
     * <p>
     * La contrainte est satisfaite si la date de début de {@code activity}
     * (dans {@code schedule}) est comprise dans l'intervalle inclusif
     * [minDate, maxDate].
     * </p>
     *
     * @param schedule planning associant chaque activité à sa date de début
     * @return {@code true} si la contrainte est respectée, {@code false} sinon
     */
    @Override
    public boolean isSatisfied(Map<Activity, Integer> schedule) {
        Integer startDate = schedule.get(this.activity);
        if (startDate == null) {
            return false; // activité non planifiée => contrainte violée
        }
        return startDate >= this.minDate && startDate <= this.maxDate;
    }
}

