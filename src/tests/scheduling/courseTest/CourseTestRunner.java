/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


/**
 * Lanceur global : exécute l'ensemble des tests par partie,
 * conformément au découpage de l'énoncé Unicaen.
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestRunner {
    private CourseTestRunner() { /* utilitaire */ }

    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            CourseTestPart1_ActivitiesAndConstraints.main(new String[0]);
            CourseTestPart2_3_TopologicalSort.main(new String[0]);
            CourseTestPart4_GapConstraints.main(new String[0]);
            CourseTestPart5_Factored.main(new String[0]);
            CourseTestPart6_ConstraintsGeneric.main(new String[0]);
            CourseTestPart7_RandomScheduler.main(new String[0]);
            CourseTestPart8_Composite.main(new String[0]);
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? "✅ CourseTestRunner — OK" : "❌ CourseTestRunner — ÉCHEC");
    }
}

