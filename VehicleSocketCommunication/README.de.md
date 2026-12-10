# Verteiltes Fahrzeug-Backend | Lernen und Praxis

> Persönliches Vorbereitungsprojekt für das Praktikum „Vorentwicklung für verteilte Fahrzeug-Backend-Anwendungen“ bei Vector Informatik in Stuttgart.

[English version](README.md)

**Lernstand:** 9. Dezember 2026  
**Angestrebter Praktikumsbeginn:** 1. März 2027 (angenommen)  
**Lernzeit:** 2–3 Stunden täglich  
**Vorkenntnisse:** Digital Process and Technology; Java auf mittlerem Niveau, C++-Grundkenntnisse, Deutsch B2.

## 1. Ziel und aktueller Projektumfang

Ziel ist es, fundierte Kenntnisse über Netzwerke, Fahrzeugtelemetrie und verteilte Backend-Anwendungen aufzubauen, bevor MQTT, Kotlin/Spring Boot und Docker behandelt werden. Das aktuelle Projekt verwendet Java 21 und lokale Sockets. Es handelt sich um ein eigenständiges Lernprojekt, nicht um produktionsreife Fahrzeugsoftware oder ein offizielles Vector-Projekt.

```mermaid
flowchart LR
    A[Simulierte Sensoren] --> B[Fahrzeug-Client]
    B -->|TCP oder UDP| C[Java-Backend]
    C --> D[Diagnose und Konsolenausgabe]
```

Geplante Architektur (noch nicht implementiert): Fahrzeugsimulator → MQTT-Broker → Kotlin/Spring-Boot-Dienste → PostgreSQL → REST-API. Docker Compose soll später die lokale Bereitstellung unterstützen.

## 2. Lernfortschritt

| Thema | Theorie | Praxisstand |
|---|---|---|
| Client-Server-Architektur | Behandelt | Erste lokale Java-Aufgabe besprochen |
| IP-Adressen und Localhost | Test 5/6 | InetAddress-Aufgabe noch zu prüfen |
| Ports und Sockets | Behandelt | TCP-Diagnoseintegration noch zu prüfen |
| Fahrzeugsimulation | Test 3/3 | Sensorgenerator noch zu prüfen |
| 4.1 Transportprotokolle | Test 6/6 | TransportDemo noch zu prüfen |
| 4.2 Zuverlässigkeit von TCP | Test 6/6 | Kontinuierliche TCP-Übertragung noch zu prüfen |
| 4.3 TCP-Handshake | Test 7/7 | Zeitmessungen noch zu prüfen |
| 4.4 UDP | Test 7/7 | UDP-Client, Server und Übungen noch zu prüfen |
| 4.5 Netzwerkleistung | Noch nicht begonnen | Zurückgestellt |

„Noch zu prüfen“ bedeutet, dass die Fertigstellung nicht bestätigt wurde. Es kann bereits Code vorhanden sein.

## 3. Bisher gelernte Konzepte

