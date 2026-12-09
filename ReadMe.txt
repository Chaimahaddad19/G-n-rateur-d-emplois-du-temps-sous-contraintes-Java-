===========================================================================
                         TP Fil Rouge - Emplois du Temps
                            Rendu 1 : Parties 1 et 2
===========================================================================

Équipe :
--------
Nom : HADDAD
Prénom : Chaima
Numéro étudiant : 22510751

Nom : GOUIN
Prénom : Paul
Numéro étudiant : 22505757

 #############################################################
 ################### Résumé du fil rouge : ###################
 #############################################################

L'objectif de ce projet fil rouge est d'apprendre les bases de la programmation
orientée objet(POO) en Java à travers la création d'une application de gestion
d'emploi du temps, soumise à des contraintes de planification.

Ce projet nous a permis de :
- Manipuler les concepts fondamentaux de la POO (classes, objets, encapsulation, interfaces, héritage, classes abstraites),
- Travailler avec des collections Java (HashSet, ArrayList, HashMap),
- Implémenter des contraintes de précédence entre des activités,
- Mettre en œuvre un tri topologique par force brute,
- Générer un emploi du temps valide à partir de ces contraintes.
- Concevoir des tests unitaires pour valider le bon fonctionnement de notre code.

#############################################################
#### Bilan général et conformité intégrale du projet : ######
#############################################################

* Nous confirmons avoir réalisé l'ensemble des questions exercices et sous-exercices du fil rouge
     -Cela inclut toutes les parties 1 à 8, sans aucune omission.

* Tous les exercices optionnels ont été réalisés
     -Tri topologique linéaire (Partie 3)
     -Contraintes composites (Partie 8)
     -Toutes les démos et classes exécutables associées

* Tous les tests fournis dans schedulingtests.jar passent parfaitement
  -Nous avons exécuté l'ensemble des batteries de tests associées :

      - Test Part1 Activities And Constraints
      - Test Part2 3 TopologicalSort
      - Test Part4 GapConstraints
      - Test Part5 Factored
      - Test Part6 Constraints Generic
      - Test Part7 Random scheduler
      - Test Part8 Composite

