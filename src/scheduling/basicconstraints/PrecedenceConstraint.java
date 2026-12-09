package scheduling.basicconstraints;

import scheduling.activities.*;
import scheduling.basictopologicalsort.*;

/**
 * Represente une contrainte de precedence entre deux activites.
 * <p>
 * Cette contrainte impose que la premiere activite doit se terminer avant que la seconde ne commence,
 * c'est-à-dire que la fin de la premiere activite doit être anterieure ou egale au debut de la seconde.
 * </p>
 */
public class PrecedenceConstraint {

    private Activity first;
    private Activity second;

    /**
     * Constructeur pour initialiser une contrainte de precedence entre deux activites.
     *
     * @param first  La premiere activite (celle qui doit se terminer avant la seconde).
     * @param second La seconde activite (qui doit commencer apres la fin de la premiere).
     */
    public PrecedenceConstraint(Activity first, Activity second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Recupere la premiere activite de la contrainte de precedence.
     *
     * @return La premiere activite.
     */
    public Activity getFirst() {
        return this.first;
    }

    /**
     * Recupere la seconde activite de la contrainte de precedence.
     *
     * @return La seconde activite.
     */
    public Activity getSecond() {
        return this.second;
    }

    /**
     * Verifie si la contrainte de precedence est satisfaite en fonction des dates de debut des activites.
     * <p>
     * La contrainte est satisfaite si la fin de la premiere activite est anterieure ou egale
     * au debut de la seconde, c'est-à-dire si :
     * {@code (dateDebut + dureePremiereActivite) <= dateFin}
     * </p>
     *
     * @param dateDebut La date de debut de la premiere activite.
     * @param dateFin La date de debut de la seconde activite.
     * @return {@code true} si la contrainte est satisfaite (fin de la premiere activite &lt;= debut de la seconde),
     *         {@code false} sinon.
     */
    public boolean isSatisfied(int dateDebut, int dateFin) {

        return dateDebut + this.first.getDuration() <= dateFin;
    }
}

