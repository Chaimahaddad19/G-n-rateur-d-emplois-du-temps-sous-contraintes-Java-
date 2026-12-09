package scheduling.factoredconstraints;

import scheduling.activities.*;


import java.util.*;

/**
 * Représente une contrainte binaire entre deux activités.
 *
 * <p>Cette classe abstraite encapsule deux activités (la première et la seconde)
 * et impose la définition d'une méthode {@code isSatisfied} permettant de vérifier
 * si la contrainte est respectée pour deux dates données.</p>
 *
 * @see scheduling.activities.Activity
 */
public abstract class BinaryConstraint {
    protected   Activity first;
    protected   Activity second;

    /**
     * Construit une contrainte binaire entre deux activités.
     *
     * @param first  la première activité impliquée dans la contrainte (ne doit pas être null)
     * @param second la seconde activité impliquée dans la contrainte (ne doit pas être null)
     */
    public BinaryConstraint(Activity first, Activity second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Retourne la première activité de la contrainte.
     *
     * @return l'objet {@code Activity} correspondant à la première activité
     */
    public Activity getFirst() {
        return first;
    }

    /**
     * Retourne la seconde activité de la contrainte.
     *
     * @return l'objet {@code Activity} correspondant à la seconde activité
     */
    public Activity getSecond() {
        return second;
    }

    /**
     * Vérifie si la contrainte est satisfaite pour les dates fournies.
     *
     * <p>Les paramètres représentent les dates associées respectivement à la première
     * et à la seconde activité. L'implémentation concrète doit décider de la logique
     * de vérification (par exemple, antériorité, séparation minimale, etc.).</p>
     *
     * @param dateFirst  la date associée à la première activité (type {@code int})
     * @param dateSecond la date associée à la seconde activité (type {@code int})
     * @return {@code true} si la contrainte est satisfaite pour ces deux dates, {@code false} sinon
     */
    public abstract boolean isSatisfied(int dateFirst, int dateSecond);






}

