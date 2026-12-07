package top.niunaijun.blackbox.utils;

import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public class ReflectionClass {
    public static void print(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Class<? super Object> superclass = cls.getSuperclass();
            Class<?>[] interfaces = cls.getInterfaces();
            String string = Modifier.toString(cls.getModifiers());
            if (string.length() > 0) {
                System.out.print(string);
            }
            if (!cls.isInterface()) {
                System.out.print(" class ");
            }
            printType(cls);
            if (superclass != null && superclass != Object.class) {
                System.out.print(" extends ");
                printType(superclass);
            }
            if (interfaces.length > 0) {
                System.out.print(" implements ");
                for (int i4 = 0; i4 < interfaces.length; i4++) {
                    if (i4 > 0) {
                        System.out.print(", ");
                    }
                    printType(interfaces[i4]);
                }
            }
            PrintStream printStream = System.out;
            printStream.print(" {\n");
            printConstructors(cls);
            printStream.println();
            printMethods(cls);
            printStream.println();
            printFields(cls);
            printStream.println("}");
            printExtendsChain(cls);
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
        }
    }

    private static void printConstructors(Class cls) {
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            String name = constructor.getName();
            PrintStream printStream = System.out;
            printStream.print("    ");
            String string = Modifier.toString(constructor.getModifiers());
            if (string.length() > 0) {
                printStream.print(string.concat(" "));
            }
            printStream.print(name.substring(name.lastIndexOf(".") + 1) + " (");
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            for (int i4 = 0; i4 < parameterTypes.length; i4++) {
                if (i4 > 0) {
                    System.out.print(", ");
                }
                printType(parameterTypes[i4]);
            }
            PrintStream printStream2 = System.out;
            printStream2.print(")");
            Class<?>[] exceptionTypes = constructor.getExceptionTypes();
            if (exceptionTypes.length > 0) {
                printStream2.print(" throws ");
                for (int i5 = 0; i5 < exceptionTypes.length; i5++) {
                    if (i5 > 0) {
                        System.out.print(", ");
                    }
                    printType(exceptionTypes[i5]);
                }
            }
            System.out.println(";");
        }
    }

    public static void printExtendsChain(Class cls) {
        System.out.print("\n\nExtends chain:\n    ");
        printType(cls);
        Class superclass = cls.getSuperclass();
        while (superclass != Object.class) {
            System.out.print(" --> ");
            printType(superclass);
            superclass = superclass.getSuperclass();
        }
        System.out.print(" --> ");
        printType(superclass);
    }

    private static void printFields(Class cls) {
        for (Field field : cls.getDeclaredFields()) {
            Class<?> type = field.getType();
            String name = field.getName();
            PrintStream printStream = System.out;
            printStream.print("    ");
            String string = Modifier.toString(field.getModifiers());
            if (string.length() > 0) {
                printStream.print(string.concat(" "));
            }
            printType(type);
            printStream.println(" " + name + ";");
        }
    }

    private static void printMethods(Class cls) {
        for (Method method : cls.getDeclaredMethods()) {
            Class<?> returnType = method.getReturnType();
            String name = method.getName();
            PrintStream printStream = System.out;
            printStream.print("    ");
            String string = Modifier.toString(method.getModifiers());
            if (string.length() > 0) {
                printStream.print(string.concat(" "));
            }
            printType(returnType);
            printStream.print(" " + name + "(");
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (int i4 = 0; i4 < parameterTypes.length; i4++) {
                if (i4 > 0) {
                    System.out.print(", ");
                }
                printType(parameterTypes[i4]);
            }
            PrintStream printStream2 = System.out;
            printStream2.print(")");
            Class<?>[] exceptionTypes = method.getExceptionTypes();
            if (exceptionTypes.length > 0) {
                printStream2.print(" throws ");
                for (int i5 = 0; i5 < exceptionTypes.length; i5++) {
                    if (i5 > 0) {
                        System.out.print(", ");
                    }
                    printType(exceptionTypes[i5]);
                }
            }
            System.out.println(";");
        }
    }

    private static void printType(Class cls) {
        String name = cls.getName();
        if (!name.startsWith("[")) {
            System.out.print(name.substring(name.lastIndexOf(".") + 1));
            return;
        }
        if (name.startsWith("[C")) {
            System.out.print("char[]");
            return;
        }
        if (name.startsWith("[B")) {
            System.out.print("byte[]");
            return;
        }
        if (name.startsWith("[S")) {
            System.out.print("short[]");
            return;
        }
        if (name.startsWith("[I")) {
            System.out.print("int[]");
            return;
        }
        if (name.startsWith("[J")) {
            System.out.print("long[]");
            return;
        }
        if (name.startsWith("[F")) {
            System.out.print("float[]");
            return;
        }
        if (name.startsWith("[D")) {
            System.out.print("double[]");
            return;
        }
        if (name.startsWith("[Z")) {
            System.out.print("boolean[]");
            return;
        }
        if (name.startsWith("[L")) {
            System.out.print(name.substring(name.lastIndexOf(".") + 1, name.length() - 1) + "[]");
        }
    }
}
