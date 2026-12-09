package scheduling.basicconstraints;

import scheduling.activities.*;
import scheduling.basictopologicalsort.*;

/**
 * Represente une contrainte de rencontre entre deux activites.
 * <p>
 * Cette contrainte impose que la fin de la premiere activite coincide
 * exactement avec le debut de la seconde.
 * </p>
 */
public class MeetConstraint {

    private Activity first;
    private Activity second;

    /**
     * Constructeur pour initialiser une contrainte de rencontre entre deux activites.
     *
     * @param first  La premiere activite.
     * @param second La seconde activite.
     */
    public MeetConstraint(Activity first, Activity second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Recupere la premiere activite de la contrainte.
     *
     * @return La premiere activite.
     */
    public Activity getFirst() {
        return this.first;
    }

    /**
     * Recupere la seconde activite de la contrainte.
     *
     * @return La seconde activite.
     */
    public Activity getSecond() {
        return this.second;
    }

    /**
     * Verifie si la contrainte de rencontre est satisfaite en fonction des dates de debut des activites.
     * <p>
     * La contrainte est satisfaite si la fin de la premiere activite est exactement
     * egale au debut de la seconde, c'est-a-dire si :
     * {@code (dateDebut + dureePremiereActivite) == dateFin}.
     * </p>
     *
     * @param dateDebut La date de debut de la premiere activite.
     * @param dateFin   La date de debut de la seconde activite.
     * @return {@code true} si la contrainte est satisfaite (fin de la premiere activite == debut de la seconde),
     *         {@code false} sinon.
     */
    public boolean isSatisfied(int dateDebut, int dateFin) {
        return dateDebut + this.first.getDuration() == dateFin;
    }
}

