# HeapForge

A minimal Java CRUD application that generates HPROF heap dumps for testing.

## Purpose

HeapForge creates real Java objects (users, addresses, arrays, collections) in memory and writes a standard `.hprof` heap dump using the JVM's `HotSpotDiagnosticMXBean`. 

## Requirements

- Java 11 or later runtime
- Maven 3.6 or later
- A JDK with `javac` for Java 11 or later to build

## Build

```bash
cd /home/archon/experiment/heapforge
mvn clean package
```

The executable JAR is produced at:

```
target/heapforge-1.0-SNAPSHOT.jar
```

## Usage

```bash
java -jar target/heapforge-1.0-SNAPSHOT.jar <command> [args]
```

### Commands

| Command | Description |
|---------|-------------|
| `create <name> <email>` | Create a single user |
| `read <id>` | Read a user by id |
| `update <id> <name> <email>` | Update a user |
| `delete <id>` | Delete a user |
| `list` | List all users |
| `seed <count>` | Create many users with varied data |
| `dump <path> [live]` | Write an HPROF heap dump (`live=true` skips unreachable objects) |
| `demo <path> [count] [live]` | Seed users and dump the heap in one JVM |
| `help` | Show help |

## Important note about JVM state

Each `java -jar` invocation runs in a new JVM, so in-memory state is not shared across separate commands. To generate a heap dump that actually contains your CRUD data, use the `demo` command, which seeds users and dumps the heap inside the same JVM.

## Generate a heap dump 

```bash
java -jar target/heapforge-1.0-SNAPSHOT.jar demo dumps/heapforge.hprof 5000 true
```

This creates 5,000 users with varied fields and writes `dumps/heapforge.hprof`.

## Project layout

```
heapforge/
  pom.xml
  src/main/java/com/example/heapforge/
    Main.java           CLI entry point
    User.java           Entity with primitives, arrays, lists, maps
    Address.java        Nested entity
    Role.java           Enum
    UserRepository.java In-memory CRUD store
    UserService.java    CRUD business logic
    HeapDumper.java     HotSpotDiagnosticMXBean wrapper
```

## License

MIT
