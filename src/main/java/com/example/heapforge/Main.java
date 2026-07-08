package com.example.heapforge;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

public class Main {
    private final UserService service;

    public Main(UserService service) {
        this.service = service;
    }

    public static void main(String[] args) throws Exception {
        UserRepository repository = new UserRepository();
        UserService service = new UserService(repository);
        Main app = new Main(service);
        app.run(args);
    }

    private void run(String[] args) throws Exception {
        if (args.length == 0) {
            printHelp();
            System.exit(1);
        }

        String command = args[0].toLowerCase();
        if ("create".equals(command)) {
            handleCreate(args);
        } else if ("read".equals(command)) {
            handleRead(args);
        } else if ("update".equals(command)) {
            handleUpdate(args);
        } else if ("delete".equals(command)) {
            handleDelete(args);
        } else if ("list".equals(command)) {
            handleList();
        } else if ("seed".equals(command)) {
            handleSeed(args);
        } else if ("dump".equals(command)) {
            handleDump(args);
        } else if ("demo".equals(command)) {
            handleDemo(args);
        } else if ("help".equals(command) || "--help".equals(command) || "-h".equals(command)) {
            printHelp();
        } else {
            System.err.println("Unknown command: " + command);
            printHelp();
            System.exit(1);
        }
    }

    private void handleCreate(String[] args) {
        if (args.length != 3) {
            System.err.println("Usage: create <name> <email>");
            System.exit(1);
        }
        User user = service.create(args[1], args[2]);
        System.out.println("Created: " + user);
    }

    private void handleRead(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: read <id>");
            System.exit(1);
        }
        int id = parseInt(args[1]);
        User user = service.get(id);
        if (user == null) {
            System.out.println("User not found: " + id);
        } else {
            System.out.println(user);
        }
    }

    private void handleUpdate(String[] args) {
        if (args.length != 4) {
            System.err.println("Usage: update <id> <name> <email>");
            System.exit(1);
        }
        int id = parseInt(args[1]);
        User user = service.update(id, args[2], args[3]);
        if (user == null) {
            System.out.println("User not found: " + id);
        } else {
            System.out.println("Updated: " + user);
        }
    }

    private void handleDelete(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: delete <id>");
            System.exit(1);
        }
        int id = parseInt(args[1]);
        boolean removed = service.delete(id);
        System.out.println(removed ? "Deleted: " + id : "User not found: " + id);
    }

    private void handleList() {
        Collection<User> users = service.list();
        System.out.println("Users (" + users.size() + "):");
        for (User user : users) {
            System.out.println("  " + user);
        }
    }

    private void handleSeed(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: seed <count>");
            System.exit(1);
        }
        int count = parseInt(args[1]);
        long start = System.currentTimeMillis();
        service.seed(count);
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Seeded " + count + " users in " + elapsed + " ms. Total: " + service.count());
    }

    private void handleDump(String[] args) throws Exception {
        if (args.length < 2 || args.length > 3) {
            System.err.println("Usage: dump <path> [live]");
            System.exit(1);
        }
        Path path = Paths.get(args[1]);
        boolean live = args.length == 3 && Boolean.parseBoolean(args[2]);

        System.out.println("Dumping heap to " + path + " (live=" + live + ")...");
        long start = System.currentTimeMillis();
        HeapDumper.dump(path, live);
        long elapsed = System.currentTimeMillis() - start;
        long bytes = path.toFile().length();
        System.out.println("Heap dump written: " + path);
        System.out.println("Size: " + bytes + " bytes (" + (bytes / 1024 / 1024) + " MB) in " + elapsed + " ms");
    }

    private void handleDemo(String[] args) throws Exception {
        if (args.length < 2 || args.length > 4) {
            System.err.println("Usage: demo <path> [count] [live]");
            System.exit(1);
        }
        Path path = Paths.get(args[1]);
        int count = args.length >= 3 ? parseInt(args[2]) : 1000;
        boolean live = args.length == 4 && Boolean.parseBoolean(args[3]);

        System.out.println("Demo: seeding " + count + " users, then dumping heap to " + path + " (live=" + live + ")");
        service.seed(count);
        System.out.println("Total users in heap: " + service.count());
        handleDump(new String[] { "dump", path.toString(), String.valueOf(live) });
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            System.err.println("Invalid integer: " + value);
            System.exit(1);
            return 0;
        }
    }

    private void printHelp() {
        System.out.println("HeapForge");
        System.out.println();
        System.out.println("Usage: java -jar heapforge.jar <command> [args]");
        System.out.println();
        System.out.println("Commands:");
        System.out.println("  create <name> <email>     Create a new user");
        System.out.println("  read <id>                 Read a user by id");
        System.out.println("  update <id> <name> <email> Update a user");
        System.out.println("  delete <id>               Delete a user");
        System.out.println("  list                      List all users");
        System.out.println("  seed <count>              Create many users with varied data");
        System.out.println("  dump <path> [live]        Write an HPROF heap dump (live=true skips unreachable objects)");
        System.out.println("  demo <path> [count] [live] Seed users and dump heap in one JVM");
        System.out.println("  help                      Show this help");
    }
}
