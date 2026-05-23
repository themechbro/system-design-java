package org.example.consistenthashing;

import java.util.SortedMap;
import java.util.TreeMap;


public class ConsistentHashRing {

    private final SortedMap <Integer, String> ring =  new TreeMap<>();
    private final int virtualNodes;

    public ConsistentHashRing(int virtualNodes){
        this.virtualNodes=virtualNodes;
    }

    public void addServer(String server){
        for (int i=0; i<virtualNodes; i++){
            int hash= hash(server + "#" + i );
            ring.put(hash, server);
            System.out.println("Added virtual node: " + server + "#" + i + " at position " + hash);
        }
    }

    public void removeServer(String server){
        for (int i = 0; i < virtualNodes; i++) {
            int hash = hash(server + "#" + i);
            ring.remove(hash);
        }
        System.out.println("Removed server: " + server);
    }

    public String getServer(String key){
        if(ring.isEmpty()) return null;
        int hash= hash(key);

        SortedMap<Integer, String>tailMap= ring.tailMap(hash);
        int targetHash= tailMap.isEmpty()? ring.firstKey(): tailMap.firstKey();
        return ring.get(targetHash);
    }


    private int hash(String key) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(key.getBytes());
            // Take first 4 bytes as int
            return Math.abs(((digest[0] & 0xFF) << 24) |
                    ((digest[1] & 0xFF) << 16) |
                    ((digest[2] & 0xFF) << 8)  |
                    (digest[3] & 0xFF));
        } catch (Exception e) {
            return Math.abs(key.hashCode());
        }
    }
}
