package scheduling.basicconstraints;

import scheduling.activities.*;
import java.util.*;

/**
 * Représente une contrainte de précédence entre deux activités
 * avec un intervalle de temps autorisé entre la fin de la première
 * et le début de la seconde.
 *
 * <p>Cette contrainte est une extension de {@link PrecedenceConstraint}
 * qui ajoute deux bornes : un délai minimal et un délai maximal.
 * Cela permet de modéliser des contraintes du type :
 * « la seconde activité doit commencer entre X et Y unités de temps après la première ».</p>
 *
 * <p>Exemple :
 * <pre>{@code
 * Activity a = new Activity("Préparation", 3);
 * Activity b = new Activity("Assemblage", 2);
 * PrecedenceConstraintWithGap constraint =
 *     new PrecedenceConstraintWithGap(a, b, 1, 5);
 * }</pre>
 * Cela signifie que l’activité <b>b</b> doit commencer
 * entre 1 et 5 unités de temps après la fin de <b>a</b>.</p>
 */
public class PrecedenceConstraintWithGap extends PrecedenceConstraint {

    /** Délai minimal entre la fin de la première activité et le début de la seconde. */
    private int minGap;

    /** Délai maximal entre la fin de la première activité et le début de la seconde. */
    private int maxGap;

    /**
     * Constructeur principal.
     *
     * @param first   La première activité (celle qui doit précéder).
     * @param second  La seconde activité (celle qui suit).
     * @param minGap  Le délai minimal autorisé entre la fin de {@code first}
     *                et le début de {@code second}.
     * @param maxGap  Le délai maximal autorisé entre la fin de {@code first}
     *                et le début de {@code second}.
     */
    public PrecedenceConstraintWithGap(Activity first, Activity second, int minGap, int maxGap) {
        super(first, second);
        this.minGap = minGap;
        this.maxGap = maxGap;
    }

    /**
     * Retourne le délai minimal entre la fin de la première activité
     * et le début de la seconde.
     *
     * @return le délai minimal autorisé.
     */
    public int getMinGap() {
        return minGap;
    }

    /**
     * Retourne le délai maximal entre la fin de la première activité
     * et le début de la seconde.
     *
     * @return le délai maximal autorisé.
     */
    public int getMaxGap() {
        return maxGap;
    }

    /**
     * Vérifie si la contrainte est satisfaite pour les dates données.
     *
     * @param dateDebut La date de début de la première activité.
     * @param dateFin   La date de début de la seconde activité.
     * @return {@code true} si la contrainte est satisfaite, {@code false} sinon.
     */
    @Override
    public boolean isSatisfied(int dateDebut, int dateFin) {
        int finPremiere = this.getFirst().getDuration() + dateDebut;
        int ecart = dateFin - finPremiere;
        return ecart >= minGap && ecart <= maxGap;
    }

    /**
     * Compare cette contrainte avec un autre objet pour vérifier l'égalité.
     * Deux contraintes sont égales si elles concernent les mêmes activités
     * dans le même ordre et ont les mêmes bornes min et max.
     *
     * @param o L'objet à comparer.
     * @return {@code true} si les contraintes sont identiques, {@code false} sinon.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PrecedenceConstraintWithGap)) return false;
        PrecedenceConstraintWithGap that = (PrecedenceConstraintWithGap) o;
        return this.minGap == that.minGap &&
                this.maxGap == that.maxGap &&
                this.getFirst().equals(that.getFirst()) &&
                this.getSecond().equals(that.getSecond());
    }

    /**
     * Retourne le code de hachage basé sur les activités et les bornes min/max.
     *
     * @return Le code de hachage de la contrainte.
     */
    @Override
    public int hashCode() {
        return Objects.hash(getFirst(), getSecond(), minGap, maxGap);
    }

    /**
     * Retourne une représentation textuelle de la contrainte.
     * Exemple : "Contrainte de précédence avec écart [5,20] : 'Cours Java' -> 'TP Java'".
     *
     * @return La chaîne descriptive de la contrainte.
     */
    @Override
    public String toString() {
        return "Contrainte de précédence avec écart [" + minGap + "," + maxGap + "] : '" +
                getFirst().getDescription() + "' -> '" + getSecond().getDescription() + "'";
    }
}

