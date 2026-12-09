package scheduling.constraints;

import java.util.Map;
import java.util.Set;
import scheduling.activities.Activity;

/**
 * Représente la négation d'une contrainte.
 * La contrainte est satisfaite ssi la contrainte encapsulée ne l'est pas.
 *
 * <p>Partie 8 — Contraintes composites (optionnel).</p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 */
public class NegationConstraint implements Constraint {

    private Constraint inner;

    /**
     * Construit une contrainte représentant la négation de {@code inner}.
     * @param inner la contrainte à nier (non null)
     * @throws NullPointerException si inner est null
     */
    public NegationConstraint(Constraint inner) {
        if (inner == null) throw new NullPointerException("inner constraint is null");
        this.inner = inner;
    }

    /**
     * Les activités concernées sont exactement celles de la contrainte niée.
     */
    @Override
    public Set<Activity> getActivities() {
        return inner.getActivities();
    }

    /**
     * Retourne {@code !inner.isSatisfied(schedule)}.
     */
    @Override
    public boolean isSatisfied(Map<Activity, Integer> schedule) {
        return !inner.isSatisfied(schedule);
    }

    /** Accesseur utilitaire. */
    public Constraint getInner() { return inner; }
}

