/*
 * Démos Fil rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Chaque classe exécutable illustre les fonctionnalités de la partie correspondante.
 */
package scheduling.demo;

/**
 * Démonstration globale du fil rouge.
 * <p>
 * Cette classe enchaîne les démonstrations des parties 1 à 8 :
 * </p>
 * <ul>
 * <li>Partie 1 : Activités & premières contraintes</li>
 * <li>Parties 2–3 : Tri topologique & planning (version basique)</li>
 * <li>Partie 4 : Contraintes de précédence avec délai (gap)</li>
 * <li>Partie 5 : Contraintes factorisées & tri/schedule « factored »</li>
 * <li>Partie 6 : Contraintes génériques & Verifier</li>
 * <li>Partie 7 : Génération aléatoire d’emplois du temps</li>
 * <li>Partie 8 (optionnelle) : Contraintes composites (négation,
 * disjonction)</li>
 * </ul>
 *
 * <p>
 * L’objectif est de pouvoir lancer rapidement toutes les démos pour vérifier
 * le bon fonctionnement global du projet.
 * </p>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public final class DemoGlobal {

    /**
     * Constructeur privé : cette classe ne doit pas être instanciée.
     */
    private DemoGlobal() {
    }

    /**
     * Point d'entrée de la démonstration globale.
     *
     * @param args arguments de la ligne de commande (ignorés ici)
     */
    public static void main(String[] args) {

        System.out.println("============================================================");
        System.out.println("=== Démo globale fil rouge — Emplois du temps (Parties 1–8) ===");
        System.out.println("============================================================\n");

        // Partie 1 : Activités & contraintes simples
        System.out.println("\n>>> Lancement DemoPart1_Activities (Partie 1)");
        DemoPart1_Activities.main(new String[0]);

        // Parties 2–3 : Tri topologique & planning (basique)
        System.out.println("\n>>> Lancement DemoPart2_3_TopologicalSort (Parties 2–3)");
        DemoPart2_3_TopologicalSort.main(new String[0]);

        // Partie 4 : Contraintes avec délai (PrecedenceConstraintWithGap)
        System.out.println("\n>>> Lancement DemoPart4_GapConstraints (Partie 4)");
        DemoPart4_GapConstraints.main(new String[0]);

        // Partie 5 : Contraintes factorisées & tri factored
        System.out.println("\n>>> Lancement DemoPart5_Factored (Partie 5)");
        DemoPart5_Factored.main(new String[0]);

        // Partie 6 : Contraintes génériques & Verifier
        System.out.println("\n>>> Lancement DemoPart6_GenericConstraintsAndVerifier (Partie 6)");
        DemoPart6_GenericConstraintsAndVerifier.main(new String[0]);

        // Partie 7 : RandomScheduler
        System.out.println("\n>>> Lancement DemoPart7_RandomScheduler (Partie 7)");
        DemoPart7_RandomScheduler.main(new String[0]);

        // Partie 8 : Contraintes composites (optionnelle)
        System.out.println("\n>>> Lancement DemoPart8_Composite (Partie 8 — optionnelle)");
        try {
            DemoPart8_Composite.main(new String[0]);
        } catch (Throwable t) {
            System.out.println("Partie 8 non disponible ou erreur : " + t.getMessage());
        }

        System.out.println("\n============================================================");
        System.out.println("=== Fin de la démonstration globale du fil rouge ===");
        System.out.println("============================================================");
    }
}

