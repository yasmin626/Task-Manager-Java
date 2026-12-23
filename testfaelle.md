# Testprotokoll: Task Manager

Manuelle Tests der Desktop-Anwendung, durchgeführt am 23.12.2026.

**Testerin:** Yasmin Esmail
**Umgebung:** Windows, Java 11, MariaDB (XAMPP)

## Übersicht

| ID | Testfall | Status | Fehlerbericht |
| --- | --- | --- | --- |
| TC-01 | Aufgabe mit gültigen Daten anlegen | Bestanden | |
| TC-02 | Aufgabe ohne Titel anlegen | Nicht bestanden | BUG-01 |
| TC-03 | Löschen ohne ausgewählte Aufgabe | Bestanden | |
| TC-04 | Programmstart ohne Datenbank | Nicht bestanden | BUG-03 |
| TC-05 | Ausgewählte Aufgabe löschen | Nicht bestanden | BUG-02 |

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
- **Status:** Nicht bestanden (BUG-01)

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
- **Status:** Nicht bestanden (BUG-03)

### TC-05: Ausgewählte Aufgabe löschen

- **Vorbedingung:** Datenbank läuft, Programm ist gestartet, mindestens eine Aufgabe ist vorhanden
- **Testschritte:**
  1. Eine Aufgabe in der Tabelle auswählen
  2. Auf „Delete Task“ klicken
- **Erwartetes Ergebnis:** Ein Dialog fragt nach, bevor die Aufgabe gelöscht wird.
- **Tatsächliches Ergebnis:** Die Aufgabe wird sofort gelöscht.
- **Status:** Nicht bestanden (BUG-02)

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
- **Status:** Offen

### BUG-02: Aufgabe wird ohne Rückfrage gelöscht

- **Gefunden mit:** TC-05
- **Schweregrad:** Hoch. Ein falscher Klick reicht, und die Daten sind dauerhaft verloren.
- **Schritte zum Reproduzieren:**
  1. Programm starten
  2. Eine Aufgabe in der Tabelle auswählen
  3. Auf „Delete Task“ klicken
- **Erwartetes Ergebnis:** Ein Dialog fragt, ob die Aufgabe wirklich gelöscht werden soll. Erst nach „Ja“ wird sie gelöscht.
- **Tatsächliches Ergebnis:** Die Aufgabe wird sofort und ohne Rückfrage gelöscht.
- **Status:** Offen

### BUG-03: Keine Meldung, wenn die Datenbank nicht erreichbar ist

- **Gefunden mit:** TC-04
- **Schweregrad:** Hoch. Das Programm ist nicht nutzbar, und der Benutzer erfährt den Grund nicht.
- **Schritte zum Reproduzieren:**
  1. MySQL in XAMPP stoppen
  2. Programm starten
- **Erwartetes Ergebnis:** Eine verständliche Meldung erscheint, zum Beispiel „Keine Verbindung zur Datenbank“.
- **Tatsächliches Ergebnis:** Es erscheint kein Fenster und keine Meldung.
- **Konsolenausgabe:** `CommunicationsException: Communications link failure`
- **Status:** Offen
