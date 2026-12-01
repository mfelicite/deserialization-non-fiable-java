package com.codd.deserializationnonfiable;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class GoodCar implements Serializable {
    
    private void readObject(ObjectInputStream ois) throws ClassNotFoundException, IOException {
        ois.defaultReadObject();
    }
}
