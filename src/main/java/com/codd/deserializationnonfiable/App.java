package com.codd.deserializationnonfiable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class App {
    public static void main(String[] args) throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
        BadCar badCar = new BadCar();
        badCar.object = new MaliciousObject();
        badCar.methodName = "maliciousMethod";
        
        Method method = badCar.object.getClass().getMethod(badCar.methodName);
        method.invoke(badCar.object);
    }
}
