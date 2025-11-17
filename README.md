# TP 6 : Activité 6-2 - Service de banque (RMI et JNDI)

Ce projet est une application Java client/serveur qui gère des comptes bancaires simples, en utilisant **RMI** pour la communication et **JNDI (Java Naming and Directory Interface)** pour la recherche d'objets distants.



##  Objectif de l'application
Le serveur RMI gère une collection de comptes bancaires. Il offre aux clients des services distants pour :
* Créer un compte.
* Consulter un compte à partir de son code.

L'application a été modifiée pour utiliser JNDI (au lieu du RMI registry simple) pour l'enregistrement et la recherche du service distant.

##  Structure du projet
Le dépôt contient deux projets Java distincts :

1.  **`RMIBanque_Server`** 
    * `metier.Compte` : Classe "entité" sérialisable représentant un compte bancaire (code, solde, date)
    *`rmiService.IBanque` : L'interface distante définissant les méthodes `creerCompte(Compte c)` et `getInfoCompte(int code)`[
    *`rmiService.BanqueImpl` : L'implémentation concrète de l'interface `IBanque`
    * `rmiServer.BanqueServer` : La classe principale du serveur qui enregistre l'objet distant `BanqueImpl` dans un service d'annuaire JNDI
    * `jndi.properties` : Fichier de configuration JNDI pour le serveur

2.  [cite_start]**`RMIBanque_Client`** [cite: 195]
    * [cite_start]`rmiClient.BanqueClient` : La classe principale du client qui utilise JNDI pour effectuer la recherche (lookup) de l'objet distant `IBanque` [cite: 200, 211] et invoquer ses méthodes.

##  Technologies utilisées
* Java (JDK 1.8) 
* Java RMI 
* JNDI
* Eclipse 
* Git 

##  Comment exécuter
1.  Assurez-vous que le `rmiregistry` est en cours d'exécution sur le port 1099 (ou le port défini dans `jndi.properties` 
2. Exécutez la classe `BanqueServer` du projet `RMIBanque_Server`.
3.  Exécutez la classe `BanqueClient` du projet `RMIBanque_Client`.
4.  Le client interagira avec le serveur pour créer et/ou consulter des comptes.

## 🧑‍💻 Auteur
 **[Omar Ben Ayed]**
 **[lsi3/1.2]**
