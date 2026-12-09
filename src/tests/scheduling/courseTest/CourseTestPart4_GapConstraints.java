/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


import schedulingtests.basicconstraints.PrecedenceConstraintWithGapTests;

/**
 * Tests officiels — Partie 4 : Contraintes de précédence avec délai
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart4_GapConstraints {
    private CourseTestPart4_GapConstraints() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            PrecedenceConstraintWithGapTests t = new PrecedenceConstraintWithGapTests();
            ok &= t.testExtends();
            ok &= t.testGetFirst();
            ok &= t.testGetSecond();
            ok &= t.testIsSatisfied();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? "✅ Tous les tests de CourseTestPart4_GapConstraints passent" : "❌ Des tests échouent dans CourseTestPart4_GapConstraints");
    }
}

