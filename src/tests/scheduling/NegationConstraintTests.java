package tests.scheduling;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import scheduling.activities.Activity;
import scheduling.constraints.Constraint;
import scheduling.constraints.NegationConstraint;
import scheduling.constraints.PrecedenceConstraint;

/**
 * Tests unitaires personnels pour {@link NegationConstraint} (Partie 8).
 *
 * <p>
 * Objectif : vérifier que la négation d'une contrainte :
 * </p>
 * <ul>
 *     <li>réutilise bien les mêmes activités que la contrainte de base ;</li>
 *     <li>a une satisfaction exactement opposée à celle de la contrainte de base
 *         pour un même emploi du temps.</li>
 * </ul>
 *
 * <p>
 * Ces tests sont indépendants de la bibliothèque de tests fournie
 * et peuvent être lancés directement via :
 * </p>
 * <pre>
 *   java -cp "../build;../lib/schedulingtests.jar" tests.scheduling.NegationConstraintTests
 * </pre>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public class NegationConstraintTests {

    /**
     * Test unitaire : on vérifie que {@code getActivities()} de
     * {@link NegationConstraint} renvoie bien l'ensemble des activités
     * utilisées dans la contrainte de base.
     *
     * <p>Scénario concret :
     * "Se lever" doit précéder "Prendre le petit-déjeuner".</p>
     *
     * @return true si le test est validé, false sinon
     */
    public boolean testGetActivities() {
        System.out.println(">>> testGetActivities() — test unitaire sur getActivities()");

        // Activités concrètes
        Activity seLever = new Activity("Se lever", 30);
        Activity petitDejeuner = new Activity("Prendre le petit-déjeuner", 20);

        // Contrainte de base : Se lever doit précéder le petit-déjeuner
        Constraint baseConstraint = new PrecedenceConstraint(seLever, petitDejeuner);

        // Contrainte négation : ¬(Se lever précède le petit-déjeuner)
        NegationConstraint negatedConstraint = new NegationConstraint(baseConstraint);

        // Ensemble attendu : {Se lever, Prendre le petit-déjeuner}
        Set<Activity> expectedActivities = new HashSet<>();
        expectedActivities.add(seLever);
        expectedActivities.add(petitDejeuner);

        Set<Activity> actualActivities = negatedConstraint.getActivities();

        System.out.println("Activités attendues : " + expectedActivities);
        System.out.println("Activités obtenues   : " + actualActivities);

        boolean result = expectedActivities.equals(actualActivities);
        System.out.println("Résultat testGetActivities = " + result);
        System.out.println();

        return result;
    }

    /**
     * Test unitaire (scénarios nominaux) :
     * on vérifie que {@code isSatisfied} de {@link NegationConstraint} renvoie
     * exactement l'opposé de la contrainte de base, pour un même emploi du temps.
     *
     * <p>
     * Scénario concret : "Se lever" puis "Aller à l'école".
     * </p>
     * <ul>
     *     <li>Cas 1 (nominal) : on se lève suffisamment tôt → la contrainte
     *         de base est vraie, la négation doit être fausse.</li>
     *     <li>Cas 2 (nominal) : on part à l'école avant d'avoir fini de se lever
     *         (chevauchement) → la contrainte de base est fausse,
     *         la négation doit être vraie.</li>
     * </ul>
     *
     * @return true si tous les cas sont conformes, false sinon
     */
    public boolean testIsSatisfied() {
        System.out.println(">>> testIsSatisfied() — tests unitaires sur des scénarios nominaux");

        // Activités concrètes
        Activity seLever = new Activity("Se lever", 30);
        Activity allerAEcole = new Activity("Aller à l'école", 30);

        // Contrainte de base : Se lever doit précéder Aller à l'école
        Constraint baseConstraint = new PrecedenceConstraint(seLever, allerAEcole);

        // Négation de la contrainte de base
        NegationConstraint negatedConstraint = new NegationConstraint(baseConstraint);

        // --------------------------
        // Cas 1 : base vraie → négation fausse
        //
        // Se lever :  0 .. 30   (par exemple 7h00–7h30)
        // Aller à l'école : 60 .. 90 (par exemple 8h00–8h30)
        // --> On a bien fini de se lever avant de partir à l'école.
        // --------------------------
        Map<Activity, Integer> schedule1 = new HashMap<>();
        schedule1.put(seLever, 0);
        schedule1.put(allerAEcole, 60);

        boolean base1 = baseConstraint.isSatisfied(schedule1);
        boolean neg1  = negatedConstraint.isSatisfied(schedule1);

        System.out.println("Cas 1 : base=" + base1 + " negation=" + neg1
                + " (attendu : base=true, neg=false)");
        boolean ok1 = base1 && !neg1;

        // --------------------------
        // Cas 2 : base fausse → négation vraie
        //
        // Se lever :  60 .. 90   (7h30–8h00)
        // Aller à l'école : 80 .. 110 (7h50–8h20)
        // --> On commence à aller à l'école avant d'avoir fini de se lever.
        // --------------------------
        Map<Activity, Integer> schedule2 = new HashMap<>();
        schedule2.put(seLever, 60);
        schedule2.put(allerAEcole, 80);

        boolean base2 = baseConstraint.isSatisfied(schedule2);
        boolean neg2  = negatedConstraint.isSatisfied(schedule2);

        System.out.println("Cas 2 : base=" + base2 + " negation=" + neg2
                + " (attendu : base=false, neg=true)");
        boolean ok2 = !base2 && neg2;

        boolean result = ok1 && ok2;
        System.out.println("Résultat testIsSatisfied = " + result);
        System.out.println();

        return result;
    }

    /**
     * Test de cas limite (boundary test) :
     * on vérifie le comportement lorsque la deuxième activité commence
     * exactement à la fin de la première.
     *
     * <p>
     * Scénario concret : "Se lever" de 7h00 à 7h30, puis "Aller à l'école"
     * à partir de 7h30 pile.
     * </p>
     *
     * <p>
     * Dans la plupart des définitions de {@link PrecedenceConstraint}, le cas
     * "fin(A) == début(B)" est considéré comme valide (A précède B).
     * On attend donc :
     * </p>
     * <ul>
     *     <li>base = true</li>
     *     <li>negation = false</li>
     * </ul>
     *
     * @return true si le cas limite est bien géré, false sinon
     */
    public boolean testBoundaryCaseEqualsEndAndStart() {
        System.out.println(">>> testBoundaryCaseEqualsEndAndStart() — test de cas limite");

        Activity seLever = new Activity("Se lever", 30);
        Activity allerAEcole = new Activity("Aller à l'école", 30);

        Constraint baseConstraint = new PrecedenceConstraint(seLever, allerAEcole);
        NegationConstraint negatedConstraint = new NegationConstraint(baseConstraint);

        // Se lever : 0 .. 30
        // Aller à l'école : 30 .. 60
        Map<Activity, Integer> schedule = new HashMap<>();
        schedule.put(seLever, 0);
        schedule.put(allerAEcole, 30);

        boolean base = baseConstraint.isSatisfied(schedule);
        boolean neg  = negatedConstraint.isSatisfied(schedule);

        System.out.println("Cas limite (égalité fin/début) : base=" + base
                + ", negation=" + neg + " (attendu : base=true, neg=false)");

        boolean result = base && !neg;
        System.out.println("Résultat testBoundaryCaseEqualsEndAndStart = " + result);
        System.out.println();

        return result;
    }

    /**
     * Test de propriété (property-based testing à petite échelle) :
     * on vérifie sur plusieurs emplois du temps que, pour toute affectation
     * testée :
     *
     * <pre>
     *   negation.isSatisfied(schedule) == !base.isSatisfied(schedule)
     * </pre>
     *
     * <p>
     * Scénario concret : toujours "Se lever" puis "Aller à l'école", mais
     * on fait varier automatiquement les horaires de départ pour couvrir
     * plusieurs configurations (A avant B, chevauchement, etc.).
     * </p>
     *
     * @return true si la propriété est vérifiée pour tous les cas générés, false sinon
     */
    public boolean testLogicalPropertyBaseVsNegation() {
        System.out.println(">>> testLogicalPropertyBaseVsNegation() — test de propriété logique");

        Activity seLever = new Activity("Se lever", 30);
        Activity allerAEcole = new Activity("Aller à l'école", 30);

        Constraint baseConstraint = new PrecedenceConstraint(seLever, allerAEcole);
        NegationConstraint negatedConstraint = new NegationConstraint(baseConstraint);

        int[] startsSeLever = {0, 10, 20, 30};
        int[] startsAllerAEcole = {0, 15, 30, 45, 60};

        boolean allOk = true;

        for (int startLever : startsSeLever) {
            for (int startEcole : startsAllerAEcole) {
                Map<Activity, Integer> schedule = new HashMap<>();
                schedule.put(seLever, startLever);
                schedule.put(allerAEcole, startEcole);

                boolean base = baseConstraint.isSatisfied(schedule);
                boolean neg  = negatedConstraint.isSatisfied(schedule);

                boolean ok = (neg == !base);
                System.out.printf(
                        "  start(Se lever)=%d, start(Aller à l'école)=%d -> base=%s, neg=%s, ok=%s%n",
                        startLever, startEcole, base, neg, ok
                );

                allOk = allOk && ok;
            }
        }

        System.out.println("Résultat testLogicalPropertyBaseVsNegation = " + allOk);
        System.out.println();
        return allOk;
    }

    /**
     * Point d'entrée : exécute tous les tests de cette classe.
     *
     * <p>
     * Ce main joue le rôle de <strong>test principal</strong> :
     * il orchestre plusieurs <em>tests unitaires</em>,
     * un <em>test de cas limite</em> et un <em>test de propriété</em>.
     * </p>
     *
     * @param args ignorés
     */
    public static void main(String[] args) {
        NegationConstraintTests tests = new NegationConstraintTests();

        boolean allOk = true;
        allOk = allOk && tests.testGetActivities();                 // test unitaire structure
        allOk = allOk && tests.testIsSatisfied();                   // tests unitaires nominaux
        allOk = allOk && tests.testBoundaryCaseEqualsEndAndStart(); // test de cas limite
        allOk = allOk && tests.testLogicalPropertyBaseVsNegation(); // test de propriété

        System.out.println(allOk
                ? "All tests passed (NegationConstraint — unitaires, cas limites, propriété)"
                : "At least one test failed (NegationConstraint)");
    }
}