- Tous les tests affichent : “All tests passed”.
 #########################################################
 ################### Parties traitées dans ce rendu : ####
 #########################################################

 Partie 1 : Activités et premières contraintes
     - scheduling.activities
     - scheduling.basicconstraints (PrecedenceConstraint, MeetConstraint)

 Partie 2 : Tri topologique
     - scheduling.basictopologicalsort (TopologicalSorter.bruteForceSort())

 Partie 3 : Tri topologique linéaire
     - scheduling.basictopologicalsort (TopologicalSorter.linearTimeSort())

 Partie 4 : Contraintes avec délai
     - scheduling.basicconstraints.PrecedenceConstraintWithGap

 Partie 5 : Contraintes factorisées
     - scheduling.factoredconstraints
     - scheduling.factoredtopologicalsort

 Partie 6 : Contraintes d’arité quelconque
     - scheduling.constraints.*

 Partie 7 : Générateur aléatoire d’emplois du temps
     - scheduling.solvers.*

 Partie 8 : Contraintes composites
     - scheduling.constraints.NegationConstraint
     - scheduling.constraints.DisjunctionConstraint


 ###############################################################
 ################### Résumé des emplacements ###################
 ###############################################################
    Code source : src/
    Librairies (JAR) : lib/
    Dossier de sortie (classes compilées) : build/
    Documentation JavaDoc : doc/

 #############################################################
 ################### Liste des commandes : ###################
 #############################################################

    # --- 1. COMPILATION (javac) ---

  Sous Windows :
 javac -d ../build -cp "../lib/schedulingtests.jar;."  scheduling/*.java scheduling/activities/*.java scheduling/basicconstraints/*.java scheduling/basictopologicalsort/*.java scheduling/factoredconstraints/*.java scheduling/factoredtopologicalsort/*.java scheduling/constraints/*.java scheduling/solvers/*.java tests/scheduling/*.java tests/scheduling/courseTest/*.java  scheduling/demo/*.java

  Sous Linux/macOS :
 javac  -d ../build -cp "../lib/schedulingtests.jar:."  scheduling/*.java scheduling/activities/*.java scheduling/basicconstraints/*.java scheduling/basictopologicalsort/*.java scheduling/factoredconstraints/*.java scheduling/factoredtopologicalsort/*.java scheduling/constraints/*.java scheduling/solvers/*.java tests/scheduling/*.java tests/scheduling/courseTest/*.java  scheduling/demo/*.java


  # --- 2. GÉNÉRATION JAVADOC ---

  Sous Windows :
javadoc -d ../doc -cp "../lib/schedulingtests.jar;."  scheduling/*.java scheduling/activities/*.java scheduling/basicconstraints/*.java scheduling/basictopologicalsort/*.java scheduling/factoredconstraints/*.java scheduling/factoredtopologicalsort/*.java scheduling/constraints/*.java scheduling/solvers/*.java tests/scheduling/*.java tests/scheduling/courseTest/*.java  scheduling/demo/*.java

  Sous Linux/macOS :
javadoc -d ../doc -cp "../lib/schedulingtests.jar:."  scheduling/*.java scheduling/activities/*.java scheduling/basicconstraints/*.java scheduling/basictopologicalsort/*.java scheduling/factoredconstraints/*.java scheduling/factoredtopologicalsort/*.java scheduling/constraints/*.java scheduling/solvers/*.java tests/scheduling/*.java tests/scheduling/courseTest/*.java  scheduling/demo/*.java

  # --- 3. EXÉCUTION (java) ---

 Action : Exécuter une démo spécifique ( java -cp "../build;../lib/schedulingtests.jar" scheduling.Test 1)
       remarque : les numéros des démos correspondent à l'ordre des parties du fil rouge (1 à 8)
            si vide la commande exécute les démos toutes les parties.
  Sous Windows :
 java -cp "../build;../lib/schedulingtests.jar" scheduling.Demo
  Sous Linux/macOS :
 java -cp "../build:../lib/schedulingtests.jar" scheduling.Demo

  Action : Exécuter un test spécifique ( java -cp "../build;../lib/schedulingtests.jar" scheduling.Demo 1)
       remarque : les numéros des tests correspondent à l'ordre des parties du fil rouge (1 à 8)
            si vide la commande exécute les tests toutes les parties.
  Sous Windows :
 java -cp "../build;../lib/schedulingtests.jar" scheduling.Test
  Sous Linux/macOS :
 java -cp "../build:../lib/schedulingtests.jar" scheduling.Test


  Action : Exécuter l'application principale (App)

  Sous Windows :
 java -cp "../build;../lib/schedulingtests.jar" scheduling.App
  Sous Linux/macOS :
 java -cp "../build:../lib/schedulingtests.jar" scheduling.App

  Action : Exécuter DemoCompositeConstraints

   Sous Windows :
  java -cp "../build;../lib/schedulingtests.jar" scheduling.demo.DemoCompositeConstraints
   Sous Linux/macOS :
  java -cp "../build:../lib/schedulingtests.jar" scheduling.demo.DemoCompositeConstraints



 #############################################################
 ################### Architecture projet : ###################
 #############################################################
README.txt


src/
|-- scheduling/
	|-- App.java
	|-- Demo.java
	|-- Test.java
    |-- activities/
    |     |-- Activity.java       <- Partie 1 : Activités

    |-- basicconstraints/         <- Partie 1 & 4 : Contraintes de précédence et délai
    |     |-- PrecedenceConstraint.java
    |     |-- MeetConstraint.java
    |     |-- PrecedenceConstraintWithGap.java

    |-- basictopologicalsort/     <- Partie 2 & 3 : Tri topologique (brute force / linéaire)
    |     |-- TopologicalSorter.java

    |-- factoredconstraints/      <- Partie 5 : Contraintes factorisées
    |     |-- BinaryConstraint.java
    |     |-- PrecedenceConstraint.java
    |     |-- MeetConstraint.java
    |     |-- PrecedenceConstraintWithGap.java

    |-- factoredtopologicalsort/   <- Partie 5 : Tri factorisé
    |     |-- TopologicalSorter.java

    |-- constraints/               <- Partie 6 & 8 : Contraintes d’arité / composites
    |     |-- Constraint.java
    |     |-- UnaryConstraint.java
    |     |-- MaxSpanConstraint.java
    |     |-- NegationConstraint.java
    |     |-- DisjunctionConstraint.java

    |-- solvers/                    <- Partie 7 : Générateur d’emplois du temps
          |-- TopologicalSorter.java
          |-- Verifier.java
          |-- RandomScheduler.java
    |-- demo/                       <- Démonstrations pour chaque partie
    |   |-- DemoPart1_Activities.java
    |   |-- DemoPart2_TopologicalSort.java
    |   |-- DemoPart3_TopologicalLinear.java
    |   |-- DemoPart4_PrecedenceWithGap.java
    |   |-- DemoPart5_FactoredConstraints.java
    |   |-- DemoPart6_GenericConstraintsAndVerifier.java
    |   |-- DemoPart7_Scheduler.java
    |   |-- DemoPart8_Composites.java
    |   |-- DemoCompositeConstraints.java
    |
|-- tests/
        |-- courseTest/             <- Tests officiels Unicaen (toutes parties 1–8)
         	|-- CourseTestPart1_ActivitiesAndConstraints.java
         	|-- CourseTestPart2_3_TopologicalSort.java
         	|-- CourseTestPart4_GapConstraints.java
         	|-- CourseTestPart5_Factored.java
         	|-- CourseTestPart6_ConstraintsGeneric.java
         	|-- CourseTestPart7_RandomScheduler.java
         	|-- CourseTestPart8_Composite.java
	 	|-- DisjunctionConstraintTests.java
     	|-- NegationConstraintTests.java

lib/
|-- schedulingtests.jar				<- Fichier fourni, NON à inclure dans l'archive

build/                              <- (vide ou généré localement après compilation)

doc/                                <- (généré localement après javadoc)


 #######################################################################
 ################### Liste des classes executables : ###################
 #######################################################################
Classe General (dans le package scheduling) :

   -Demo.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.Demo
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.Demo
  -Test.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.Test
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.Test
  -App.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.App
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.App


Classe Demo (dans le package scheduling.demo) :
  -DemoPart1_Activities.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart1_Activities
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart1_Activities
  -DemoPart2_3_TopologicalSort.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart2_3_TopologicalSort
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart2_3_TopologicalSort
  -DemoPart4_GapConstraints.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart4_GapConstraints
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart4_GapConstraints
  -DemoPart5_Factored.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart5_Factored
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart5_Factored
  -DemoPart6_GenericConstraintsAndVerifier.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart6_GenericConstraintsAndVerifier
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart6_GenericConstraintsAndVerifier
  -DemoPart7_RandomScheduler.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart7_RandomScheduler
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart7_RandomScheduler
  -DemoPart8_Composite.java
sous windows
    java -cp "../build;../lib/schedulingtests.jar;." scheduling.demo.DemoPart8_Composite
Sous Linux/macOS :
    java -cp "../build:../lib/schedulingtests.jar:." scheduling.demo.DemoPart8_Composite


Classe tests (dans le package tests.scheduling.courseTest) :
  -CourseTestPart1_ActivitiesAndConstraints.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart1_ActivitiesAndConstraints
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart1_ActivitiesAndConstraints
  -CourseTestPart2_3_TopologicalSort.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart2_3_TopologicalSort
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart2_3_TopologicalSort
  -CourseTestPart4_GapConstraints.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart4_GapConstraints
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart4_GapConstraints
  -CourseTestPart5_Factored.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart5_Factored
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart5_Factored
  -CourseTestPart6_ConstraintsGeneric.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart6_ConstraintsGeneric
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart6_ConstraintsGeneric
  -CourseTestPart7_RandomScheduler.java
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart7_RandomScheduler
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart7_RandomScheduler
  -CourseTestPart8_Composite.java
sous windows
	  java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.courseTest.CourseTestPart8_Composite
Sous Linux/macOS :
	  java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.courseTest.CourseTestPart8_Composite
	 -DisjunctionConstraintTests.java
sous windows
	    java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.DisjunctionConstraintTests
Sous Linux/macOS :
	    java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.DisjunctionConstraintTests
     -NegationConstraintTests.java
sous windows
	    java -cp "../build;../lib/schedulingtests.jar;." tests.scheduling.NegationConstraintTests
Sous Linux/macOS :
	    java -cp "../build:../lib/schedulingtests.jar:." tests.scheduling.NegationConstraintTests


