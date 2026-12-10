package com.arcane.server;

import java.io.PrintStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Entry point for the Arcane Server.
 *
 * This is currently a foundation / skeleton implementation.
 * It starts, prints branding, loads the basic environment,
 * and stays alive so you can see the server process running.
 *
 * Full Minecraft protocol, worlds, entities, and gameplay
 * are not implemented yet.
 */
public class ArcaneBootstrap {

    private static final String VERSION = "1.0.0-SNAPSHOT";
    private static final String CODENAME = "Foundation";

    public static void main(String[] args) {
        PrintStream out = System.out;

        printBanner(out);

        out.println();
        log(out, "Starting Arcane Server " + VERSION + " (" + CODENAME + ")");
        log(out, "Java: " + System.getProperty("java.version") + " (" + System.getProperty("java.vendor") + ")");
        log(out, "OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
        log(out, "Working directory: " + System.getProperty("user.dir"));
        out.println();

        log(out, "Loading Universal Abstraction Layer...");
        sleep(400);
        log(out, "UAL initialized (skeleton mode)");

        log(out, "Initializing plugin system...");
        sleep(300);
        log(out, "Plugin loader ready (no plugins directory scanned yet)");

        log(out, "Preparing server environment...");
        sleep(300);

        out.println();
        log(out, "=================================================");
        log(out, "  Arcane Server is running (skeleton mode)");
        log(out, "  Create Once, Play Forever.");
        log(out, "=================================================");
        out.println();
        log(out, "NOTE: This is not a full Minecraft server yet.");
        log(out, "It does not accept Minecraft clients or run gameplay.");
        log(out, "This JAR demonstrates the project structure and build.");
        out.println();
        log(out, "Press Ctrl+C to stop the server.");
        out.println();

        // Keep the process alive
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            log(out, "Server interrupted, shutting down...");
            Thread.currentThread().interrupt();
        }

        log(out, "Arcane Server stopped.");
    }

    private static void printBanner(PrintStream out) {
        out.println();
        out.println("     █████╗ ██████╗  ██████╗ █████╗ ███╗   ██╗███████╗");
        out.println("    ██╔══██╗██╔══██╗██╔════╝██╔══██╗████╗  ██║██╔════╝");
        out.println("    ███████║██████╔╝██║     ███████║██╔██╗ ██║█████╗  ");
        out.println("    ██╔══██║██╔══██╗██║     ██╔══██║██║╚██╗██║██╔══╝  ");
        out.println("    ██║  ██║██║  ██║╚██████╗██║  ██║██║ ╚████║███████╗");
        out.println("    ╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝╚═╝  ╚═══╝╚══════╝");
        out.println();
        out.println("           Create Once, Play Forever.");
        out.println();
    }

    private static void log(PrintStream out, String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        out.println("[" + time + " INFO]: " + message);
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
