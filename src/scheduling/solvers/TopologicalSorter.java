package scheduling.solvers;

import scheduling.activities.*;
import scheduling.constraints.*;
import java.util.*;

/**
 * Fournit des algorithmes pour effectuer un tri topologique d'activités
 * basées sur des contraintes de précédence.
 * <p>
 * Cette classe propose différentes implémentations (brute force, temps linéaire)
 * pour ordonnancer un ensemble d'activités et peut également générer un
 * planning "au plus tôt" (earliest start time) basé sur cet ordre.
 * </p>
 */
public class TopologicalSorter {

    /**
     * Constructeur par défaut pour le TopologicalSorter.
     */
    public TopologicalSorter() {
    }

    /**
     * Tente de trouver un tri topologique en utilisant une approche récursive
     * (brute-force).
     * <p>
     * Cette méthode initialise la recherche et appelle la méthode
     * auxiliaire récursive {@code bruteForceSortRecursive}.
     * </p>
     *
     * @param activities L'ensemble des activités à trier.
     * @param constraints L'ensemble des contraintes de précédence.
     * @return Une {@link List} d'activités dans un ordre topologique valide,
     * ou {@code null} s'il n'existe pas de tel ordre (présence d'un cycle).
     */
    public List<Activity> bruteForceSort(Set<Activity> activities, Set<PrecedenceConstraint> constraints) {
        if (hasSelfPrecedence(constraints)) return null;
        return bruteForceSortRecursive(new HashSet<>(activities), constraints, new ArrayList<>());
    }





    /**
     * Version récursive du tri « brute force » : construit un ordre topologique
     * en ajoutant à chaque étape une activité sans prédécesseur restant.
     *
     * <p>Si aucune activité n’est éligible alors qu’il reste des activités,
     * il y a un cycle et la branche échoue (retourne {@code null}).</p>
     *
     * @param remaining  activités encore à placer
     * @param constraints contraintes de précédence (first -> second)
     * @param ordered    ordre partiel déjà construit
     * @return un ordre complet si trouvé, {@code null} sinon
     */
    private List<Activity> bruteForceSortRecursive(Set<Activity> remaining,
                                                   Set<PrecedenceConstraint> constraints,
                                                   List<Activity> ordered) {
        if (remaining.isEmpty()) {
            return ordered;
        }

        boolean choseOne = false;
        // On itère sur une copie pour pouvoir modifier "remaining" plus bas
        for (Activity current : new HashSet<>(remaining)) {
            if (hasPredecessorInRemaining(current, remaining, constraints)) {
                continue;
            }

            choseOne = true;

            Set<Activity> nextRemaining = new HashSet<>(remaining);
            nextRemaining.remove(current);

            List<Activity> nextOrdered = new ArrayList<>(ordered);
            nextOrdered.add(current);

            List<Activity> result = bruteForceSortRecursive(nextRemaining, constraints, nextOrdered);
            if (result != null) {
                return result;
            }
        }
        return null;
    }




    /**
     * Génère un planning (schedule) "au plus tôt" basé sur un tri topologique.
     * <p>
     * 1. Effectue d'abord un tri topologique (en utilisant {@code bruteForceSort}).
     * 2. Si le tri réussit (pas de cycle), il calcule la date de début au plus tôt
     * pour chaque activité en respectant les contraintes de précédence.
     * 3. La date de début d'une activité est la date de fin la plus tardive
     * de tous ses prédécesseurs directs, ou {@code startDate} si elle
     * n'a pas de prédécesseur.
     * </p>
     *
     * @param activities L'ensemble des activités à planifier.
     * @param constraints L'ensemble des contraintes de précédence.
     * @param startDate La date de début minimale pour les premières activités
     * (celles sans prédécesseurs).
     * @return Une {@link Map} associant chaque activité à sa date de début
     * (Integer), ou {@code null} si un cycle est détecté par le tri.
     */
    public Map<Activity, Integer> schedule(Set<Activity> activities,
                                           Set<PrecedenceConstraint> constraints,
                                           int startDate) {
        if (hasSelfPrecedence(constraints)) return null;
        List<Activity> order = bruteForceSort(activities, constraints);
        if (order == null) return null;

        Map<Activity, Integer> schedule = new HashMap<>();
        for (Activity act : order) {
            int start = startDate;
            for (PrecedenceConstraint c : constraints) {
                if (act.equals(c.getSecond())) {
                    Activity pred = c.getFirst();
                    Integer sp = schedule.get(pred);
                    if (sp == null) return null; // ordre incohérent
                    int endPred = sp + pred.getDuration();
                    if (endPred > start) start = endPred;
                }
            }
            schedule.put(act, start);
        }
        return schedule;
    }

