package com.codd.deserializationnonfiable;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class BadCar implements Serializable {
    
    Object object;
    String methodName;
    
    private void readObject(ObjectInputStream ois) throws ClassNotFoundException, IOException {
        ois.defaultReadObject();
    }
}