| Konzept | Kernaussage |
|---|---|
| Client/Server | Der Fahrzeug-Client sendet Telemetriedaten; das Backend empfängt und verarbeitet sie. |
| LAN/WAN | Lokale Netzwerke verbinden Geräte in einem begrenzten Bereich; WANs verbinden entfernte Systeme. |
| IPv4 / IPv6 | Adressen mit 32 bzw. 128 Bit. |
| Localhost | 127.0.0.1 oder ::1 bezeichnet den eigenen Rechner; WLAN ist nicht erforderlich. |
| Private IPv4-Adressen | 10.0.0.0/8, 172.16.0.0/12, 192.168.0.0/16; nicht global geroutet. NAT ermöglicht häufig ausgehenden Internetzugriff. |
| Ports | Identifizieren Transportendpunkte; Bereich 0–65535 (Port 0 hat Sonderfunktionen). TCP und UDP haben getrennte Portbereiche. |
| Socket | Softwareseitiger Kommunikationsendpunkt. TCP-Verbindungen werden innerhalb von TCP durch Quell- und Ziel-IP sowie Quell- und Zielport identifiziert. |
| Simulation | Ein Modell bildet ein reales System nach; künstliche Messwerte ersetzen physische Sensoren. |
| TCP | Verbindungsorientierter, zuverlässiger und geordneter Bytestrom; Nachrichtengrenzen müssen von der Anwendung definiert werden. |
| UDP | Verbindungslose Datagramme ohne eingebaute Zustell-, Reihenfolge- oder Duplikatgarantie. |
| TCP-Sequenznummern | Kennzeichnen Bytepositionen, nicht Anwendungsnachrichten. |
| TCP-ACK | Gibt das nächste erwartete Byte an; bestätigt keine Datenbankspeicherung. |
| Retransmission | TCP kann fehlende Bytes automatisch erneut übertragen, solange eine Wiederherstellung möglich ist. |
| Head-of-Line Blocking | Fehlende frühere Bytes können die Übergabe späterer Bytes an die Anwendung verzögern. |
| TCP-Handshake | SYN → SYN-ACK → ACK; synchronisiert die initialen Sequenznummern. |
| Persistente Verbindung | Eine Verbindung wird für mehrere Nachrichten wiederverwendet; weniger Verbindungsaufwand. |
| UDP-Header | 8 Byte: Quellport, Zielport, Länge, Prüfsumme. |
| Anwendungs-ACK | Bestätigt einen definierten Anwendungsvorgang, z. B. eine erfolgreiche Datenbanktransaktion. |

### Netzwerkschichten (Vorschau)

| Schicht | Beispiele |
|---|---|
| Anwendungsschicht | MQTT, HTTP, DNS, Telemetrieformat |
| Transportschicht | TCP, UDP |
| Internetschicht | IP |
| Netzzugangsschicht | Ethernet, WLAN |

Typische Ports: SSH 22, DNS 53, HTTP 80, HTTPS 443, MQTT 1883, MQTT über TLS 8883, PostgreSQL 5432, Spring Boot häufig 8080. Unsere Übungen verwenden Port 5000.

### Fahrzeugtechnischer Kontext

Reale Geschwindigkeits- und Temperaturwerte stammen von Sensoren und Steuergeräten (ECUs). Der Batterieladezustand wird in der Regel vom Batteriemanagementsystem (BMS) geschätzt. Ein Gateway oder eine Telematikeinheit kann Daten aus Fahrzeugnetzwerken wie CAN oder Automotive Ethernet sammeln und über Mobilfunk weiterleiten. Die konkrete Architektur variiert je nach Fahrzeug. SOME/IP unterstützt TCP und UDP; SOME/IP Service Discovery verwendet UDP.

TCP eignet sich für Diagnoseberichte und vollständige historische Daten, ergänzt durch Zuverlässigkeitsmechanismen auf Anwendungsebene. UDP kann für zeitkritische Daten geeignet sein, bei denen veraltete Messwerte weniger nützlich sind. UDP ist nicht grundsätzlich schneller. Keines der beiden Protokolle garantiert allein die erfolgreiche Verarbeitung durch die Anwendung.

## 4. Einrichtung und Projektstruktur

JDK 21, IntelliJ IDEA (oder eine andere Java-IDE) und Git installieren. Externe Bibliotheken sind für diese Übungen nicht erforderlich.

Vorgeschlagene Struktur (an das vorhandene Projekt anpassen):

```text
VehicleSocketCommunication/
├── README.md
├── README.de.md
└── src/
    ├── VehicleNetworking.java
    ├── IPAddressDemo.java
    ├── VehicleSensors.java
    ├── BackendServer.java
    ├── VehicleClient.java
    ├── TransportDemo.java
    ├── ConnectionTest.java
    ├── UDPBackendServer.java
    └── UDPVehicleClient.java
```

Öffentliche Klassen in separaten Dateien speichern. Die früheren lokalen Klassen VehicleClient und BackendServer umbenennen oder in ein separates Package verschieben, um doppelte Klassennamen zu vermeiden. Die Beispiele verwenden das Standardpackage. Im Projektverzeichnis einen Ordner `out` erstellen und mit `javac -d out src/*.java` kompilieren (bei Bedarf an Shell und Packages anpassen). Server und Client in getrennten Terminals starten, z. B. `java -cp out BackendServer` und `java -cp out VehicleClient`. In IntelliJ die jeweiligen main-Methoden starten.

