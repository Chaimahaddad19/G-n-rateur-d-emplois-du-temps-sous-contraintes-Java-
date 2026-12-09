/*
 * Démos Fil Rouge — Emplois du temps (Université de Caen — L2 POO Java)
 * Auteur : Chaima HADDAD  - Paul GOUIN
 * Lanceur générique permettant d’exécuter les démos d’une partie spécifique
 * depuis la ligne de commande.
 */
package scheduling;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Lanceur de démos du fil rouge.
 *
 * <p>
 * Permet d’exécuter depuis le terminal une partie précise de la démo :
 * </p>
 *
 * <pre>
 *   java scheduling.demo 3
 *   java scheduling.demo all
 *   java scheduling.demo global
 * </pre>
 *
 * <p>
 * Ce lanceur est pratique pour corriger ou tester une seule partie sans avoir
 * à passer par le menu interactif.
 * </p>
 *
 * <p>
 * Les mappings sont définis dans {@link #PART_TO_DEMO}. Chaque numéro
 * correspond
 * à une classe de démonstration de {@code scheduling.demo}.
 * </p>
 *
 * Auteur : Chaima HADDAD  - Paul GOUIN
 */
public final class Demo {

    /**
     * Association entre un numéro de partie et le nom complet
     * de la classe de démonstration correspondante.
     *
     * <p>
     * L'utilisation d'un {@code LinkedHashMap} garantit l'ordre d'insertion
     * (utile si un jour on affiche les clés dans l'ordre).
     * </p>
     */
    private static final Map<String, String> PART_TO_DEMO = new LinkedHashMap<>();

    static {
        PART_TO_DEMO.put("1", "scheduling.demo.DemoPart1_Activities");
        PART_TO_DEMO.put("2", "scheduling.demo.DemoPart2_3_TopologicalSort");
        PART_TO_DEMO.put("3", "scheduling.demo.DemoPart2_3_TopologicalSort");
        PART_TO_DEMO.put("4", "scheduling.demo.DemoPart4_GapConstraints");
        PART_TO_DEMO.put("5", "scheduling.demo.DemoPart5_Factored");
        PART_TO_DEMO.put("6", "scheduling.demo.DemoPart6_GenericConstraintsAndVerifier");
        PART_TO_DEMO.put("7", "scheduling.demo.DemoPart7_RandomScheduler");
        PART_TO_DEMO.put("8", "scheduling.demo.DemoPart8_Composite");

        // Alias pratiques
        PART_TO_DEMO.put("all", "scheduling.demo.DemoGlobal");
        PART_TO_DEMO.put("global", "scheduling.demo.DemoGlobal");
    }

    /**
     * Constructeur privé : cette classe ne doit pas être instanciée.
     */
    private Demo() {
    }

    /**
     * Point d'entrée du lanceur de démos.
     *
     * @param args un seul argument attendu : le numéro de la partie ou "global"
     */
    public static void main(String[] args) {

        if (args.length == 0) {
            usage();
            return;
        }

        String key = args[0].toLowerCase().trim();
        String classNameToRun = PART_TO_DEMO.get(key);

        if (classNameToRun == null) {
            System.out.println("[ERREUR] Partie inconnue : " + key);
            usage();
            return;
        }

        System.out.println(">>> Lancement de : " + classNameToRun);
        System.out.println("------------------------------------------------------------");

        if (!invokeMain(classNameToRun)) {
            System.out.println("[ERREUR] Impossible d'exécuter : " + classNameToRun);
        }
    }

    /**
     * Affiche les instructions d'utilisation du lanceur.
     */
    private static void usage() {
        System.out.println("Usage : java scheduling.demo <partie>");
        System.out.println("Où <partie> e {1, 2, 3, 4, 5, 6, 7, 8, all, global}");
    }

    /**
     * Appelle la méthode main(String[]) d'une classe donnée via introspection.
     *
     * @param fqcn nom complet (Fully Qualified Class Name)
     * @return true si le main a été exécuté, false en cas d'erreur
     */
    private static boolean invokeMain(String fqcn) {
        try {
            Class<?> clazz = Class.forName(fqcn);
            Method mainMethod = clazz.getMethod("main", String[].class);

            // Appel de la méthode main
            mainMethod.invoke(null, (Object) new String[0]);

            return true;

        } catch (Throwable error) {
            System.out.println("[ERREUR] " + error);
            return false;
        }
    }
}

