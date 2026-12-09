/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


import schedulingtests.factoredconstraints.MeetConstraintTests;
import schedulingtests.factoredconstraints.PrecedenceConstraintTests;
import schedulingtests.factoredconstraints.PrecedenceConstraintWithGapTests;
import schedulingtests.factoredtopologicalsort.TopologicalSorterTests;

/**
 * Tests officiels — Partie 5 : Factorisation des contraintes et tri topologique
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart5_Factored {
    private CourseTestPart5_Factored() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            ok &= new PrecedenceConstraintTests().testIsSatisfied();
            ok &= new PrecedenceConstraintTests().testExtends();
            ok &= new MeetConstraintTests().testIsSatisfied();
            ok &= new MeetConstraintTests().testExtends();
            ok &= new PrecedenceConstraintWithGapTests().testIsSatisfied();
            ok &= new PrecedenceConstraintWithGapTests().testExtends();
            ok &= new TopologicalSorterTests().testBruteForceSort();
            ok &= new TopologicalSorterTests().testSchedule();
            ok &= new TopologicalSorterTests().testLinearTimeSort();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? "✅ Tous les tests de CourseTestPart5_Factored passent" : "❌ Des tests échouent dans CourseTestPart5_Factored");
    }
}

