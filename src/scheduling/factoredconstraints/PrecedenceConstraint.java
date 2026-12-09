package scheduling.factoredconstraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Représente une contrainte de précédence entre deux activités.
 * <p>
 * Cette contrainte impose que la première activité doit se terminer avant que la seconde
 * ne commence, c’est-à-dire que la fin de la première activité doit être antérieure ou égale
 * au début de la seconde.
 * </p>
 */
public class PrecedenceConstraint extends BinaryConstraint {

    /**
     * Constructeur pour initialiser une contrainte de précédence entre deux activités.
     *
     * @param first  La première activité (celle qui doit précéder la seconde).
     * @param second La seconde activité (qui doit commencer après la fin de la première).
     */

    public PrecedenceConstraint(Activity first, Activity second) {
        super(first, second);
    }
    /**
     * Vérifie si la contrainte de précédence est satisfaite pour les dates de début des activités.
     * <p>
     * La contrainte est respectée si la fin de la première activité est antérieure ou égale
     * au début de la seconde, c’est-à-dire si :
     * {@code (dateDebut + dureePremiereActivite) <= dateFin}.
     * </p>
     *
     * @param dateDebut La date de début de la première activité.
     * @param dateFin   La date de début de la seconde activité.
     * @return {@code true} si la contrainte est satisfaite, {@code false} sinon.
     */
    public boolean isSatisfied(int dateDebut, int dateFin) {
        return dateDebut + this.getFirst().getDuration() <= dateFin;
    }



    /**
     * Compare cette contrainte avec un autre objet pour vérifier l'égalité.
     * Deux contraintes sont égales si elles concernent les mêmes activités
     * dans le même ordre.
     *
     * @param o L'objet a comparer.
     * @return {@code true} si les contraintes sont identiques, {@code false} sinon.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PrecedenceConstraint that = (PrecedenceConstraint) o;
        return Objects.equals(this.getFirst(), that.getFirst()) &&
                Objects.equals(this.getSecond(), that.getSecond());
    }

    /**
     * Retourne le code de hachage basé sur les deux activites.
     *
     * @return Le code de hachage de la contrainte.
     */
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
    /**
     * Retourne une représentation textuelle de la contrainte.
     * Exemple : "Contrainte de précédence : 'Cours Java' -> 'TP Java'".
     *
     * @return La chaîne descriptive de la contrainte.
     */
    @Override
    public String toString() {
        return "Contrainte de précédence : '" + this.getFirst().getDescription() +
                "' -> '" + this.getSecond().getDescription() + "'";
    }
}

