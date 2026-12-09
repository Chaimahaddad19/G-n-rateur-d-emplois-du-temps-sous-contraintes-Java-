package scheduling.constraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Interface représentant une contrainte générique sur un ensemble d'activités.
 */
public interface Constraint {

    /**
     * Retourne l'ensemble des activités concernées par cette contrainte.
     *
     * @return un Set<Activity> contenant les activités
     */
    Set<Activity> getActivities();

    /**
     * Vérifie si la contrainte est satisfaite par un emploi du temps donné.
     * L'emploi du temps est une map associant des activités à leur date de début.
     *
     * @param schedule la map (Activity -> Integer) représentant l'emploi du temps
     * @return true si la contrainte est satisfaite, false sinon
     */
    boolean isSatisfied(Map<Activity, Integer> schedule);
}