## 5. Praktische Aufgaben in Bearbeitungsreihenfolge

### A0. Lokale Diagnose (bereits besprochen)

- [x] `CAR002,120,115,10` erzeugen.
- [x] CSV-Felder trennen und Geschwindigkeit, Temperatur und Batterieladung auslesen.
- [x] Unabhängige Warnungen bei Temperatur > 105 °C und Batterieladung < 20 % ausgeben.
- [ ] Einheiten, benannte Konstanten, Prüfung der Feldanzahl und Fehlerbehandlung ergänzen.
- [ ] Grenzwerte und ungültige Eingaben testen.

Die ursprüngliche Übung verwendete lokale Methodenaufrufe, keine Netzwerkkommunikation. Die Grenzwerte sind Beispiele und keine realen Fahrzeugsicherheitsvorgaben.

### A1. IP-Adressen untersuchen (20 Minuten)

- [ ] `IPAddressDemo.java` mit `InetAddress.getByName()` erstellen.
- [ ] Die Adressen `127.0.0.1`, `192.168.1.10`, `8.8.8.8` in einer Schleife untersuchen.
- [ ] `getHostAddress()`, `isLoopbackAddress()` und `isSiteLocalAddress()` ausgeben.

| Adresse | Loopback | Site-local |
|---|---|---|
| 127.0.0.1 | true | false |
| 192.168.1.10 | false | true |
| 8.8.8.8 | false | false |

Diese Methoden klassifizieren Adressen, prüfen aber nicht deren Erreichbarkeit. Zusätzlich ausprobieren: `ping 127.0.0.1`, `ipconfig` (Windows), `ip addr` (Linux), `ifconfig` (macOS), `nslookup example.com`.

### A2. TCP-Client/Server mit Diagnose (45–60 Minuten)

- [ ] `ServerSocket` an `127.0.0.1:5000` binden und `accept()` aufrufen.
- [ ] `VehicleClient` über `new Socket("127.0.0.1", 5000)` verbinden.
- [ ] `PrintWriter` mit Auto-Flush und `BufferedReader.readLine()` verwenden.
- [ ] `CAR002,120,115,10` senden und `processData()` aus A0 integrieren.
- [ ] Nach erfolgreicher Verarbeitung `Vehicle diagnostics completed` zurücksenden und im Client lesen.
- [ ] Try-with-resources verwenden und IOException behandeln.
- [ ] Gestoppten Server, falschen Port 6000, zweiten TCP-Server auf Port 5000 und Localhost ohne WLAN testen.

Erwartete Serverausgabe (Text kann abweichen):

```text
Vehicle connected!
Vehicle: CAR002
Speed: 120 km/h
Temperature: 115°C
Battery: 10%
Warning: High temperature
Warning: Low battery
```

Diese Version akzeptiert einen Client und eine Nachricht und beendet sich danach. Server für jeden Versuch neu starten. Das Anwendungs-ACK bestätigt nur die Verarbeitung, nicht die Datenbankspeicherung.

### A3. Simulierte Fahrzeugsensoren (25–35 Minuten)

- [ ] `VehicleSensors.java` mit `getSpeed()`, `getTemperature()`, `getBatteryLevel()` erstellen.
- [ ] `Random.nextInt(161)`, `70 + random.nextInt(51)` und `random.nextInt(101)` verwenden.
- [ ] Fest eingetragene Messwerte durch generierte Werte ersetzen.
- [ ] Einen festen Testdatensatz zur Prüfung der Warnungen behalten.

Zufallswerte sind künstliche Testdaten, kein realistisches physikalisches Fahrzeugmodell. Optional: schrittweise Beschleunigung und Bremsung sowie reproduzierbarer Zufalls-Seed.

### A4. TCP- und UDP-Sockets untersuchen (15 Minuten)

- [ ] `TransportDemo.java` erstellen.
- [ ] `new Socket()` und `new DatagramSocket()` mit Try-with-resources öffnen.
- [ ] Beide `isConnected()`-Werte sowie UDP-`isBound()` und `getLocalPort()` ausgeben.

