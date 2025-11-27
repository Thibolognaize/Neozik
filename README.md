# Neozik

**Un jeu de rythme à défilement vertical** développé en Java avec libGDX par Willy Keosouvanh, Cyril Delly et Thibault Feat.
Ce projet a été réalisé dans le cadre de la Pre-MSc à Epitech.

---

## À propos du jeu
Neozik est un jeu de rythme où des notes défilent verticalement sur l’écran. Le joueur doit appuyer sur 4 touches au bon moment pour marquer des points et suivre la musique.

---

## Technologies
- **Langage** : Java
- **Framework** : [libGDX](https://libgdx.com/)
- **Gestion de projet** : Gradle

---

## Structure du projet
| Module       | Description                                                                 |
|--------------|-----------------------------------------------------------------------------|
| `core`       | Contient la logique principale du jeu, partagée entre toutes les plateformes. |
| `lwjgl3`     | Plateforme desktop principale (anciennement appelée "desktop").             |

---

## Installation & Lancement

### Prérequis
- Java JDK 11 ou supérieur
- Gradle (inclus via le wrapper)

### Étapes
1. Cloner le dépôt :
   ```bash
   git clone https://github.com/Thibolognaize/Neozik.git
   ```
2. Se déplacer dans le dossier du projet :
   ```bash
   cd Neozik
   ```
3. Construire le projet :
   ```bash
   ./gradlew build
   ```
   
4. Configuration :
- Se rendre dans le package config.
- Dans la classe GameConfig.
- Ajuster la variable globale SCROLL_SPEED entre 0.5(lent) et 2(très rapide).

5. Lancer le jeu :
   ```bash
   ./gradlew lwjgl3:run
   ```

---
