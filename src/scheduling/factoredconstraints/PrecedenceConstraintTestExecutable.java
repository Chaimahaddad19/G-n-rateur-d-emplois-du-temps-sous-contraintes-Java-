package scheduling.factoredconstraints;

import scheduling.activities.*;

public class PrecedenceConstraintTestExecutable {

    public static void main(String[] args) {
        System.out.println("=== Lancement des tests pour la classe PrecedenceConstraint ===");

        // Préparation des activités
        Activity a1 = new Activity("Cours Java", 3);
        Activity a2 = new Activity("TP Java", 2);

        // Test 1 : Création d'une contrainte simple
        PrecedenceConstraint pc1 = new PrecedenceConstraint(a1, a2);
        assertTest(pc1.getFirst().equals(a1), "getFirst() retourne la bonne activité");
        assertTest(pc1.getSecond().equals(a2), "getSecond() retourne la bonne activité");

        // Test 2 : Contrainte satisfaite (fin de a1 avant début de a2)
        int debutA1 = 0;
        int debutA2 = 5;
        assertTest(pc1.isSatisfied(debutA1, debutA2), "Contrainte satisfaite si la première finit avant la seconde");

        // Test 3 : Contrainte juste satisfaite (fin de a1 pile au début de a2)
        debutA1 = 0;
        debutA2 = 3;
        assertTest(pc1.isSatisfied(debutA1, debutA2),
                "Contrainte satisfaite si la première finit pile au début de la seconde");

        // Test 4 : Contrainte non satisfaite (chevauchement)
        debutA1 = 2;
        debutA2 = 3;
        assertTest(!pc1.isSatisfied(debutA1, debutA2),
                "Contrainte non satisfaite si la première ne finit pas avant la seconde");

        // Test 5 : Contrainte avec durée nulle
        Activity a3 = new Activity("Pause", 0);
        PrecedenceConstraint pc2 = new PrecedenceConstraint(a3, a2);
        debutA1 = 1;
        debutA2 = 1;
        assertTest(pc2.isSatisfied(debutA1, debutA2), "Contrainte satisfaite si la première a une durée nulle");

        // Test 6 : Contrainte avec même activité pour first et second
        PrecedenceConstraint pc3 = new PrecedenceConstraint(a1, a1);
        debutA1 = 0;
        debutA2 = 3;
        assertTest(pc3.isSatisfied(debutA1, debutA2),
                "Contrainte satisfaite si c'est la même activité et la durée est respectée");

        System.out.println("=== Tests terminés ===");
    }

    private static void assertTest(boolean condition, String message) {
        if (condition) {
            System.out.println("[OK] " + message);
        } else {
            System.err.println("[ECHEC] " + message);
        }
    }
}
