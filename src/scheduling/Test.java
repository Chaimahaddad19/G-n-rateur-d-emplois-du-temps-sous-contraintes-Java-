package scheduling;

import java.lang.reflect.*;
import java.util.*;

/**
 * Test : lanceur générique des tests du fil rouge (par numéro de partie).
 *
 * <p>
 * Cette classe permet d’exécuter facilement :
 * </p>
 * <ul>
 * <li>les tests des différentes parties du cours (CourseTestPartX)</li>
 * <li>les tests globaux du projet (GlobalTest)</li>
 * <li>ou tous les tests d'un coup via "all" ou "global"</li>
 * </ul>
 *
 * <p>
 * <strong>Exemples d’utilisation :</strong>
 * </p>
 *
 * <pre>
 *   java scheduling.Test 7
 *   java scheduling.Test all
 *   java scheduling.Test global
 *
 *   // Avec classpath complet :
 *   java -cp "../build;../lib/schedulingtests.jar;." scheduling.Test 3
 *   java -cp "../build;../lib/schedulingtests.jar;." scheduling.Test
 * </pre>
 *
 * <p>
 * Si aucun argument n’est fourni : <br>
 * → {@code scheduling.GlobalTest} est automatiquement exécuté.
 * </p>
 *
 * <p>
 * Ce lanceur utilise la RÉFLEXION Java (via {@link Class#forName(String)}
 * et {@link Method#invoke(Object, Object...)}) pour appeler dynamiquement
 * la méthode {@code main(String[])} des classes de tests.
 * </p>
 */
public class Test {

    /**
     * Mapping entre un numéro de partie et la classe de test correspondante.
     *
     * <p>
     * L’utilisation d’un {@link LinkedHashMap} garantit que l’ordre
     * d’insertion est conservé (ce n’est pas obligatoire ici mais propre).
     * </p>
     *
     * <p>
     * Les classes référencées proviennent du jar de tests fourni
     * (schedulingtests.jar), sauf global/all qui pointent vers nos classes.
     * </p>
     */
    private static final Map<String, String> PART_TO_TEST = new LinkedHashMap<>();
    static {
        // Tests officiels du cours (fournis dans schedulingtests.jar)
        PART_TO_TEST.put("1", "tests.scheduling.courseTest.CourseTestPart1_ActivitiesAndConstraints");
        PART_TO_TEST.put("2", "tests.scheduling.courseTest.CourseTestPart2_3_TopologicalSort");
        PART_TO_TEST.put("3", "tests.scheduling.courseTest.CourseTestPart2_3_TopologicalSort");
        PART_TO_TEST.put("4", "tests.scheduling.courseTest.CourseTestPart4_BruteForce");
        PART_TO_TEST.put("5", "tests.scheduling.courseTest.CourseTestPart5_Factored");
        PART_TO_TEST.put("6", "tests.scheduling.courseTest.CourseTestPart6_Constraints");
        PART_TO_TEST.put("7", "tests.scheduling.courseTest.CourseTestPart7_RandomScheduler");
        PART_TO_TEST.put("8", "tests.scheduling.courseTest.CourseTestPart8_Composite");

        // Alias : toutes les parties → GlobalTest
        PART_TO_TEST.put("all", "scheduling.GlobalTest");
        PART_TO_TEST.put("global", "scheduling.GlobalTest");
    }

    /**
     * Point d’entrée principal du lanceur de tests.
     *
     * <p>
     * Comportement :
     * </p>
     * <ul>
     * <li>0 argument → exécute automatiquement {@link scheduling.GlobalTest}</li>
     * <li>1 argument → recherche la classe correspondante dans
     * {@link #PART_TO_TEST}</li>
     * <li>Si la clé n'existe pas → affiche un message d'erreur + usage()</li>
     * <li>Sinon → exécute la classe ciblée via réflexion</li>
     * </ul>
     *
     * @param args argument optionnel : numéro de partie ou "all"
     */
    public static void main(String[] args) {

        // ----------------------------------------------
        // 1) Aucun argument : on lance GlobalTest par défaut
        // ----------------------------------------------
        if (args.length == 0) {
            System.out.println("[Info] Aucun argument fourni → exécution de scheduling.GlobalTest\n");
            invokeMain("scheduling.GlobalTest");
            return;
        }

        // Récupère la clé demandée par l’utilisateur
        String key = args[0].toLowerCase();

        // Cherche la classe correspondante dans la map PART_TO_TEST
        String fqcn = PART_TO_TEST.get(key);

        // Si aucune correspondance → message d’erreur + aide
        if (fqcn == null) {
            System.out.println("[Erreur] Partie inconnue : " + key);
            usage();
            return;
        }

        // ----------------------------------------------
        // 2) Tente d’exécuter la classe ciblée via réflexion
        // ----------------------------------------------
        if (!invokeMain(fqcn)) {
            System.out.println("[Erreur] Classe introuvable : " + fqcn);
            System.out.println("Astuce : si vous n'avez que CourseTestRunner installé, lancez :");
            System.out.println("         java scheduling.Test all");
        }
    }

    /**
     * Affiche un message d'utilisation pour guider l’utilisateur.
     */
    private static void usage() {
        System.out.println("Usage : java scheduling.Test <partie>");
        System.out.println(" <partie> e {1,2,3,4,5,6,7,8, all, global}");
        System.out.println("Sans argument → exécute scheduling.GlobalTest");
    }

    /**
     * Appelle la méthode main(String[]) d’une classe via réflexion.
     *
     * <p>
     * Étapes techniques :
     * </p>
     * <ul>
     * <li>chargement de la classe avec {@code Class.forName(fqcn)}</li>
     * <li>récupération de sa méthode {@code main(String[])}</li>
     * <li>appel de cette méthode (équivalent à main())</li>
     * </ul>
     *
     * @param fqcn nom complet de la classe (Fully Qualified Class Name)
     * @return true si l'exécution a réussi, false si la classe est introuvable
     */
    private static boolean invokeMain(String fqcn) {
        try {
            // Charge la classe par son nom complet
            Class<?> c = Class.forName(fqcn);

            // Récupère la méthode main(String[])
            Method m = c.getMethod("main", String[].class);

            // Appelle main(null, new String[0]) via réflexion
            m.invoke(null, (Object) new String[0]);

            return true;

        } catch (Throwable t) {
            // Toutes les erreurs (classe absente, exception dans le test, etc.)
            System.out.println(t.toString());
            return false;
        }
    }
}

