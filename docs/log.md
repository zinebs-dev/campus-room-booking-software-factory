\# Journal de bord



| Date | Étape / Ticket | Durée | Problèmes rencontrés |

| ---- | -------------- | ----- | -------------------- |
| 2026-12-09 | Étape 0 : skills | à estimer | Option OpenCode introuvable ; domain-modeling exclu puis réinstallé après lecture de grill-with-docs, règle ADR corrigée |
| 2026-12-12 | Étape 0 : Spring Boot + CI | à estimer | working-directory du CI ; projet déplacé à la racine ; port changé à 8083 |
| 2026-12-13 | Étape 1 : warm-up | 45 min | L'agent n'a posé aucune question et a fixé seul plusieurs décisions (voir docs/warmup.md) |
| 2026-12-15 | Étape 1 : grilling (Q1–Q27) | à estimer | 27 questions traitées ; décisions validées ; GLOSSARY.md (24 termes) et 14 ADR créés ; ADR finale sur le périmètre exclu à finaliser |
| 2026-12-18 | Étape 3 (tickets) | durée à compléter | Spec découpée en 13 tickets (#2 à #14) ; ticket « conflits » scindé en Double booking et Personal overlap ; label ready-for-human créé à la main ; 2 corrections de contenu (mot de passe pour tout utilisateur, activation sans connexion automatique)
| 2026-12-20 | Réalignement : grilling et nouveaux tickets | … | Comptes, PostgreSQL et 87 stories hors sujet ; ADR 0024 à 0027, tickets #16 à #22 |
| 2026-12-20 |Étape 2 : spec réécrite (issue #1) | … | Trois stories décrivaient des cas impossibles ; ambiguïté « 5 stories » contre 50 lignes numérotées |
| 2026-12-20 | Ticket #16 : migration vers H2 | … | Test rouge dû à une configuration absente, pas à une assertion |
| 2026-12-20 | Ticket #17 : sélecteur d'utilisateur | … | Noms des utilisateurs non décidés par les ADR, tranché en session |
| 2026-12-20 | Ticket #18 : vue journalière | … | … |
| 2026-12-20 | Ticket #19 : réserver | … | Terme « Slot » à éviter dans un nom de test |
| 2026-12-20 | Ticket #20 : double réservation | … | Test de concurrence rouge (attendu 1, obtenu 2) puis vert avec le verrou |
| 2026-12-21 | Ticket #21 : salles restreintes | … | Un test de #20 figeait l'ancien comportement, réécrit ; bande Occupied toujours visible |
| 2026-12-21 | Ticket #22 : mes réservations | … | Classement d'une réservation annulée tranché en session |
| 2026-12-21 |Étape 5 : rétro (@retro) | (durée) | La rétro a voulu lire la base des sessions d'OpenCode (refusé, sources limitées au dépôt) ; deux améliorations retenues : vérifier les critères avant de fermer un ticket (déjà corrigé), vérifier les dépendances des skills ; nettoyage de instructor-constraints.md et du journal |