Erwartung: TCP connected false, UDP connected false, UDP bound true, dynamisch zugewiesener UDP-Port. Es werden keine Daten übertragen.

### A5. Kontinuierliche TCP-Telemetrie (40–50 Minuten)

- [ ] Eine TCP-Verbindung außerhalb der Sendeschleife öffnen.
- [ ] Fünf Nachrichten mit 60, 70, 80, 90, 100 km/h, 95 °C und 80 % Batterieladung senden.
- [ ] Zwischen Messwerten mit `Thread.sleep(1000)` eine Sekunde warten.
- [ ] Einzelnen Lesevorgang im Server durch `while ((data = input.readLine()) != null)` ersetzen.
- [ ] Für diesen ersten Versuch das Schreiben und Lesen der Anwendungs-ACKs auf beiden Seiten entfernen.
- [ ] Client nach allen Nachrichten schließen; InterruptedException behandeln und Interrupt-Status wiederherstellen.
- [ ] Prüfen, ob alle fünf Nachrichten geordnet über eine Verbindung ankommen.
- [ ] Nach erfolgreichem festem Test Sensorgenerator und Diagnose integrieren.

```text
Received: CAR002,60,95,80
Received: CAR002,70,95,80
Received: CAR002,80,95,80
Received: CAR002,90,95,80
Received: CAR002,100,95,80
```

Zeilenumbrüche markieren die Nachrichtengrenzen unseres Anwendungsprotokolls. TCP selbst erhält keine Nachrichtengrenzen. Der Server unterstützt weiterhin nur einen Client pro Lauf.

### A6. TCP-Verbindungszeit messen (25–35 Minuten)

- [ ] `ConnectionTest.java` mit einem unverbundenen `Socket` erstellen.
- [ ] Zeit um `socket.connect(new InetSocketAddress("127.0.0.1", 5000), 3000)` mit `System.nanoTime()` messen.
- [ ] Nanosekunden durch Division durch 1_000_000.0 in Millisekunden umrechnen.
- [ ] Verbindungsstatus, lokalen Port, Zielport und Dauer ausgeben.
- [ ] Fünf erfolgreiche Versuche durchführen; Server jeweils neu starten.
- [ ] Gestoppten Server, falschen Port und deaktiviertes WLAN testen.

Die Messung enthält Java- und Betriebssystemaufwand, nicht nur die Netzwerk-RTT. Der Test sendet keine Telemetrie. Der Server muss das Stream-Ende behandeln, ohne null zu parsen. Ein Verbindungs-Timeout ist kein Lese-Timeout. Optional: Loopback-Verkehr mit Wireshark und `tcp.port == 5000` untersuchen.

### A7. UDP-Fahrzeugkommunikation (45–60 Minuten)

- [ ] `UDPBackendServer.java` mit `DatagramSocket(5000, InetAddress.getLoopbackAddress())` erstellen.
- [ ] Empfangspuffer mit 1024 Byte anlegen; für jeden Empfang ein neues `DatagramPacket` erstellen.
- [ ] `socket.receive(packet)` in einer Schleife aufrufen.
- [ ] Mit `new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8)` dekodieren.
- [ ] Nutzdaten, Absender-IP und Absenderport ausgeben.
- [ ] `UDPVehicleClient.java` mit `DatagramSocket`, UTF-8-Bytes und Ziel-`DatagramPacket` für Loopback-Port 5000 erstellen.
- [ ] `socket.send(packet)` aufrufen und Empfang prüfen.
- [ ] Backend stoppen und Client erneut starten. Senden kann auch ohne Empfänger erfolgreich erscheinen.
- [ ] Zehn Messwerte (60–150 km/h) im Sekundentakt senden; Unterbrechungen behandeln.
- [ ] Temperatur- und Batteriewarnungen integrieren; Server nach dem Test manuell stoppen.

Der 1024-Byte-Puffer reicht für diese Nachrichten, kann größere Datagramme jedoch abschneiden. Auf beiden Seiten dieselbe Loopback-Adressfamilie verwenden. Handshake und accept sind nicht erforderlich. TCP und UDP können denselben numerischen Port verwenden, da ihre Portbereiche getrennt sind.

