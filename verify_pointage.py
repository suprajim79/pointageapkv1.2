"""Contrôle rapide des sources avant Gradle, sans dépendance Python externe."""
from pathlib import Path
import hashlib,json,xml.etree.ElementTree as ET,re
ROOT=Path(__file__).resolve().parent
manifest=ET.parse(ROOT/'app/src/main/AndroidManifest.xml').getroot().find('application')
key='{http://schemas.android.com/apk/res/android}'
assert manifest.get(key+'icon')=='@mipmap/ic_pointage_atelier','Icône Android non dédiée au pointage'
assert manifest.get(key+'roundIcon')=='@mipmap/ic_pointage_atelier','Icône ronde non dédiée au pointage'
assert manifest.get(key+'label')=='Pointage Atelier','Nom de l’application incorrect'
gradle=(ROOT/'app/build.gradle').read_text()
assert re.search(r'applicationId\s+["\']fr\.airvault\.pointage["\']',gradle),'Ce n’est pas le projet Pointage Atelier'
assert re.search(r'versionCode\s+3\b',gradle),'VersionCode incorrect'
assert re.search(r'versionName\s+["\']1\.2["\']',gradle),'Version incorrecte'
checks=json.loads((ROOT/'pointage_icon_checksums.json').read_text())
for name,sha in checks.items():
 p=ROOT/name
 assert p.is_file(),f'Ressource Android manquante : {name}'
 assert hashlib.sha256(p.read_bytes()).hexdigest()==sha,f'Ressource ancienne ou différente : {name}'
print('Pointage Atelier 1.2 : vérification des 12 ressources de l’icône OK ; application indépendante fr.airvault.pointage.')
