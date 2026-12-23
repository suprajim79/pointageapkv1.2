POINTAGE ATELIER — projet Android indépendant — V1.2
====================================================
L'application stock conserve son icône camion, Pointage Atelier utilise le
chronomètre à aiguille en clé plate. L'identifiant fr.airvault.pointage est
inchangé. Les icônes ont désormais leurs propres noms ic_pointage_atelier
pour éviter toute confusion avec les ressources de Stock Atelier.

1. Extraire entièrement ce ZIP. Sur GitHub utiliser un dépôt DÉDIÉ au pointage.
   Remplacer le contenu de l'ancien projet Pointage avec celui-ci, y compris
   le dossier app/src/main/res, app/build.gradle et AndroidManifest.xml,
   verify_pointage.py, pointage_icon_checksums.json et le fichier caché
   .github/workflows/build-apk.yml. Ne pas remplacer le projet Stock Atelier.
   On peut supprimer les anciennes ressources ic_launcher* du projet Pointage
   (elles ne sont pas référencées dans la V1.2).
2. Actions > Construire l'APK > Run workflow. Le workflow vérifie les ressources
   de l'icône, compile depuis un build propre et contrôle l'identifiant et la
   version du résultat APK. Télécharger l'artefact PointageAtelier-1.2-apk.
   Installer le fichier PointageAtelier-1.2-debug.apk (et pas un ancien app-debug.apk).
3. Vérifier dans les informations de l'application Android : Pointage Atelier,
   version 1.2. L'accès PC utilise les mêmes données (Atelier 12.1.0 ou plus).
   Le téléphone doit pouvoir accéder au PC. Si la signature APK est identique,
   l'installation met à jour l'application et préserve ses paramètres.
   Si Android refuse la mise à jour pour signature différente, une désinstallation
   de Pointage uniquement peut être nécessaire : noter l'adresse du PC et la clé
   de pointage avant. Ne pas désinstaller l'application stock.
4. Si l'ancienne icône reste sur l'écran d'accueil alors que l'application est
   bien la 1.2, retirer uniquement le raccourci de l'écran d'accueil et le recréer
   depuis le tiroir d'applications ; vérifier que le thème d'icônes du téléphone
   ne remplace pas l'icône fournie.

La compilation APK et l'installation Android ne sont pas exécutées ici. Les
ressources, le manifeste et les numéros de version ont été contrôlés localement.
