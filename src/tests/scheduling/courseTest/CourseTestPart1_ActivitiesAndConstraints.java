/*
 * Tests custom - Fil rouge Emplois du temps (Université de Caen, L2 POO Java)
 * Auteur: Chaima HADDAD  - Paul GOUIN
 * Ces tests s'appuient sur les consignes officielles Unicaen et les packages schedulingtests.jar.
 *
 */
package tests.scheduling.courseTest;


import schedulingtests.activities.ActivityTests;
import schedulingtests.basicconstraints.MeetConstraintTests;
import schedulingtests.basicconstraints.PrecedenceConstraintTests;

/**
 * Tests officiels — Partie 1 : Activités et premières contraintes
 * <p>Basé sur les packages fournis dans schedulingtests.jar.</p>
 * @author Chaima HADDAD  - Paul GOUIN
 */
public final class CourseTestPart1_ActivitiesAndConstraints {
    private CourseTestPart1_ActivitiesAndConstraints() { /* utilitaire */ }
    /**
     * Point d'entrée.
     * @param args ignorés
     */
    public static void main(String[] args) {
        boolean ok = true;
        try {
            ok &= new ActivityTests().testGetDescription();
            ok &= new ActivityTests().testGetDuration();
            ok &= new PrecedenceConstraintTests().testGetFirst();
            ok &= new PrecedenceConstraintTests().testGetSecond();
            ok &= new PrecedenceConstraintTests().testIsSatisfied();
            ok &= new MeetConstraintTests().testGetFirst();
            ok &= new MeetConstraintTests().testGetSecond();
            ok &= new MeetConstraintTests().testIsSatisfied();
        } catch (Throwable t) {
            t.printStackTrace(System.out);
            ok = false;
        }
        System.out.println(ok ? " Tous les tests de CourseTestPart1_ActivitiesAndConstraints passent" : " Des tests échouent dans CourseTestPart1_ActivitiesAndConstraints");
    }
}

