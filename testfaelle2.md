# Testprotokoll: Task Manager

Manuelle Tests der Desktop-Anwendung, durchgeführt am 23.12.2026. Fehlerbehebung und Nachtest am 24.12.2026.

**Testerin:** Yasmin Esmail
**Umgebung:** Windows, Java 11, MariaDB (XAMPP)

## Übersicht

| ID | Testfall | Ersttest | Fehlerbericht | Nachtest 24.12.2026 |
| --- | --- | --- | --- | --- |
| TC-01 | Aufgabe mit gültigen Daten anlegen | Bestanden | | |
| TC-02 | Aufgabe ohne Titel anlegen | Nicht bestanden | BUG-01 | Bestanden |
| TC-03 | Löschen ohne ausgewählte Aufgabe | Bestanden | | |
| TC-04 | Programmstart ohne Datenbank | Nicht bestanden | BUG-03 | Bestanden |
| TC-05 | Ausgewählte Aufgabe löschen | Nicht bestanden | BUG-02 | Bestanden |
| TC-06 | Titel beim Bearbeiten löschen | Nicht bestanden | BUG-04 | Bestanden |

## Testfälle

### TC-01: Aufgabe mit gültigen Daten anlegen

- **Vorbedingung:** Datenbank läuft, Programm ist gestartet
- **Testschritte:**
  1. Auf „Add Task“ klicken
  2. Titel „Einkaufen“ eingeben, OK
  3. Beschreibung „Milch und Brot“ eingeben, OK
- **Erwartetes Ergebnis:** Die Aufgabe steht mit Status „open“ in der Tabelle.
- **Tatsächliches Ergebnis:** Die Aufgabe steht mit Status „open“ in der Tabelle.
- **Status:** Bestanden

### TC-02: Aufgabe ohne Titel anlegen

- **Vorbedingung:** Datenbank läuft, Programm ist gestartet
- **Testschritte:**
  1. Auf „Add Task“ klicken
  2. Titel leer lassen, OK
  3. Beschreibung „Test“ eingeben, OK
- **Erwartetes Ergebnis:** Eine Fehlermeldung erscheint, es wird nichts gespeichert.
- **Tatsächliches Ergebnis:** Die Aufgabe wird ohne Titel gespeichert.
- **Status:** Nicht bestanden (BUG-01), Nachtest bestanden

### TC-03: Löschen ohne ausgewählte Aufgabe

- **Vorbedingung:** Datenbank läuft, Programm ist neu gestartet, keine Aufgabe ist ausgewählt
- **Testschritte:**
  1. Auf „Delete Task“ klicken
- **Erwartetes Ergebnis:** Es wird keine Aufgabe gelöscht.
- **Tatsächliches Ergebnis:** Es wird keine Aufgabe gelöscht. Es erscheint kein Hinweis.
- **Status:** Bestanden
- **Verbesserungsvorschlag:** Ein Hinweis wie „Bitte zuerst eine Aufgabe auswählen“ wäre hilfreich.

### TC-04: Programmstart ohne Datenbank

- **Vorbedingung:** MySQL ist in XAMPP gestoppt, Programm ist geschlossen
- **Testschritte:**
  1. Programm starten
- **Erwartetes Ergebnis:** Eine Fehlermeldung sagt, dass keine Verbindung zur Datenbank besteht.
- **Tatsächliches Ergebnis:** Es erscheint weder ein Fenster noch eine Meldung. Der Fehler steht nur in der Konsole.
- **Status:** Nicht bestanden (BUG-03), Nachtest bestanden

### TC-05: Ausgewählte Aufgabe löschen

- **Vorbedingung:** Datenbank läuft, Programm ist gestartet, mindestens eine Aufgabe ist vorhanden
- **Testschritte:**
  1. Eine Aufgabe in der Tabelle auswählen
  2. Auf „Delete Task“ klicken
- **Erwartetes Ergebnis:** Ein Dialog fragt nach, bevor die Aufgabe gelöscht wird.
- **Tatsächliches Ergebnis:** Die Aufgabe wird sofort gelöscht.
- **Status:** Nicht bestanden (BUG-02), Nachtest bestanden

### TC-06: Titel beim Bearbeiten löschen

- **Vorbedingung:** Datenbank läuft, Programm ist gestartet, mindestens eine Aufgabe ist vorhanden
- **Testschritte:**
  1. Eine Aufgabe in der Tabelle auswählen
  2. Auf „Edit Task“ klicken
  3. Den Titel löschen, OK
- **Erwartetes Ergebnis:** Eine Meldung erscheint, der alte Titel bleibt erhalten.
- **Tatsächliches Ergebnis:** Die Aufgabe wird mit leerem Titel gespeichert.
- **Status:** Nicht bestanden (BUG-04), Nachtest bestanden

