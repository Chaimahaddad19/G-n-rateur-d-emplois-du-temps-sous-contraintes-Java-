package scheduling.factoredconstraints;

import scheduling.activities.*;

public class MeetConstraintTestExecutable {

    public static void main(String[] args) {
        System.out.println("=== Lancement des tests pour la classe MeetConstraint ===");

        // Préparation des activités
        Activity a1 = new Activity("Cours Java", 3);
        Activity a2 = new Activity("TP Java", 2);

        // Test 1 : Création d'une contrainte simple
        MeetConstraint mc1 = new MeetConstraint(a1, a2);
        assertTest(mc1.getFirst().equals(a1), "getFirst() retourne la bonne activité");
        assertTest(mc1.getSecond().equals(a2), "getSecond() retourne la bonne activité");

        // Test 2 : Contrainte satisfaite (fin de la première = début de la seconde)
        int debutA1 = 0;
        int debutA2 = debutA1 + a1.getDuration(); // 0 + 3 = 3
        assertTest(mc1.isSatisfied(debutA1, debutA2), "Contrainte satisfaite si la première finit exactement au début de la seconde");

        // Test 3 : Contrainte non satisfaite (fin différent)
        assertTest(!mc1.isSatisfied(debutA1, debutA2 + 1), "Contrainte non satisfaite si la fin ne correspond pas");

        // Test 4 : Contrainte avec durée nulle
        Activity a3 = new Activity("Pause", 0);
        MeetConstraint mc2 = new MeetConstraint(a3, a2);
        int debutA3 = 0;
        int debutA2PourA3 = debutA3 + a3.getDuration(); // 0 + 0 = 0
        assertTest(mc2.isSatisfied(debutA3, debutA2PourA3), "Contrainte satisfaite avec une activité de durée nulle");

        // Test 5 : Même activité pour first et second
        MeetConstraint mc3 = new MeetConstraint(a1, a1);
        int debutSecond = debutA1 + a1.getDuration(); // 0 + 3 = 3
        assertTest(mc3.isSatisfied(debutA1, debutSecond), "Contrainte satisfaite si les deux activités sont identiques");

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

