package org.example.consistenthashing;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ConsistentHashRing ring = new ConsistentHashRing(150); // 3 virtual nodes per server

        System.out.println("=== Adding Servers ===\n");
        ring.addServer("ServerA");
        ring.addServer("ServerB");
        ring.addServer("ServerC");

        System.out.println("\n=== Request Routing (Before adding ServerD) ===\n");
        String[] keys = {"user:1", "user:2", "user:3", "user:4", "user:5",
                "user:6", "user:7", "user:8", "user:9", "user:10",
                "order:1", "order:2", "order:3", "session:abc", "session:xyz"};

        Map<String, String> before = new HashMap<>();
        for (String key : keys) {
            String server = ring.getServer(key);
            before.put(key, server);
            System.out.println(key + " → " + server);
        }

        System.out.println("\n=== Adding ServerD ===\n");
        ring.addServer("ServerD");

        System.out.println("\n=== Request Routing (After adding ServerD) ===\n");
        int remapped = 0;
        for (String key : keys) {
            String server = ring.getServer(key);
            boolean changed = !server.equals(before.get(key));
            if (changed) remapped++;
            System.out.println(key + " → " + server + (changed ? " ← REMAPPED" : ""));
        }

        System.out.println("\nRemapped: " + remapped + "/" + keys.length + " keys");
    }
}
