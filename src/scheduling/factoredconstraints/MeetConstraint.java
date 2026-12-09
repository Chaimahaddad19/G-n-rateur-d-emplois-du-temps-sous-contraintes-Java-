package scheduling.factoredconstraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Représente une contrainte de rencontre entre deux activités.
 *
 * <p>La fin de la première activité doit coïncider exactement avec le
 * début de la seconde activité.</p>
 */
public class MeetConstraint extends BinaryConstraint {

    /**
     * Construit une contrainte de rencontre entre deux activités.
     *
     * @param first  la première activité
     * @param second la seconde activité
     */
    public MeetConstraint(Activity first, Activity second) {
        super(first, second);
    }

    /**
     * Vérifie si la contrainte est satisfaite pour les dates fournies.
     *
     * @param dateStart la date de début de la première activité
     * @param dateEnd   la date de début de la seconde activité
     * @return {@code true} si la fin de la première activité (dateStart + durée)
     *         est exactement égale à la date de début de la seconde activité
     */
    @Override
    public boolean isSatisfied(int dateStart, int dateEnd) {
        return dateStart + this.getFirst().getDuration() == dateEnd;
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
        MeetConstraint that = (MeetConstraint) o;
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
     * Représentation textuelle de la contrainte.
     *
     * @return une chaîne descriptive
     */
    @Override
    public String toString() {
        return "Contrainte de rencontre : '" + this.getFirst().getDescription() +
                "' -> '" + this.getSecond().getDescription() + "'";
    }
}

