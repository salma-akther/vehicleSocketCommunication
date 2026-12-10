# Distributed Vehicle Backend | Learning & Practice

> Personal preparation project for the Vector Informatik internship: Vorentwicklung für verteilte Fahrzeug-Backend-Anwendungen, Stuttgart.

**Learning checkpoint:** 9 December 2026  
**Target internship start:** 1 March 2027 (assumed)  
**Study time:** 2–3 hours per day  
**Background:** Digital Process and Technology; intermediate Java, basic C++, German B2.

## 1. Goal and current scope

Build a solid understanding of networking, vehicle telemetry and distributed backend applications before moving to MQTT, Kotlin/Spring Boot and Docker. The current project uses Java 21 and localhost sockets. It is an educational simulator, not production automotive software or a project affiliated with Vector.

```mermaid
flowchart LR
    A[Simulated sensors] --> B[Vehicle client]
    B -->|TCP or UDP| C[Java backend]
    C --> D[Diagnostics and console output]
```

Future architecture (not implemented yet): vehicle simulator → MQTT broker → Kotlin/Spring Boot services → PostgreSQL → REST API. Docker Compose will later support local deployment.

## 2. Learning progress

| Topic | Theory | Practical status |
|---|---|---|
| Client/server architecture | Covered | Initial local Java exercise reviewed |
| IP addresses and localhost | Covered; quiz 5/6 | InetAddress assignment pending review |
| Ports and sockets | Covered | TCP diagnostics integration pending review |
| Vehicle simulation | Covered; quiz 3/3 | Sensor generator pending review |
| 4.1 Transport protocols | Quiz 6/6 | TransportDemo pending review |
| 4.2 TCP reliability | Quiz 6/6 | Continuous TCP transmission pending review |
| 4.3 TCP handshake | Quiz 7/7 | Connection timing experiments pending review |
| 4.4 UDP | Quiz 7/7 | UDP client/server and exercises pending review |
| 4.5 Network performance | Not started | Deferred |

Pending review means completion has not been verified, not necessarily that no code exists.

## 3. Concepts learned

| Concept | Key takeaway |
|---|---|
| Client/server | Vehicle client sends telemetry; backend receives and processes it. |
| LAN/WAN | Local networks connect nearby devices; wide-area networks connect distant systems. |
| IPv4 / IPv6 | 32-bit / 128-bit addresses respectively. |
| Localhost | 127.0.0.1 or ::1 refers to the local machine; Wi-Fi is not needed. |
| Private IPv4 | 10.0.0.0/8, 172.16.0.0/12, 192.168.0.0/16; not globally routed. NAT often enables outbound internet access. |
| Ports | Identify transport endpoints; range 0–65535 (port 0 has special uses). TCP and UDP have separate port spaces. |
| Socket | Software communication endpoint. TCP connections are identified by source/destination IP and port within TCP. |
| Simulation | A model imitates a real system; synthetic readings replace physical sensors in our project. |
| TCP | Connection-oriented, reliable, ordered byte stream; application must define message boundaries. |
| UDP | Connectionless datagrams; no built-in delivery, ordering or duplicate protection. |
| TCP sequence numbers | Identify byte positions, not application message numbers. |
| TCP ACK | Indicates next expected byte; does not prove database storage. |
| Retransmission | TCP can resend missing bytes automatically while recovery is possible. |
| Head-of-line blocking | Missing earlier TCP bytes can delay delivery of later bytes to the application. |
| TCP handshake | SYN → SYN-ACK → ACK; synchronizes initial sequence numbers. |
| Persistent connection | Reuses one connection for multiple messages, reducing repeated setup overhead. |
| UDP header | 8 bytes: source port, destination port, length, checksum. |
| Application ACK | Confirms an application-defined operation, e.g. successful database commit. |

### Networking layers (preview)

| Layer | Examples |
|---|---|
| Application | MQTT, HTTP, DNS, telemetry format |
| Transport | TCP, UDP |
| Internet | IP |
| Network access | Ethernet, Wi-Fi |

Common ports: SSH 22, DNS 53, HTTP 80, HTTPS 443, MQTT 1883, MQTT over TLS 8883, PostgreSQL 5432, Spring Boot commonly 8080. Our exercises use port 5000.

### Automotive context

