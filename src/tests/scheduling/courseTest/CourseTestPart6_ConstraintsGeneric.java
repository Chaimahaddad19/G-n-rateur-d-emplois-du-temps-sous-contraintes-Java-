/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;

import schedulingtests.constraints.MaxSpanConstraintTests;
import schedulingtests.constraints.MeetConstraintTests;
import schedulingtests.constraints.PrecedenceConstraintTests;
import schedulingtests.constraints.PrecedenceConstraintWithGapTests;
import schedulingtests.constraints.UnaryConstraintTests;
import schedulingtests.solvers.TopologicalSorterTests;
import schedulingtests.solvers.VerifierTests;

/**
 * Tests officiels — Partie 6 : Contraintes d’arité quelconque et adaptation des solveurs
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart6_ConstraintsGeneric {

    private CourseTestPart6_ConstraintsGeneric() {
        // utilitaire, pas d'instance
    }

    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            ok &= new PrecedenceConstraintTests().testExtends();
            ok &= new PrecedenceConstraintTests().testImplements();
            ok &= new PrecedenceConstraintTests().testGetActivities();
            ok &= new PrecedenceConstraintTests().testGetFirst();
            ok &= new PrecedenceConstraintTests().testGetSecond();
            ok &= new PrecedenceConstraintTests().testIsSatisfied();
            ok &= new PrecedenceConstraintTests().testIsSatisfiedMap();

            ok &= new MeetConstraintTests().testExtends();
            ok &= new MeetConstraintTests().testImplements();
            ok &= new MeetConstraintTests().testGetActivities();
            ok &= new MeetConstraintTests().testGetFirst();
            ok &= new MeetConstraintTests().testGetSecond();
            ok &= new MeetConstraintTests().testIsSatisfied();
            ok &= new MeetConstraintTests().testIsSatisfiedMap();

            ok &= new PrecedenceConstraintWithGapTests().testExtends();
            ok &= new PrecedenceConstraintWithGapTests().testImplements();
            ok &= new PrecedenceConstraintWithGapTests().testGetActivities();
            ok &= new PrecedenceConstraintWithGapTests().testGetFirst();
            ok &= new PrecedenceConstraintWithGapTests().testGetSecond();
            ok &= new PrecedenceConstraintWithGapTests().testIsSatisfied();
            ok &= new PrecedenceConstraintWithGapTests().testIsSatisfiedMap();

            ok &= new UnaryConstraintTests().testImplements();
            ok &= new UnaryConstraintTests().testGetActivities();
            ok &= new UnaryConstraintTests().testIsSatisfiedMap();

            ok &= new MaxSpanConstraintTests().testImplements();
            ok &= new MaxSpanConstraintTests().testGetActivities();
            ok &= new MaxSpanConstraintTests().testIsSatisfiedMap();

            ok &= new TopologicalSorterTests().testBruteForceSort();
            ok &= new TopologicalSorterTests().testSchedule();
            ok &= new TopologicalSorterTests().testLinearTimeSort();

            ok &= new VerifierTests().testUnsatisfied();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }

        System.out.println(
                ok
                        ? "Tous les tests de CourseTestPart6_ConstraintsGeneric passent"
                        : "Des tests échouent dans CourseTestPart6_ConstraintsGeneric"
        );
    }
}

