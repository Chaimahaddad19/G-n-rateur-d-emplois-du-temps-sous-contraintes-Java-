package tests.scheduling;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import scheduling.activities.Activity;
import scheduling.constraints.Constraint;
import scheduling.constraints.DisjunctionConstraint;
import scheduling.constraints.MeetConstraint;
import scheduling.constraints.PrecedenceConstraint;

/**
 * Tests unitaires personnels pour DisjunctionConstraint (Partie 8).
 */
public class DisjunctionConstraintTests {

    public boolean testGetActivities() {
        Activity a1 = new Activity("A1", 10);
        Activity a2 = new Activity("A2", 5);
        Activity a3 = new Activity("A3", 15);

        Constraint c1 = new PrecedenceConstraint(a1, a2);
        Constraint c2 = new MeetConstraint(a2, a3);
        DisjunctionConstraint disj = new DisjunctionConstraint(c1, c2);

        Set<Activity> expected = new HashSet<>();
        expected.add(a1);
        expected.add(a2);
        expected.add(a3);

        return expected.equals(disj.getActivities());
    }

    public boolean testIsSatisfied() {
        Activity a1 = new Activity("A1", 10);
        Activity a2 = new Activity("A2", 5);
        Activity a3 = new Activity("A3", 15);

        Constraint c1 = new PrecedenceConstraint(a1, a2);
        Constraint c2 = new MeetConstraint(a2, a3);
        DisjunctionConstraint disj = new DisjunctionConstraint(c1, c2);

        Map<Activity, Integer> sched = new HashMap<>();

        // cas 1 : c1 vraie, c2 fausse → disj vraie
        sched.put(a1, 0);
        sched.put(a2, 20);
        sched.put(a3, 40);
        boolean ok1 = c1.isSatisfied(sched) && !c2.isSatisfied(sched) && disj.isSatisfied(sched);

        // cas 2 : c1 fausse, c2 vraie → disj vraie
        sched.put(a1, 10);
        sched.put(a2, 10);
        sched.put(a3, 25); // meet exact: a2(10..15) puis a3 à 25 (FAUX) → corrigeons: a3 à 15
        sched.put(a3, 15);
        boolean ok2 = !c1.isSatisfied(sched) && c2.isSatisfied(sched) && disj.isSatisfied(sched);

        // cas 3 : les deux fausses → disj fausse
        sched.put(a1, 10);
        sched.put(a2, 10);
        sched.put(a3, 16); // pas un meet exact et c1 reste faux
        boolean ok3 = !c1.isSatisfied(sched) && !c2.isSatisfied(sched) && !disj.isSatisfied(sched);

        // cas 4 : les deux vraies → disj vraie
        sched.put(a1, 0);
        sched.put(a2, 10); // a1(0..10) → c1 vrai
        sched.put(a3, 15); // a2(10..15) → meet vrai
        boolean ok4 = c1.isSatisfied(sched) && c2.isSatisfied(sched) && disj.isSatisfied(sched);

        return ok1 && ok2 && ok3 && ok4;
    }

    public static void main(String[] args) {
        DisjunctionConstraintTests t = new DisjunctionConstraintTests();
        boolean ok = true;
        ok = ok && t.testGetActivities();
        ok = ok && t.testIsSatisfied();
        System.out.println(ok ? "All tests passed (DisjunctionConstraint)" : "At least one test failed (DisjunctionConstraint)");
    }
}