Real speed and temperature values originate from sensors and ECUs; battery state of charge is generally estimated by the BMS. A gateway/telematics unit can collect data from in-vehicle networks such as CAN or Automotive Ethernet and forward it over cellular connectivity. Actual vehicle architectures vary. SOME/IP supports TCP and UDP; SOME/IP Service Discovery uses UDP.

TCP is suitable for diagnostic reports and complete historical records, with additional application reliability mechanisms. UDP can suit latency-sensitive data where stale readings are less useful. UDP is not always faster, and neither protocol alone guarantees successful application processing.

## 4. Setup and repository layout

Install JDK 21, IntelliJ IDEA (or another Java IDE), and Git. No external dependencies are required for these exercises.

Suggested layout (adapt to your existing project; no need to recreate working files):

```text
VehicleSocketCommunication/
├── README.md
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

Use separate files for public classes. Keep the earlier local-only VehicleClient and BackendServer classes in a separate package or rename them to avoid duplicate class names. Examples assume the default package. From the repository root, create an `out` directory, then compile with `javac -d out src/*.java` (adjust for your shell/package layout). Run server and client in separate terminals, e.g. `java -cp out BackendServer` and `java -cp out VehicleClient`. In IntelliJ, run the respective main methods.

## 5. Practical assignments in completion order

### A0. Local diagnostics (reviewed)

- [x] Generate `CAR002,120,115,10`.
- [x] Split CSV fields and parse speed, temperature and battery.
- [x] Warn independently when temperature > 105°C and battery < 20%.
- [ ] Add units, named constants, field-count validation and numeric error handling.
- [ ] Test boundary conditions and invalid input.

The original exercise used local method calls, not real networking. Thresholds are illustrative, not vehicle safety specifications.

### A1. IP address investigation (20 minutes)

- [ ] Create `IPAddressDemo.java` using `InetAddress.getByName()`.
- [ ] Iterate through `127.0.0.1`, `192.168.1.10`, `8.8.8.8`.
- [ ] Print `getHostAddress()`, `isLoopbackAddress()`, `isSiteLocalAddress()`.

| Address | Loopback | Site-local |
|---|---|---|
| 127.0.0.1 | true | false |
| 192.168.1.10 | false | true |
| 8.8.8.8 | false | false |

These methods classify addresses; they do not prove reachability. Try `ping 127.0.0.1`, `ipconfig` (Windows) or `ip addr` (Linux), `ifconfig` (macOS), and `nslookup example.com`.

### A2. TCP client/server with diagnostics (45–60 minutes)

- [ ] Create a `ServerSocket` bound to `127.0.0.1:5000` and call `accept()`.
- [ ] Connect `VehicleClient` using `new Socket("127.0.0.1", 5000)`.
- [ ] Use `PrintWriter` with auto-flush and `BufferedReader.readLine()`.
- [ ] Send `CAR002,120,115,10` and integrate `processData()` from A0.
- [ ] Return `Vehicle diagnostics completed` after successful processing; read it in the client.
- [ ] Use try-with-resources and handle IOException.
- [ ] Test server stopped, wrong port 6000, duplicate TCP server on port 5000, and localhost with Wi-Fi disabled.

Expected server output (wording may vary):

```text
Vehicle connected!
Vehicle: CAR002
Speed: 120 km/h
Temperature: 115°C
Battery: 10%
Warning: High temperature
Warning: Low battery
```

This version accepts one client and one message, then exits. Restart the server for each experiment. The application ACK confirms processing only, not database storage.

### A3. Simulated vehicle sensors (25–35 minutes)

- [ ] Create `VehicleSensors.java` with `getSpeed()`, `getTemperature()`, `getBatteryLevel()`.
- [ ] Use `Random.nextInt(161)`, `70 + random.nextInt(51)`, `random.nextInt(101)` respectively.
- [ ] Replace hardcoded readings in the client with generated values.
- [ ] Keep a deterministic test case to verify warnings.

Random values are synthetic test data, not a realistic physical vehicle model. Optional improvement: gradual acceleration/braking and a reproducible random seed.

### A4. TCP vs UDP socket inspection (15 minutes)

- [ ] Create `TransportDemo.java`.
- [ ] Open `new Socket()` and `new DatagramSocket()` in try-with-resources.
- [ ] Print both `isConnected()` values, UDP `isBound()` and UDP `getLocalPort()`.

Expected: TCP connected false, UDP connected false, UDP bound true, dynamically assigned UDP port. This exercise does not transmit data.

### A5. Continuous TCP telemetry (40–50 minutes)

- [ ] Open one TCP connection outside the sending loop.
- [ ] Send five messages with speeds 60, 70, 80, 90, 100 km/h, temperature 95°C and battery 80%.
- [ ] Wait one second between readings using `Thread.sleep(1000)`.
- [ ] Replace the server's single read with `while ((data = input.readLine()) != null)`.
- [ ] For this first experiment, remove application ACK writing/reading on both sides to avoid mismatched protocol behaviour.
- [ ] Close the client after sending all readings; handle InterruptedException (restore interrupt status).
- [ ] Verify all five messages arrive in order over one connection.
- [ ] Integrate sensor generation and diagnostics after the deterministic test passes.

Expected server output:

```text
Received: CAR002,60,95,80
Received: CAR002,70,95,80
Received: CAR002,80,95,80
Received: CAR002,90,95,80
Received: CAR002,100,95,80
```

Newlines delimit messages in our application protocol. TCP itself does not preserve message boundaries. This is still a single-client server.

### A6. TCP handshake timing (25–35 minutes)

- [ ] Create `ConnectionTest.java` using an unconnected `Socket`.
- [ ] Measure elapsed time around `socket.connect(new InetSocketAddress("127.0.0.1", 5000), 3000)` with `System.nanoTime()`.
- [ ] Convert nanoseconds to milliseconds by dividing by 1_000_000.0.
- [ ] Print connection status, local port, remote port and duration.
- [ ] Run five successful trials, restarting the single-client server each time.
- [ ] Test stopped server, wrong port and disabled Wi-Fi.

The measured duration includes Java/OS overhead, not just network RTT. The test sends no telemetry; ensure the server handles EOF without trying to parse null. A connection timeout is not a read timeout. Optional: inspect loopback traffic with Wireshark using `tcp.port == 5000`.

### A7. UDP vehicle communication (45–60 minutes)

- [ ] Create `UDPBackendServer.java` using `DatagramSocket(5000, InetAddress.getLoopbackAddress())`.
- [ ] Allocate a 1024-byte receive buffer; create a fresh `DatagramPacket` for each receive.
- [ ] Call `socket.receive(packet)` in a loop.
- [ ] Decode using `new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8)`.
- [ ] Print payload, sender IP and sender port.
- [ ] Create `UDPVehicleClient.java` with `DatagramSocket`, UTF-8 bytes and a destination `DatagramPacket` targeting loopback port 5000.
- [ ] Call `socket.send(packet)` and verify reception.
- [ ] Stop the backend and run the client again. Observe that send may succeed without a receiver.
- [ ] Send ten readings (60–150 km/h) at one-second intervals; handle interruption.
- [ ] Integrate temperature and battery warnings; stop the server manually after testing.

The 1024-byte buffer is adequate for these messages but can truncate larger datagrams. Use the same loopback address family on both sides. No handshake or accept call is needed. TCP and UDP can use the same numeric port because their port spaces are separate.

### A8. UDP stale-reading challenge (30–45 minutes; consolidation extension)

- [ ] Add an application sequence number to each message, e.g. `CAR002,4,120,95,80` (vehicle ID, sequence, speed, temperature, battery).
- [ ] Track the latest accepted sequence per vehicle using a `Map<String, Long>`.
- [ ] Accept only readings newer than the stored sequence; ignore older or duplicate readings for the live dashboard.
- [ ] Send sequence numbers 1, 2, 4, 3 with speeds 60, 80, 120, 100.
- [ ] Verify the final dashboard speed remains 120 km/h.

This is a simple single-session exercise. Real systems need a restart/session strategy, timestamp policy and separate historical storage requirements. Do not assume UDP itself supplies sequence numbers.

## 6. Test cases

| Input / condition | Expected behaviour |
|---|---|
| CAR002,120,115,10 | Both warnings |
| CAR002,80,95,80 | No warnings |
| CAR002,80,105,20 | No warnings at exact thresholds |
| CAR002,80,106,19 | Both warnings |
| CAR002,80,95,19 | Battery warning only |
| CAR002,80,106,80 | Temperature warning only |
| Missing field / non-numeric value | Reject safely; no uncaught parsing exception |
| Battery outside 0–100 or negative speed | Reject invalid reading |
| TCP server stopped | Normally connection refused on localhost |
| UDP server stopped | Send may succeed; reception not confirmed |
| UDP sequence 1,2,4,3 | Dashboard retains sequence 4 |

Use the original four-field format for A0–A7 and the explicitly extended format for A8. Do not mix formats without updating the parser.

## 7. Distributed systems reasoning to remember

- Tunnel outage: at one reading/second for five minutes, 300 readings are generated. A persistent local queue can retain them until connectivity returns.
- Reliable storage: save locally → send → backend commits → application ACK → remove from local queue. Retry unacknowledged messages and deduplicate by message ID. TCP ACK alone is insufficient.
- Fleet calculation: 1,000 vehicles × 1 message/sec × 60 sec = 60,000 messages/min. New connection per message requires 60,000 handshakes; one persistent connection per vehicle requires 1,000 initial handshakes, assuming no failures and sufficient capacity.
- Earlier pending throughput question: 1,000 messages/sec arrive; sequential processing at 10 ms/message handles 100/sec. Explain the backlog and propose improvements before checking the answer with your mentor.
- Live dashboard vs history: latest readings may matter most for the dashboard; historical storage may require every reading and additional delivery guarantees.

## 8. Suggested consolidation schedule

| Session | Work | Approximate time |
|---|---|---|
| Day 1 | A0 validation, A1, A2, A3 | 2–3 hours |
| Day 2 | A4, A5, A6, repeat TCP tests | 2–3 hours |
| Day 3 | A7, A8, regression tests and documentation | 2–3 hours |

These are suggested sessions, not fixed deadlines. Finish and review the code before starting the next theory lesson.

## 9. Interview revision (English / German B2)

**TCP vs UDP:** TCP provides reliable, ordered byte transmission. UDP sends independent datagrams without built-in delivery guarantees. Choose according to reliability and latency requirements.

*TCP ermöglicht eine zuverlässige und geordnete Datenübertragung. UDP ist verbindungslos und garantiert weder die Zustellung noch die Reihenfolge der Datagramme.*

**TCP handshake:** SYN, SYN-ACK, ACK synchronize initial sequence numbers and establish the connection.

*Der TCP-Drei-Wege-Handshake besteht aus SYN, SYN-ACK und ACK. Dadurch wird die Verbindung aufgebaut.*

**Simulation:** A model imitates a real system so software can be tested without physical vehicles.

*Eine Simulation bildet das Verhalten eines realen Systems mithilfe eines Modells nach.*

Other questions to practise: IP vs port vs socket; TCP ACK vs application ACK; why persistent connections; how to handle offline vehicles; how to reject outdated UDP readings.

Vocabulary: Verbindungsaufbau (connection establishment), Paketverlust (packet loss), Empfangsbestätigung (acknowledgement), Nutzdaten (payload), Sequenznummer (sequence number), Empfangspuffer (receive buffer), Latenz (latency), Durchsatz (throughput).

## 10. Focused resources

- [Java 21 InetAddress](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/InetAddress.html)
- [Java 21 Socket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/Socket.html)
- [Java 21 ServerSocket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/ServerSocket.html)
- [Java 21 DatagramSocket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/DatagramSocket.html)
- [Java 21 DatagramPacket](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/DatagramPacket.html)
- [Oracle socket tutorial](https://docs.oracle.com/javase/tutorial/networking/sockets/index.html) (older Java tutorial, fundamentals still useful)
- [PowerCert TCP vs UDP video search](https://www.youtube.com/results?search_query=PowerCert+TCP+vs+UDP)
- [Wireshark](https://www.wireshark.org/) (optional)

## 11. Submission and next milestones

- [ ] All required Java files compile.
- [ ] TCP and UDP demonstrations run locally.
- [ ] Diagnostic and invalid-input tests pass.
- [ ] Record console output and connection timing results.
- [ ] Submit code for review, including any errors or unresolved questions.
- [ ] Explain the code in your own words without copying interview answers blindly.

After consolidation: Concept 4.5 (packet loss, latency, throughput, bandwidth, jitter), 4.6 (automotive transport trade-offs), DNS/HTTP/HTTPS, OSI/TCP-IP models, networking review, MQTT publish/subscribe and QoS, distributed systems, Docker, Kotlin/Spring Boot and PostgreSQL integration.

This README is a learning plan and assignment specification. It does not claim that pending code has been implemented or executed. The suggested file layout and consolidation schedule are flexible.
