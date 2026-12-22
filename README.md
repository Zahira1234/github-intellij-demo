# Travaux pratiques – Java et Neo4j

**Réalisé par :** Zahira Ait Yhia – Ingénierie Digitale et Intelligence Artificielle (Big Data)
**Établissement :** Université Euromed de Fès (UEMF)
**Encadrant :** Prof. AMAMOU Ahmed
**Année :** 2026 · **Java :** JDK 17 · **IDE :** IntelliJ IDEA

## Sommaire

| TP | Thème | Emplacement |
|----|-------|-------------|
| TP1 | Station agrométéorologique de Saïss | `TP1_AGROMETEO/` |
| TP2 | Programmation orientée objet | `TP2_POO/` |
| TP4 | Réservations aériennes | `TP4_AERIEN/` |
| TP6 | Tableaux | `TP6_tableau/` |
| TP6 | Listes | `TP6_Listes_ZAHIRA AIT YHIA.zip` |
| TP7 | Ensembles et dictionnaires (Set, Map) | `TP7_Zahira AIT YHIA.zip` |
| Neo4j – séance 1 | Graphe de la coopérative Saïss Agri | `rapport_tp_neo4j.pdf` |

Les commandes ci-dessous partent de la racine du dépôt.

## TP1 – Station agrométéorologique de Saïss

Lecture et validation d'un fichier CSV de mesures, bilan qualité, rapports par station, alertes et menu interactif.

- `AgroMeteo.java` : application complète
- `mesures_saiss.csv` : données

```bash
cd TP1_AGROMETEO
javac -encoding UTF-8 -d out AgroMeteo.java
java -cp out AgroMeteo
```

## TP2 – Programmation orientée objet

`PoinT.java` contient les classes `PoinT`, `Rectangle` et `Cercle` (distance, surface, périmètre, appartenance, translation).

```bash
javac -encoding UTF-8 -d out TP2_POO/PoinT.java
java -cp out PoinT
```

## TP4 – Réservations aériennes

Classes, constructeurs, composition, références, héritage et redéfinition de méthodes.

| Classe | Rôle |
|--------|------|
| `Aeroport`, `Vol` | Aéroports et vols |
| `Passager`, `PassagerAffaires`, `PassagerFidelite` | Types de passagers et tarifs |
| `Reservation` | Confirmation d'une réservation |
| `Prediction` | Exercice sur les références |
| `Main` | Tests des parties A à D |

Réponses écrites : `TP4_AERIEN/REPONSES.txt`, plus le rapport PDF dans le même dossier.

```bash
javac -encoding UTF-8 -d out TP4_AERIEN/src/*.java
java -cp out tp4.aero.Main
```

## TP6 – Tableaux

| Exercice | Fichier | Sujet |
|----------|---------|-------|
| 1 | `Exo1_Releve.java` | Relevé de températures, parcours d'un tableau |
| 2 | `Exo2_Statistiques.java` | Moyenne, minimum et maximum avec valeurs absentes |
| 3 | `Exo3_References.java` | Alias, copie et passage de tableaux |
| 4 | `Exo4_Pluviometre.java` | Cumul et jours de pluie |

```bash
javac -encoding UTF-8 -d out TP6_tableau/*.java
java -cp out org.example.Exo1_Releve
```

## TP6 – Listes

Extraire l'archive, puis ouvrir un terminal dans le dossier `src`.

| Exercice | Fichier | Sujet |
|----------|---------|-------|
| 1 | `Exo1_DeuxListes.java` | `ArrayList` et `LinkedList` |
| 2 | `Exo2_FileMessages.java` | File de messages |
| 3 | `Exo3_Trous.java` | `ListIterator` |
| 4 | `Exo4_Chrono.java`, `reponses_ex4.txt` | Comparaison des performances |
| 5 | `ex5/` | Liste chaînée maison |
| 6 | `ex6/` | Fenêtre glissante de la station d'Ifrane |

```bash
javac -encoding UTF-8 -d out *.java ex5/*.java ex6/*.java
java -cp out Exo1_DeuxListes
```

## TP7 – Ensembles et dictionnaires

Extraire l'archive, puis ouvrir un terminal dans le dossier `src`.

| Exercice | Fichier | Sujet |
|----------|---------|-------|
| 1 | `Exo1_Releves.java` | `List` et `Iterator` |
| 2 | `Exo2_Stations.java` | `HashSet`, `LinkedHashSet`, `TreeSet` |
| 3 | `Exo3_Compteur.java` | Comptage avec `HashMap` et `TreeMap` |
| 4 | `Exo4_Regroupement.java` | Regroupement par station |
| 5 | `ex5/` | `equals` et `hashCode` |
| 6 | `ex6/` | Tableau de bord des mesures |

```bash
javac -encoding UTF-8 -d out *.java ex5/*.java ex6/*.java
java -cp out Exo1_Releves
```

## Neo4j – Séance 1 : le graphe de Saïss Agri

Module : bases de données orientées graphes. Rapport : `rapport_tp_neo4j.pdf`.

Objectif : installer Neo4j avec Docker, construire le graphe de la coopérative et l'interroger en Cypher, notamment pour tracer le lot de pommes d'Azrou.

**Modèle :** 18 nœuds (`Agriculteur`, `Ferme`, `Culture`, `Client`) et 25 relations (`EXPLOITE`, `PRODUIT`, `LIVRE`).

| Étape | Contenu |
|-------|---------|
| 0 | Vérifier Docker |
| 1 | Lancer Neo4j |
| 2 | Se connecter à Neo4j Browser |
| 3 | Créer les premiers nœuds |
| 4 | Charger le graphe |
| 5 | Interroger |
| 6 | Modifier et supprimer |
| 7 | Arrêter et reprendre |

Pour reprendre le TP avec le conteneur déjà créé :

```bash
docker start neo4j-saiss
```

Puis ouvrir `http://localhost:7474`.

## Autres exercices (`src/main/java/`)

- `Livre.java` : classe `Livre` et remise sur le prix
- `Comptebancaire.java` : dépôt, retrait et virement
- `Main.java`, `Point.java` : références et objets
- `org/example/` : moyenne de notes et pluviomètre
