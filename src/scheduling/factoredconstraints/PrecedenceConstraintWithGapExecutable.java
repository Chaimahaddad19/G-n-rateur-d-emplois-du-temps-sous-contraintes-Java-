package scheduling.factoredconstraints;

import scheduling.activities.*;

public class PrecedenceConstraintWithGapExecutable {

    public static void main(String[] args) {
        System.out.println("=== Lancement des tests pour PrecedenceConstraintWithGap ===");

        // Préparation des activités
        Activity act1 = new Activity("aller a l'ecole", 15);
        Activity act2 = new Activity("attacher velo", 1);
        Activity act3 = new Activity("se rendre en cours", 5);
        Activity act4 = new Activity("ecouter cours", 75);

        // Test 1 : Création d'une contrainte avec gap
        PrecedenceConstraintWithGap gap1 = new PrecedenceConstraintWithGap(act1, act2, 5, 20);
        assertTest(gap1.getFirst().equals(act1), "getFirst() retourne la bonne activité");
        assertTest(gap1.getSecond().equals(act2), "getSecond() retourne la bonne activité");
        assertTest(gap1.getMinGap() == 5, "getMinGap() retourne le bon minimum");
        assertTest(gap1.getMaxGap() == 20, "getMaxGap() retourne le bon maximum");

        // Test 2 : Contrainte satisfaite (écart dans la plage)
        int debutAct1 = 100;
        int debutAct2 = 115; // fin act1 = 100 + 15 = 115 ; écart = 0
        assertTest(!gap1.isSatisfied(debutAct1, debutAct2), "Contrainte non satisfaite si écart = 0 (trop court)");

        debutAct2 = 120; // écart = 5 -> minGap
        assertTest(gap1.isSatisfied(debutAct1, debutAct2), "Contrainte satisfaite si écart = minGap");

        debutAct2 = 135; // écart = 20 -> maxGap
        assertTest(gap1.isSatisfied(debutAct1, debutAct2), "Contrainte satisfaite si écart = maxGap");

        debutAct2 = 140; // écart = 25 -> trop grand
        assertTest(!gap1.isSatisfied(debutAct1, debutAct2), "Contrainte non satisfaite si écart > maxGap");

        // Test 3 : Inversion des activités
        assertTest(!gap1.isSatisfied(150, 120), "Contrainte non satisfaite si l'ordre est inversé");

        // Test 4 : Autre contrainte
        PrecedenceConstraintWithGap gap2 = new PrecedenceConstraintWithGap(act2, act3, 0, 10);
        assertTest(gap2.isSatisfied(200, 201), "Contrainte satisfaite avec écart = 1");
        assertTest(gap2.isSatisfied(200, 210), "Contrainte satisfaite avec écart = maxGap");
        assertTest(!gap2.isSatisfied(200, 215), "Contrainte non satisfaite avec écart > maxGap");

        // Test 5 : Contrainte sur act3 -> act4
        PrecedenceConstraintWithGap gap3 = new PrecedenceConstraintWithGap(act3, act4, 10, 30);
        assertTest(gap3.isSatisfied(500, 515), "Écart = minGap");
        assertTest(gap3.isSatisfied(500, 535), "Écart = maxGap");
        assertTest(!gap3.isSatisfied(500, 540), "Écart > maxGap");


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

