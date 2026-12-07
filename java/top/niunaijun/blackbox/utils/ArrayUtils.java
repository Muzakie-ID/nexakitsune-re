package top.niunaijun.blackbox.utils;

import j$.util.Objects;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArrayUtils {
    public static void checkOffsetAndCount(int i4, int i5, int i6) {
        if ((i5 | i6) < 0 || i5 > i4 || i4 - i5 < i6) {
            throw new ArrayIndexOutOfBoundsException(i5);
        }
    }

    public static <T> boolean contains(T[] tArr, T t3) {
        return indexOf(tArr, t3) != -1;
    }

    public static <T> T getFirst(Object[] objArr, Class<?> cls) {
        int iIndexOfFirst = indexOfFirst(objArr, cls);
        if (iIndexOfFirst != -1) {
            return (T) objArr[iIndexOfFirst];
        }
        return null;
    }

    public static <T> int indexOf(T[] tArr, T t3) {
        if (tArr == null) {
            return -1;
        }
        for (int i4 = 0; i4 < tArr.length; i4++) {
            if (Objects.equals(tArr[i4], t3)) {
                return i4;
            }
        }
        return -1;
    }

    public static int indexOfFirst(Object[] objArr, Class<?> cls) {
        if (!isEmpty(objArr)) {
            int i4 = -1;
            for (Object obj : objArr) {
                i4++;
                if (obj != null && cls == obj.getClass()) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public static int indexOfLast(Object[] objArr, Class<?> cls) {
        if (isEmpty(objArr)) {
            return -1;
        }
        for (int length = objArr.length; length > 0; length--) {
            int i4 = length - 1;
            Object obj = objArr[i4];
            if (obj != null && obj.getClass() == cls) {
                return i4;
            }
        }
        return -1;
    }

    public static int indexOfObject(Object[] objArr, Class<?> cls, int i4) {
        if (objArr == null) {
            return -1;
        }
        while (i4 < objArr.length) {
            if (cls.isInstance(objArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public static <T> boolean isEmpty(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static int protoIndexOf(Class<?>[] clsArr, Class<?> cls) {
        if (clsArr == null) {
            return -1;
        }
        for (int i4 = 0; i4 < clsArr.length; i4++) {
            if (clsArr[i4] == cls) {
                return i4;
            }
        }
        return -1;
    }

    public static Object[] push(Object[] objArr, Object obj) {
        Object[] objArr2 = new Object[objArr.length + 1];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        objArr2[objArr.length] = obj;
        return objArr2;
    }

    public static <T> T[] trimToSize(T[] tArr, int i4) {
        if (tArr == null || i4 == 0) {
            return null;
        }
        return tArr.length == i4 ? tArr : (T[]) Arrays.copyOf(tArr, i4);
    }

    public static boolean contains(int[] iArr, int i4) {
        if (iArr == null) {
            return false;
        }
        for (int i5 : iArr) {
            if (i5 == i4) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(Object[] objArr, Class<?> cls, int i4) {
        if (!isEmpty(objArr)) {
            int i5 = -1;
            for (Object obj : objArr) {
                i5++;
                if (obj != null && obj.getClass() == cls && (i4 = i4 - 1) <= 0) {
                    return i5;
                }
            }
        }
        return -1;
    }

    public static int protoIndexOf(Class<?>[] clsArr, Class<?> cls, int i4) {
        if (clsArr == null) {
            return -1;
        }
        while (i4 < clsArr.length) {
            if (cls == clsArr[i4]) {
                return i4;
            }
            i4++;
        }
        return -1;
    }
}