### A8. Veraltete UDP-Messwerte erkennen (30–45 Minuten; Vertiefungsaufgabe)

- [ ] Anwendungssequenznummer ergänzen, z. B. `CAR002,4,120,95,80` (Fahrzeug-ID, Sequenz, Geschwindigkeit, Temperatur, Batterie).
- [ ] Letzte akzeptierte Sequenznummer pro Fahrzeug in einer `Map<String, Long>` speichern.
- [ ] Für das Live-Dashboard nur neuere Messwerte akzeptieren; ältere oder doppelte ignorieren.
- [ ] Sequenzen 1, 2, 4, 3 mit Geschwindigkeiten 60, 80, 120, 100 senden.
- [ ] Prüfen, dass das Dashboard am Ende 120 km/h anzeigt.

Dies ist eine vereinfachte Übung für eine Sitzung. Reale Systeme benötigen eine Strategie für Neustarts und Sitzungen, Regeln für Zeitstempel und separate Anforderungen an historische Daten. UDP selbst liefert keine Sequenznummern.

## 6. Testfälle

| Eingabe / Bedingung | Erwartetes Verhalten |
|---|---|
| CAR002,120,115,10 | Beide Warnungen |
| CAR002,80,95,80 | Keine Warnung |
| CAR002,80,105,20 | Keine Warnung an den exakten Grenzwerten |
| CAR002,80,106,19 | Beide Warnungen |
| CAR002,80,95,19 | Nur Batteriewarnung |
| CAR002,80,106,80 | Nur Temperaturwarnung |
| Fehlendes Feld / nicht numerischer Wert | Sicher ablehnen; keine unbehandelte Parsing-Exception |
| Batterie außerhalb 0–100 oder negative Geschwindigkeit | Ungültigen Messwert ablehnen |
| TCP-Server gestoppt | Auf Localhost normalerweise Verbindung abgelehnt |
| UDP-Server gestoppt | Senden kann gelingen; Empfang nicht bestätigt |
| UDP-Sequenz 1,2,4,3 | Dashboard behält Sequenz 4 |

Für A0–A7 das ursprüngliche Format mit vier Feldern verwenden, für A8 das erweiterte Format. Formate nicht ohne Anpassung des Parsers mischen.

## 7. Grundlagen verteilter Systeme

- **Tunnelausfall:** Bei einem Messwert pro Sekunde entstehen in fünf Minuten 300 Messwerte. Eine persistente lokale Warteschlange kann sie bis zur Wiederherstellung der Verbindung speichern.
- **Zuverlässige Speicherung:** Lokal speichern → senden → Backend speichert erfolgreich → Anwendungs-ACK → aus lokaler Warteschlange entfernen. Unbestätigte Nachrichten erneut senden und Duplikate anhand einer Nachrichten-ID erkennen. Ein TCP-ACK allein reicht nicht aus.
- **Flottenberechnung:** 1.000 Fahrzeuge × 1 Nachricht/s × 60 s = 60.000 Nachrichten/min. Eine neue Verbindung pro Nachricht benötigt 60.000 Handshakes; eine persistente Verbindung pro Fahrzeug benötigt 1.000 initiale Handshakes, sofern keine Ausfälle auftreten und ausreichend Kapazität vorhanden ist.
- **Offene Durchsatzfrage:** 1.000 Nachrichten/s treffen ein; sequenzielle Verarbeitung mit 10 ms pro Nachricht schafft 100 Nachrichten/s. Erkläre den Rückstau und mögliche Verbesserungen.
- **Live-Dashboard vs. Historie:** Für das Dashboard sind aktuelle Werte besonders wichtig; historische Speicherung kann vollständige Messreihen und zusätzliche Zustellgarantien erfordern.

## 8. Vorgeschlagener Lernplan zur Wiederholung

| Tag | Aufgaben | Zeit |
|---|---|---|
| Tag 1 | A0 Validierung, A1, A2, A3 | 2–3 Stunden |
| Tag 2 | A4, A5, A6, TCP-Tests wiederholen | 2–3 Stunden |
| Tag 3 | A7, A8, Regressionstests und Dokumentation | 2–3 Stunden |

