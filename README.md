# Jeu 2D - Jeu de bosses

## Description

Cette application est un jeu 2D opposant un héros (le joueur) à un ennemi (le boss).

Les deux entités commencent avec 100 points de vie (HP).

- Le boss inflige des dégâts au joueur lorsque celui-ci touche sa hitbox (-10 HP).
- Le joueur peut attaquer le boss avec la touche `ESPACE` pour lui infliger des dégâts (-10 HP).
- Deux barres de vie représentent les points de vie des deux entités.
- Lorsqu’une entité atteint 0 HP, elle disparaît du jeu (mort).

## Contrôles

| Action             | Touches            |
| ------------------ | ------------------ |
| Déplacement gauche | Flèche gauche ou A |
| Déplacement droite | Flèche droite ou D |
| Saut               | Flèche haut ou W   |
| Attaque            | Espace             |

## Fonctionnalités

- Système de points de vie
- Système d’attaque
- Détection de collision
- Déplacement du joueur
- Monde 2D interactif
- Ennemi avec mouvements aléatoires
- Barres de vie dynamiques
- Système de mort des entités
- Page personnalisée avec liste modifiable
- Réapparition à la position d’origine lorsqu’une entité touche un mur
- La page personnalisée fonctionne avec une architecture serveur-client.
- Chaque utilisateur possède sa propre page personnelle après connexion.
- Les données de l’utilisateur sont séparées et sauvegardées individuellement.
