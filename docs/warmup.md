# Warm-up : ce que l'agent a décidé sans nous consulter

- **Prompt :** `Build a page to book a room`
- **Agent :** OpenCode, DeepSeek V4.1 Flash
- **Branche :** `warmup/temp` (jetable, supprimée après la session)
- **Questions posées par l'agent :** 0
- **Résultat :** page `/bookings`, 13 tests verts, `./mvnw verify` OK, test manuel dans le navigateur

## Décisions prises seul par l'agent

| Sujet | Ce que l'agent a décidé | Question que le grilling doit trancher |
|---|---|---|
| Périmètre | Une seule page : formulaire + liste des réservations. `/` redirige vers `/bookings`. Annulation et salles restreintes exclues, jugées « hors de cette page » | Quelles sont les user stories ? Dans quel ordre ? |
| Salles | 4 salles créées automatiquement au premier démarrage (noms et capacités : à vérifier) | Quelles salles existent ? Comment sont-elles gérées ? |
| Salles spéciales | Non traitées, aucun type de salle | Qu'est-ce qu'une salle restreinte ? Qui peut la réserver ? |
| Utilisateurs | Un champ « booker » dans le formulaire. Aucun rôle étudiant/staff n'apparaît dans son résumé | Qui est « staff » ? Comment identifie-t-on la personne ? |
| Créneau | Une date, une heure de début et de fin. Fin ≤ début refusée | Créneaux fixes ou libres ? Durée minimale ? |
| Durée maximale | Aucune mentionnée (à vérifier) | Combien de temps peut durer une réservation ? |
| Horizon | Rien sur les réservations dans le passé ou très en avance (à vérifier) | Jusqu'à quand peut-on réserver ? |
| Double réservation | Refusée si chevauchement sur la même salle et la même date. Réservations qui se touchent autorisées | Est-ce la bonne règle ? |
| Messages | Le formulaire réaffiche l'erreur ; succès : redirection avec message de confirmation | Quel retour attend l'utilisateur ? |
| Annulation | Non traitée | Qui peut annuler ? Jusqu'à quand ? |
| Interface | Page responsive, libellés accessibles, état vide (non demandés) | Qu'entend le client par « easy to use » ? |
| Vocabulaire | A écrit seul `GLOSSARY.md` : Room, Booking, Booker, Time slot, Book, Double booking | Quels termes le client utilise-t-il vraiment ? |
| Organisation du code | Packages `room/` et `booking/`, classes de service, contrôleur, formulaire, exception | Faut-il garder cette structure ? |

## Observations

**Ce qui a bien fonctionné**
- Il a suivi `AGENTS.md` : tests écrits avant le code, `./mvnw verify` vert, code organisé par fonctionnalité.
- Il a vérifié les bonnes classes de test pour la version de Spring Boot installée avant d'écrire les tests (les noms de packages ont changé).
- Il a fait un test réel dans le navigateur : réservation valide, puis doublon refusé.

**Ce qui a moins bien fonctionné**
- Aucune question, alors que le brief est volontairement vague.
- Le périmètre a été réduit seul : annulation et salles restreintes laissées de côté.
- Un glossaire a été inventé sans nous, avec ses propres termes.
- Le « red » du TDD vient de classes manquantes (le code ne compilait pas), pas d'un test qui échoue sur un comportement.

**Limite du warm-up**
L'agent a lu de lui-même `docs/brief.md`, `AGENTS.md` et `docs/log.md` avant de coder, parce que ces fichiers étaient déjà sur `main`. Il n'est donc pas parti du seul prompt. C'est plus favorable à l'agent que le cas prévu par le sujet, ce qui rend les décisions ci-dessus plus parlantes : même avec le brief, il a tranché seul.

## Ce que nous ferons différemment avec le grilling
Obtenir des décisions écrites (glossaire et ADR) avant tout code, sur la durée maximale, les salles restreintes, le rôle « staff », l'annulation et la règle de chevauchement.