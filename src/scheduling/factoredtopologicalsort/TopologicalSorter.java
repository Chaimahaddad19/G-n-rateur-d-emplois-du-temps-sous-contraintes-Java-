package scheduling.factoredtopologicalsort;

import scheduling.activities.*;
import scheduling.factoredconstraints.*;

import java.util.*;

/**
 * Classe responsable de l'ordonnancement topologique d'un ensemble d'activites
 * en tenant compte de contraintes de precedence.
 *
 * Elle propose deux algorithmes d'ordonnancement :
 * <ul>
 * <li><b>Brute force</b> : genere toutes les permutations possibles et teste la
 * validite.</li>
 * <li><b>Tri topologique en temps lineaire</b> : utilise l'algorithme de
 * Kahn.</li>
 * </ul>
 *
 * Elle permet egalement de generer un planning (emploi du temps) base sur
 * l'ordre des activites.
 */
public class TopologicalSorter {

    /**
     * Constructeur par defaut.
     */
    public TopologicalSorter() {
    }

    /**
     * Effectue un tri topologique des activites en utilisant une approche brute
     * force.
     * <p>
     * L'algorithme construit une liste ordonnee d'activites a partir d'un ensemble
     * d'activites et d'un ensemble de contraintes de precedence. a chaque
     * iteration,
     * il selectionne une activite "disponible", c'est-a-dire une activite dont
     * toutes
     * les activites precedentes imposees par les contraintes ont deja ete placees
     * dans le resultat. Si aucune activite disponible n'existe alors qu'il reste
     * des activites a traiter, cela signifie qu'il y a un cycle dans les
     * contraintes
     * et aucune solution n'est possible.
     * </p>
     *
     * @param activities  l'ensemble des activites a ordonner
     * @param constraints l'ensemble des contraintes de precedence, oÃ¹ chaque
     *                    contrainte
     *                    indique qu'une activite doit preceder une autre
     * @return une liste ordonnee des activites respectant toutes les contraintes,
     *         ou {@code null} si aucun ordre valide n'existe (cycle detecte)
     */
    public ArrayList<Activity> bruteForceSort(HashSet<Activity> activities, HashSet<PrecedenceConstraint> constraints) {
        HashSet<Activity> copy = new HashSet<>(activities);
        ArrayList<Activity> res = new ArrayList<>();

        while (!copy.isEmpty()) {
            Activity available = null;
            // On cherche une activite disponible
            for (Activity a : copy) {
                boolean ok = true;
                for (PrecedenceConstraint c : constraints) {
                    // si la contrainte est (x -> y) et qu'on regarde y,
                    // alors x doit deja Ãªtre dans res
                    if (c.getSecond().equals(a) && !res.contains(c.getFirst())) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    available = a;
                    break;
                }
            }
            // Si aucune activite dispo => cycle
            if (available == null) {
                return null;
            }
            // Ajout au resultat et suppression de copy
            res.add(available);
            copy.remove(available);
        }
        return res;
    }

    /**
     * Planifie les activites en respectant les contraintes de precedence.
     * <p>
     * La methode utilise le tri topologique renvoye par
     * {@link #bruteForceSort(HashSet, HashSet)}
     * afin de determiner un ordre valide des activites, puis calcule un horaire de
     * debut pour
     * chacune d'elles. La premiere activite commence a la date specifiee en
     * parametre, et
     * chaque activite est planifiee apres la fin de toutes ses activites
     * predecesseurs.
     * </p>
     *
     * @param activities  l'ensemble des activites a planifier
     * @param constraints l'ensemble des contraintes de precedence
     * @param startDate   la date de depart de la premiere activite
     * @return un dictionnaire (HashMap) associant a chaque activite sa date de
     *         debut,
     *         ou {@code null} si aucune planification valide n'existe (cycle
     *         detecte)
     *
     */
    public HashMap<Activity, Integer> schedule(HashSet<Activity> activities,
                                               HashSet<PrecedenceConstraint> constraints,
                                               int startDate) {
        // On recupere l'ordre topologique
        ArrayList<Activity> sorted = bruteForceSort(activities, constraints);
        if (sorted == null) {
            return null; // Pas de solution (cycle)
        }

        HashMap<Activity, Integer> schedule = new HashMap<>();

        for (Activity a : sorted) {
            int start = startDate;

            // On verifie toutes les contraintes a_i -> a
            for (PrecedenceConstraint c : constraints) {
                if (c.getSecond().equals(a)) {
                    Activity pred = c.getFirst();
                    if (!schedule.containsKey(pred)) {
                        return null; // Incoherence, predecesseur pas encore planifie
                    }
                    // La date de debut doit Ãªtre au moins apres la fin du predecesseur
                    int predStart = schedule.get(pred);
                    int predEnd = predStart + pred.getDuration(); // suppose qu'il existe getDuration()
                    start = Math.max(start, predEnd);
                }
            }

            // Planifie l'activite
            schedule.put(a, start);
        }

        return schedule;
    }

    /**
     * Effectue un tri topologique de l'ensemble donne d'activites en utilisant
     * l'algorithme de Kahn.
     * Cette methode s'execute en temps lineaire par rapport au nombre d'activites
     * et de contraintes.
     *
     * @param activities  l'ensemble de toutes les activites a trier
     * @param constraints l'ensemble des contraintes de precedence entre les
     *                    activites
     * @return une ArrayList d'activites dans un ordre topologique si possible,
     *         ou {@code null} si un cycle est detecte (c'est-a-dire si les
     *         contraintes ne permettent pas d'ordre valide)
     */
    public ArrayList<Activity> linearTimeSort(HashSet<Activity> activities, HashSet<PrecedenceConstraint> constraints) {

        // nbPredecesseurs : nombre de contraintes entrantes pour chaque activite
        HashMap<Activity, Integer> nbPredecesseurs = new HashMap<>();
        // successeurs : liste des successeurs pour chaque activite
        HashMap<Activity, ArrayList<Activity>> successeurs = new HashMap<>();

        // Initialisation
        for (Activity a : activities) {
            nbPredecesseurs.put(a, 0);
            successeurs.put(a, new ArrayList<>());
        }
        // Remplir structures a partir des contraintes
        for (PrecedenceConstraint c : constraints) {
            Activity from = c.getFirst();
            Activity to = c.getSecond();

            // Verifier que les activites sont bien dans l'ensemble des activites
            if (!nbPredecesseurs.containsKey(from) || !nbPredecesseurs.containsKey(to)) {
                // Si une activite n'est pas dans l'ensemble, ignorer ou lever une exception
                continue;
            }
            // incrementer le nombre de predecesseurs de to
            nbPredecesseurs.put(to, nbPredecesseurs.get(to) + 1);
            // ajouter to comme successeur de from
            successeurs.get(from).add(to);
        }
        // L : liste des activites sans predecesseurs
        LinkedList<Activity> L = new LinkedList<>();
        for (Activity a : activities) {
            if (nbPredecesseurs.get(a) == 0) {
                L.add(a);
            }
        }
        // Resultat
        ArrayList<Activity> res = new ArrayList<>();
        // Traitement principal
        while (!L.isEmpty()) {
            Activity o = L.removeFirst(); // prendre un element sans predecesseur
            res.add(o);
            for (Activity succ : successeurs.get(o)) {
                nbPredecesseurs.put(succ, nbPredecesseurs.get(succ) - 1);
                if (nbPredecesseurs.get(succ) == 0) {
                    L.add(succ);
                }
            }
        }
        // Verification : si on a ordonne toutes les activites
        if (res.size() == activities.size()) {
            return res;
        } else {
            // cycle detecte
            return null;
        }
    }

}

