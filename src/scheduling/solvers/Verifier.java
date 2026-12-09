package scheduling.solvers;

import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

import scheduling.activities.Activity;
import scheduling.constraints.Constraint;

/**
 * Classe {@code Verifier} — outil de vérification d'un emploi du temps
 * vis-à-vis d'un ensemble de contraintes.
 *
 * <p>
 * Cette classe joue un rôle central dans la validation d’un planning.
 * Elle prend en entrée un ensemble de contraintes (de tout type : précédence,
 * contrainte unaire, contrainte composite, etc.) et permet de déterminer
 * lesquelles ne sont pas respectées par un emploi du temps donné.
 * </p>
 *
 * <p>
 * L’objectif est donc de fournir un retour objectif sur la validité
 * d’un emploi du temps généré (par exemple, par le {@link RandomScheduler})
 * en identifiant précisément les contraintes violées.
 * </p>
 *
 * @author Chaima HADDAD  - Paul GOUIN
 * @version 1.0
 * @since Partie 6 — Contraintes d’arité quelconque
 */
public class Verifier {

    /**
     * Ensemble de toutes les contraintes que cet objet devra vérifier.
     * <p>
     * Il s’agit d’un ensemble générique pouvant contenir des contraintes
     * de tout type implémentant l’interface {@link Constraint}.
     * </p>
     */
    private Set<Constraint> constraints;

    /**
     * Construit un nouveau vérificateur de contraintes.
     *
     * <p>
     * Une copie défensive de l’ensemble fourni est réalisée afin d’éviter
     * toute modification externe (principe d’encapsulation). Ainsi,
     * les contraintes utilisées par ce {@code Verifier} ne pourront pas
     * être altérées en dehors de la classe.
     * </p>
     *
     * @param constraints ensemble de contraintes à vérifier (non {@code null})
     * @throws NullPointerException si {@code constraints} vaut {@code null}
     */
    public Verifier(Set<Constraint> constraints) {
        this.constraints = new HashSet<>(Objects.requireNonNull(constraints, "constraints must not be null"));
    }

    /**
     * Évalue un emploi du temps et identifie les contraintes non satisfaites.
     *
     * <p>
     * Cette méthode vérifie, pour chaque contrainte de l’ensemble, si elle
     * est respectée par le planning passé en paramètre. Elle exploite
     * le polymorphisme : selon le type concret de la contrainte
     * ({@link scheduling.constraints.PrecedenceConstraint},
     * {@link scheduling.constraints.UnaryConstraint}, etc.),
     * la bonne implémentation de la méthode
     * {@link Constraint#isSatisfied(Map)} est appelée automatiquement.
     * </p>
     *
     * <p>
     * Si toutes les contraintes sont respectées, l’ensemble retourné
     * sera vide (mais jamais {@code null}).
     * </p>
     *
     * @param schedule une {@link Map} associant chaque activité à sa
     *                 date de début (en unités arbitraires)
     * @return un {@link Set} (potentiellement vide) contenant les
     *         contraintes non satisfaites
     * @throws NullPointerException si {@code schedule} vaut {@code null}
     */
    public Set<Constraint> unsatisfied(Map<Activity, Integer> schedule) {
        Objects.requireNonNull(schedule, "schedule must not be null");

        // Contiendra les contraintes qui ne sont pas respectées
        Set<Constraint> unsatisfiedConstraints = new HashSet<>();

        // Vérifie chaque contrainte une à une
        for (Constraint c : this.constraints) {
            if (!c.isSatisfied(schedule)) {
                // Ajoute uniquement les contraintes violées
                unsatisfiedConstraints.add(c);
            }
        }

        // Retourne l’ensemble des contraintes non satisfaites
        return unsatisfiedConstraints;
    }
}

