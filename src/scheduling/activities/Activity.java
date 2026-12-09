package scheduling.activities;

import java.util.*;

/**
 * Représente une activité avec une description et une durée.
 * Cette classe permet de stocker des informations sur une activité spécifique,
 * telles que sa description et sa durée en minutes.
 */
public class Activity {

    private String description;
    private int duration;

    /**
     * Constructeur pour initialiser une activité avec une description et une durée.
     *
     * @param description La description de l'activité.
     * @param duration    La durée de l'activité en minutes.
     */
    public Activity(String description, int duration) {
        this.description = description;
        this.duration = duration;
    }

    /**
     * Récupère la description de l'activité.
     *
     * @return La description de l'activité.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Récupère la durée de l'activité.
     *
     * @return La durée de l'activité en minutes.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Compare cette activite avec un autre objet pour vérifier l'égalité.
     * Deux activités sont considérées égales si elles ont la même description et la même durée.
     *
     * @param o L'objet a comparer.
     * @return {@code true} si les deux activités sont identiques, {@code false} sinon.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // même référence
        if (o == null || getClass() != o.getClass()) return false; // pas le même type
        Activity activity = (Activity) o;
        return duration == activity.duration &&
                Objects.equals(description, activity.description);
    }

    /**
     * Retourne le code de hachage basé sur la description et la durée de l'activité.
     *
     * @return Le code de hachage de l'activité.
     */
    @Override
    public int hashCode() {
        return Objects.hash(description, duration);
    }

    /**
     * Retourne une representation textuelle de l'activité.
     * Exemple : "Activité : 'Lecture', durée : 60 minutes".
     *
     * @return La chaîne descriptive de l'activité.
     */
    @Override
    public String toString() {
        return "Activite : '" + description + "', duree : " + duration + " minutes";
    }
}

