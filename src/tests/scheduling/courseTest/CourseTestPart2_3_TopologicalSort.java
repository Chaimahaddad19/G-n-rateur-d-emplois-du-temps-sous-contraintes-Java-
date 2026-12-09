/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


import schedulingtests.basictopologicalsort.TopologicalSorterTests;

/**
 * Tests officiels — Parties 2 et 3 : Tri topologique (brute force et linéaire)
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart2_3_TopologicalSort {
    private CourseTestPart2_3_TopologicalSort() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            TopologicalSorterTests t = new TopologicalSorterTests();
            ok &= t.testBruteForceSort();
            ok &= t.testSchedule();
            ok &= t.testLinearTimeSort();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? "✅ Tous les tests de CourseTestPart2_3_TopologicalSort passent" : "❌ Des tests échouent dans CourseTestPart2_3_TopologicalSort");
    }
}

