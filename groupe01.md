# Question 1
Quelques membres du groupe semblent avoir moins commiter que les autres. Pourquoi ? Comment vous êtes-vous réparti le travail ?

# Question 2
Vous avez eu de gros problèmes d'architecture au début du projet. Pouvez vous détailler les erreurs initiales, et comment vous avez tenté de les régler ? Vous avez encore des soucis de couplage au niveau des vues. D'où cela vient-il, et comment pourriez-vous régler cela ?

# Question 3
Vos modèles sont très légers. A votre avis, de quoi cela peut-il venir ? Augmenter leur taille pourrait-il résoudre un problème de votre architecture ? Vous balladez également partout vos modèles et vous n'avez pas fait de DTO. Justifiez ce choix.

# Question 4
Vous utilisez des classes entièrement statiques (comme ViewGridManager (Program et Exercise)). Quel est le problème avec cette approche ? Comment faire mieux ?

# Question 5
La classe view.sessionView.SessionViewController est énorme. Comment la réduire ?

# Question 6
Comment avez-vous géré les erreurs/exceptions dans votre programme ? Comment peut-on améliorer cette gestion ?

# Question 7
Avez-vous respecté toutes les pratiques d'XP ? Quelles sont ces pratiques, et en quoi sont-elles nécessaires ?

# Question 8
La DB est très présente dans les contrôleurs. Comment s'en écarter ? Par exemple ici : controller.ProgramController#saveProgram

# Question 9
Quels sont les problèmes que vous pouvez identifier au niveau de la qualité du code dans view.sessionView.SessionMusicViewController#getMusicFile ?

# Question 10
Quel design pattern avez-vous utilisé ? Quel est son intérêt, et quels sont les désavantages ? 
On a discuté de l'intérêt d'un certain design pattern pour la gestion de la base de données. Vous avez choisi de ne pas l'implémenter. Pourquoi ? Pensez vous que c'était un bon choix?