    /**
     * Réalise un tri topologique en temps linéaire (O(N+M)) en utilisant
     * l'algorithme de Kahn.
     * <p>
     * Cet algorithme construit une représentation du graphe (listes de
     * successeurs) et maintient un compte des degrés entrants (in-degree)
     * pour chaque activité. Il utilise une file (queue) pour traiter
     * les activités dont le degré entrant tombe à zéro.
     * </p>
     *
     * @param activities L'ensemble des activités (nœuds) du graphe.
     * @param constraints L'ensemble des contraintes (arcs) du graphe.
     * @return Une {@link List} d'activités dans un ordre topologique valide,
     * ou {@code null} si un cycle est détecté (le nombre d'activités
     * triées ne correspond pas au nombre total d'activités).
     */
    public List<Activity> linearTimeSort(Set<Activity> activities, Set<PrecedenceConstraint> constraints) {
        List<Activity> orderedList = new ArrayList<>();
        Map<Activity, Integer> inDegree = new HashMap<>();
        Map<Activity, Set<Activity>> successors = new HashMap<>();

        for (Activity act : activities) {
            inDegree.put(act, 0);
            successors.put(act, new HashSet<>());
        }

        for (PrecedenceConstraint c : constraints) {
            Activity from = c.getFirst();
            Activity to = c.getSecond();
            if (successors.get(from).add(to)) {
                inDegree.put(to, inDegree.get(to) + 1);
            }
        }

        List<Activity> queue = new ArrayList<>();
        for (Activity act : activities) {
            if (inDegree.get(act) == 0) {
                queue.add(act);
            }
        }

        int activityCount = 0;
        while (!queue.isEmpty()) {
            Activity current = queue.remove(0); // OK pour le TP (sinon ArrayDeque)
            orderedList.add(current);
            activityCount++;

            for (Activity successor : successors.get(current)) {
                inDegree.put(successor, inDegree.get(successor) - 1);
                if (inDegree.get(successor) == 0) {
                    queue.add(successor);
                }
            }
        }

        return (activityCount == activities.size()) ? orderedList : null;
    }

    /**
     * Détecte une contrainte réflexive (a -> a), qui rend l’ordonnancement impossible.
     *
     * @param constraints ensemble des contraintes de précédence
     * @return true si une self-edge est détectée, false sinon
     */
    private static boolean hasSelfPrecedence(Set<PrecedenceConstraint> constraints) {
        for (PrecedenceConstraint c : constraints) {
            if (c.getFirst() == c.getSecond()) return true;
        }
        return false;
    }


    /**
     * Indique si {@code candidate} a au moins un prédécesseur encore non placé.
     * Autrement dit, si une contrainte (p -> candidate) existe avec p dans {@code remaining}.
     *
     * <p>Basé sur l’« objet disponible » de l’Algorithme 2 des notes de cours :
     * on ne choisit une activité que si tous ses prédécesseurs sont déjà dans le résultat
     * (donc plus dans {@code remaining}).</p>
     *
     * @param candidate   l’activité que l’on souhaite potentiellement placer maintenant
     * @param remaining   activités encore non placées
     * @param constraints contraintes de précédence (first -> second)
     * @return true si un prédécesseur de {@code candidate} est encore dans {@code remaining}
     */
    private static boolean hasPredecessorInRemaining(Activity candidate,
                                                     Set<Activity> remaining,
                                                     Set<PrecedenceConstraint> constraints) {
        for (PrecedenceConstraint c : constraints) {
            if (candidate.equals(c.getSecond()) && remaining.contains(c.getFirst())) {
                return true;
            }
        }
        return false;
    }


}
