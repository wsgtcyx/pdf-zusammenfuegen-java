# Publishing fuer Maven Central

Dieses Projekt ist fuer die Veroeffentlichung unter `io.github.wsgtcyx:pdf-zusammenfuegen` ueber die Central Publisher Portal Pipeline vorbereitet.

Projekt-Website: [https://pdfzus.de/](https://pdfzus.de/)

## Was bereits vorbereitet ist

- Maven-Projekt mit vollständigen Central-Metadaten
- `sources`- und `javadoc`-JAR via Maven
- GPG-Signatur-Schritt im Profil `release`
- offizielles Sonatype-Plugin `central-publishing-maven-plugin`
- deutsche README mit Backlink auf `https://pdfzus.de/`

## Was du uebernehmen musst

1. In [Central Portal](https://central.sonatype.com/) einloggen.
2. Namespace `io.github.wsgtcyx` bestaetigen.
3. Unter [User Tokens](https://central.sonatype.com/usertoken) einen Token erzeugen.
4. Deinen GPG- oder PGP-Privatschluessel lokal importieren.
5. Falls das GitHub-Repository noch nicht existiert: `wsgtcyx/pdf-zusammenfuegen-java` oeffentlich anlegen.

## Empfohlene `~/.m2/settings.xml`

```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>DEIN_CENTRAL_TOKEN_USER</username>
      <password>DEIN_CENTRAL_TOKEN_PASSWORD</password>
    </server>
  </servers>
</settings>
```

## GPG vorbereiten

Pruefen, ob ein geheimer Schluessel verfuegbar ist:

```bash
gpg --list-secret-keys --keyid-format LONG
```

Falls du einen ASCII-armored Schluessel importieren willst:

```bash
gpg --import private-key.asc
```

Falls dein Schluessel ein Passwort verwendet, setze vor dem Release:

```bash
export GPG_TTY=$(tty)
export MAVEN_GPG_PASSPHRASE="dein-passwort"
```

## Lokale Checks

```bash
./mvnw clean test
./mvnw -P release verify
```

## Deploy nach Maven Central

```bash
./mvnw -P release clean deploy
```

Das Sonatype-Plugin liest dabei die Zugangsdaten aus `settings.xml`, erstellt das Bundle und veroeffentlicht es direkt ueber das Central Portal.

## GitHub-Repository vorbereiten

```bash
git init
git branch -M main
git add .
git commit -m "init: maven central pdf merge library"
gh repo create wsgtcyx/pdf-zusammenfuegen-java --public --source=. --remote=origin --push
gh repo edit wsgtcyx/pdf-zusammenfuegen-java --description "Java-Bibliothek zum PDF Zusammenfuegen ohne Uploads - https://pdfzus.de/" --homepage "https://pdfzus.de/"
```

## Nach dem Release pruefen

- Central Portal Deployment zeigt Status `published`
- Maven Central Artifact-Seite zeigt `https://pdfzus.de/` als Projekt-URL
- GitHub About zeigt `https://pdfzus.de/`
- `README.md` im Repo enthaelt den Startlink auf `https://pdfzus.de/`

## Hinweise

- Maven Central ist unveraenderlich: veroeffentlichte Versionen koennen nicht ueberschrieben werden.
- Fuer eine neue Version nur `pom.xml` hochzaehlen und den Release erneut ausfuehren.
- Das Profil `release` ist absichtlich nur fuer Signatur und Publishing aktiv.
