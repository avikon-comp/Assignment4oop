package utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionUtils {
    public static void printClassInfo(Object obj) {
        Class<?> clazz = obj.getClass();

        System.out.println("\n=== REFLECTION INFO ===");
        System.out.println("Class name: " + clazz.getSimpleName());

        System.out.println("\nFields:");
        Field[] fields = clazz.getDeclaredFields();
        if (fields.length == 0) {
            System.out.println("No fields");
        } else {
            for (Field field : fields) {
                System.out.println("- " + field.getType().getSimpleName() + " " + field.getName());
            }
        }

        System.out.println("\nMethods:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("- " + method.getName());
        }
        System.out.println("=======================\n");
    }
}