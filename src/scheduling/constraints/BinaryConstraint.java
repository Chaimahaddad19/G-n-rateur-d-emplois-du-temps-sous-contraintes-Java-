package scheduling.constraints;

import scheduling.activities.*;
import java.util.*;

// Ajout de "implements Constraint"
public abstract class BinaryConstraint implements Constraint {

    protected Activity first;
    protected Activity second;

    public BinaryConstraint(Activity first, Activity second) {
        this.first = first;
        this.second = second;
    }

    public Activity getFirst() {
        return this.first;
    }

    public Activity getSecond() {
        return this.second;
    }

    /**
     * Méthode abstraite pour la logique de satisfaction binaire.
     * @param date1 date de début de la première activité
     * @param date2 date de début de la seconde activité
     * @return true si satisfait
     */
    public abstract boolean isSatisfied(int date1, int date2);

    // --- Implémentation des méthodes de l'interface Constraint ---

    /**
     * Retourne les deux activités de cette contrainte binaire.
     */
    @Override
    public Set<Activity> getActivities() {
        Set<Activity> activities = new HashSet<>();
        activities.add(this.first);
        activities.add(this.second);
        return activities;
    }

    /**
     * Vérifie la satisfaction à partir de la map d'emploi du temps.
     * Elle récupère les dates des deux activités et appelle isSatisfied(int, int).
     */
    @Override
    public boolean isSatisfied(Map<Activity, Integer> schedule) {
        // Vérifie si la map contient bien les dates pour nos activités
        if (!schedule.containsKey(this.first) || !schedule.containsKey(this.second)) {
            // L'énoncé garantit que la map contient les dates,
            // mais une vérification est plus sûre.
            // On pourrait retourner false ou lever une exception.
            return false;
        }

        // Récupération des dates de début
        int date1 = schedule.get(this.first);
        int date2 = schedule.get(this.second);

        // Délégation de la logique à la méthode abstraite
        return this.isSatisfied(date1, date2);
    }
}