Die Einteilung ist flexibel. Code fertigstellen und prüfen lassen, bevor neue Theorie begonnen wird.

## 9. Vorbereitung auf das Vorstellungsgespräch (Deutsch B2 / Englisch)

**Was ist der Unterschied zwischen TCP und UDP?**

TCP ermöglicht eine zuverlässige und geordnete Datenübertragung. UDP ist verbindungslos und garantiert weder die Zustellung noch die Reihenfolge der Datagramme. Die Auswahl hängt von den Anforderungen an Zuverlässigkeit und Latenz ab.

*TCP provides reliable, ordered byte transmission. UDP sends independent datagrams without built-in delivery guarantees.*

**Wie funktioniert der TCP-Drei-Wege-Handshake?**

Der Client sendet SYN, der Server antwortet mit SYN-ACK und der Client bestätigt mit ACK. Dadurch werden die initialen Sequenznummern synchronisiert und die Verbindung aufgebaut.

*The TCP three-way handshake uses SYN, SYN-ACK and ACK to synchronize initial sequence numbers and establish a connection.*

**Was ist eine Simulation?**

Eine Simulation bildet das Verhalten eines realen Systems mithilfe eines Modells nach. Dadurch kann Software ohne physische Fahrzeuge getestet werden.

*A simulation models a real system so software can be tested without physical vehicles.*

Weitere Übungsfragen: Unterschied zwischen IP-Adresse, Port und Socket; TCP-ACK vs. Anwendungs-ACK; Vorteile persistenter Verbindungen; Umgang mit Offline-Fahrzeugen; veraltete UDP-Messwerte erkennen.

| Deutsch | Englisch |
|---|---|
| Verbindungsaufbau | Connection establishment |
| Paketverlust | Packet loss |
| Empfangsbestätigung | Acknowledgement |
| Nutzdaten | Payload |
| Sequenznummer | Sequence number |
| Empfangspuffer | Receive buffer |
| Latenz | Latency |
| Durchsatz | Throughput |

## 10. Gezielte Lernressourcen

- [Java 21 InetAddress](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/InetAddress.html)
- [Java 21 Socket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/Socket.html)
- [Java 21 ServerSocket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/ServerSocket.html)
- [Java 21 DatagramSocket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/DatagramSocket.html)
- [Java 21 DatagramPacket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/DatagramPacket.html)
- [Oracle Socket-Tutorial](https://docs.oracle.com/javase/tutorial/networking/sockets/index.html) (älteres Tutorial, Grundlagen weiterhin nützlich)
- [PowerCert TCP vs. UDP – Videosuche](https://www.youtube.com/results?search_query=PowerCert+TCP+vs+UDP)
- [Wireshark](https://www.wireshark.org/) (optional)

## 11. Abgabe und nächste Lernziele

- [ ] Alle erforderlichen Java-Dateien lassen sich kompilieren.
- [ ] TCP- und UDP-Beispiele laufen lokal.
- [ ] Diagnose- und Fehlereingabetests sind erfolgreich.
- [ ] Konsolenausgaben und gemessene Verbindungszeiten dokumentieren.
- [ ] Code einschließlich Fehlern und offenen Fragen zur Prüfung einreichen.
- [ ] Code und Interviewantworten in eigenen Worten erklären können.

Nach der Wiederholung: Konzept 4.5 (Paketverlust, Latenz, Durchsatz, Bandbreite, Jitter), 4.6 (Auswahl von Transportprotokollen im Fahrzeugkontext), DNS/HTTP/HTTPS, OSI- und TCP/IP-Modelle, Netzwerkwiederholung, MQTT Publish/Subscribe und QoS, verteilte Systeme, Docker, Kotlin/Spring Boot und PostgreSQL-Integration.

Diese README ist ein Lernplan mit Aufgabenbeschreibung. Sie behauptet nicht, dass ausstehende Programme bereits implementiert oder ausgeführt wurden. Projektstruktur und Zeitplan sind flexible Vorschläge.
