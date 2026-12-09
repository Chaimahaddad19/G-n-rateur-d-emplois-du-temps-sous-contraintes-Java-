package scheduling.constraints;

import java.util.*;
import scheduling.activities.Activity;

/**
 * Représente la disjonction (OU logique) entre deux contraintes C1 et C2.
 * La contrainte est satisfaite si au moins l'une des deux contraintes est satisfaite.
 *
 * <p>Partie 8 — Contraintes composites (optionnel).</p>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public class DisjunctionConstraint implements Constraint {

    /** Première contrainte. */
    private Constraint constraint1;

    /** Deuxième contrainte. */
    private Constraint constraint2;

    /**
     * Construit une disjonction entre deux contraintes.
     *
     * @param constraint1 première contrainte (non null)
     * @param constraint2 seconde contrainte (non null)
     * @throws NullPointerException si l'une des deux contraintes est null
     */
    public DisjunctionConstraint(Constraint constraint1, Constraint constraint2) {
        if (constraint1 == null || constraint2 == null) {
            throw new NullPointerException("constraints must be non-null");
        }
        this.constraint1 = constraint1;
        this.constraint2 = constraint2;
    }

    /**
     * Retourne l'ensemble des activités impliquées par la disjonction :
     * union des activités de constraint1 et constraint2.
     */
    @Override
    public Set<Activity> getActivities() {
        Set<Activity> activities = new HashSet<>(constraint1.getActivities());
        activities.addAll(constraint2.getActivities());
        return activities;
    }

    /**
     * Retourne true si au moins l'une des deux contraintes est satisfaite.
     */
    @Override
    public boolean isSatisfied(Map<Activity, Integer> schedule) {
        return constraint1.isSatisfied(schedule) || constraint2.isSatisfied(schedule);
    }

    /** Accesseur première contrainte. */
    public Constraint getconstraint1() {
        return constraint1;
    }

    /** Accesseur seconde contrainte. */
    public Constraint getconstraint2() {
        return constraint2;
    }
}

