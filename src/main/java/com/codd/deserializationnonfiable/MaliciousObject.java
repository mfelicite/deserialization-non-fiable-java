package com.codd.deserializationnonfiable;

import java.io.IOException;
import java.io.Serializable;

public class MaliciousObject implements Serializable {
    
    public static void maliciousMethod() {
        try {
            new ProcessBuilder("echo", "Oh, no! I've been hacked")
                .inheritIO()
                .start();        
        } catch (IOException e) {
            // handle error...
        }    
    }
}
