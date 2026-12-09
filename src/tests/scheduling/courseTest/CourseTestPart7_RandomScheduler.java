/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


import schedulingtests.solvers.RandomSchedulerTests;

/**
 * Tests officiels — Partie 7 : Génération aléatoire d’emplois du temps
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart7_RandomScheduler {
    private CourseTestPart7_RandomScheduler() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            java.util.Random random = new java.util.Random(12345L);
            RandomSchedulerTests r = new RandomSchedulerTests(random);
            ok &= r.testGenerateOneSchedule();
            ok &= r.testGenerateSchedule();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? "✅ Tous les tests de CourseTestPart7_RandomScheduler passent" : "❌ Des tests échouent dans CourseTestPart7_RandomScheduler");
    }
}

