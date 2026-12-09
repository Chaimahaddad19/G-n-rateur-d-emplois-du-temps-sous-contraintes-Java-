/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 * Aucun framework externe (JUnit) n'est requis.
 */
package tests.scheduling.courseTest;


// Aucune classe de tests officielle fournie pour la partie 8 dans schedulingtests.jar.

/**
 * Partie 8 (optionnelle) : Contraintes composites — placeholder
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart8_Composite {
    private CourseTestPart8_Composite() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        System.out.println("=== Test Part 8.4  ===");
        invoke("tests.scheduling.NegationConstraintTests");
        invoke("tests.scheduling.DisjunctionConstraintTests");
        System.out.println("=== Fin Test Part 8.4 ===");
    }

    private static void invoke(String fqcn) {
        try {
            Class<?> c = Class.forName(fqcn);
            c.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
            System.out.println("[OK] " + fqcn);
        } catch (Throwable t) {
            System.out.println("[FAIL] " + fqcn + " : " + t);
        }
    }
}