## Fehlerberichte

### BUG-01: Aufgabe kann ohne Titel gespeichert werden

- **Gefunden mit:** TC-02
- **Schweregrad:** Mittel. Das Programm läuft weiter, speichert aber unvollständige Daten.
- **Schritte zum Reproduzieren:**
  1. Programm starten
  2. Auf „Add Task“ klicken
  3. Titel leer lassen, OK
  4. Beschreibung „Test“ eingeben, OK
- **Erwartetes Ergebnis:** Eine Meldung weist auf den fehlenden Titel hin. Es wird nichts gespeichert.
- **Tatsächliches Ergebnis:** Die Aufgabe wird ohne Titel gespeichert und steht in der Tabelle.
- **Status:** Behoben am 24.12.2026
- **Lösung:** Leere Titel werden in `openAddDialog()` abgefangen, es erscheint eine Meldung.

### BUG-02: Aufgabe wird ohne Rückfrage gelöscht

- **Gefunden mit:** TC-05
- **Schweregrad:** Hoch. Ein falscher Klick reicht, und die Daten sind dauerhaft verloren.
- **Schritte zum Reproduzieren:**
  1. Programm starten
  2. Eine Aufgabe in der Tabelle auswählen
  3. Auf „Delete Task“ klicken
- **Erwartetes Ergebnis:** Ein Dialog fragt, ob die Aufgabe wirklich gelöscht werden soll. Erst nach „Ja“ wird sie gelöscht.
- **Tatsächliches Ergebnis:** Die Aufgabe wird sofort und ohne Rückfrage gelöscht.
- **Status:** Behoben am 24.12.2026
- **Lösung:** Vor dem Löschen erscheint ein Dialog mit dem Titel der Aufgabe. Gelöscht wird nur nach „Yes“.

### BUG-03: Keine Meldung, wenn die Datenbank nicht erreichbar ist

- **Gefunden mit:** TC-04
- **Schweregrad:** Hoch. Das Programm ist nicht nutzbar, und der Benutzer erfährt den Grund nicht.
- **Schritte zum Reproduzieren:**
  1. MySQL in XAMPP stoppen
  2. Programm starten
- **Erwartetes Ergebnis:** Eine verständliche Meldung erscheint, zum Beispiel „Keine Verbindung zur Datenbank“.
- **Tatsächliches Ergebnis:** Es erscheint kein Fenster und keine Meldung.
- **Konsolenausgabe:** `CommunicationsException: Communications link failure`
- **Status:** Behoben am 24.12.2026
- **Lösung:** Fehlt die Verbindung, zeigt das Programm eine Fehlermeldung und beendet sich.

### BUG-04: Titel kann beim Bearbeiten gelöscht werden

- **Gefunden mit:** TC-06, beim Nachtest von BUG-01
- **Schweregrad:** Mittel. Das Programm läuft weiter, speichert aber unvollständige Daten.
- **Schritte zum Reproduzieren:**
  1. Programm starten
  2. Eine Aufgabe in der Tabelle auswählen
  3. Auf „Edit Task“ klicken
  4. Den Titel löschen, OK
- **Erwartetes Ergebnis:** Eine Meldung weist auf den fehlenden Titel hin. Der alte Titel bleibt erhalten.
- **Tatsächliches Ergebnis:** Die Aufgabe wird mit leerem Titel gespeichert.
- **Status:** Behoben am 24.12.2026
- **Lösung:** `openEditDialog()` prüft den Titel jetzt genauso wie das Anlegen.

## Nachtest am 24.12.2026

| Fehler | Geprüft | Ergebnis |
| --- | --- | --- |
| BUG-01 | „Add Task“, Titel leer | Meldung, nichts gespeichert |
| BUG-01 | „Add Task“, nur Leerzeichen als Titel | Meldung, nichts gespeichert |
| BUG-01 | „Add Task“, Abbruch beim Titel | Dialog schließt, nichts gespeichert |
| BUG-01 | „Add Task“, gültiger Titel | Dialog für die Beschreibung erscheint |
| BUG-04 | „Edit Task“, Titel gelöscht | Meldung, alter Titel bleibt |
| BUG-04 | „Edit Task“, neuer Titel | Neuer Titel wird gespeichert |
| BUG-02 | Löschen, dann „No“ | Aufgabe bleibt |
| BUG-02 | Löschen, Dialog über X geschlossen | Aufgabe bleibt |
| BUG-02 | Löschen, dann „Yes“ | Nur die ausgewählte Aufgabe wird gelöscht |
| BUG-03 | Start ohne MySQL | Fehlermeldung, Programm beendet sich |
| BUG-03 | Start mit MySQL | Programm öffnet sich, Aufgaben werden angezeigt |
