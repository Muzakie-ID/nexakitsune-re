package top.niunaijun.blackbox.utils.compat;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class StartActivityCompat {
    private static int appThreadIndex;
    private static int callingFeatureIdIndex;
    private static int callingPageIndex;
    private static int flagsIndex;
    private static int index;
    private static int intentIndex;
    private static int optionsIndex;
    private static int profilerInfoIndex;
    private static int requestCodeIndex;
    private static int resolvedTypeIndex;
    private static int resultToIndex;
    private static int resultWhoIndex;

    static {
        if (!BuildCompat.isR()) {
            int i4 = index;
            appThreadIndex = i4;
            callingPageIndex = i4 + 1;
            intentIndex = i4 + 2;
            resolvedTypeIndex = i4 + 3;
            resultToIndex = i4 + 4;
            resultWhoIndex = i4 + 5;
            requestCodeIndex = i4 + 6;
            flagsIndex = i4 + 7;
            profilerInfoIndex = i4 + 8;
            index = i4 + 10;
            optionsIndex = i4 + 9;
            return;
        }
        int i5 = index;
        appThreadIndex = i5;
        callingPageIndex = i5 + 1;
        callingFeatureIdIndex = i5 + 2;
        intentIndex = i5 + 3;
        resolvedTypeIndex = i5 + 4;
        resultToIndex = i5 + 5;
        resultWhoIndex = i5 + 6;
        requestCodeIndex = i5 + 7;
        flagsIndex = i5 + 8;
        profilerInfoIndex = i5 + 9;
        index = i5 + 11;
        optionsIndex = i5 + 10;
    }

    public static int getAppThreadIndex() {
        return appThreadIndex;
    }

    public static String getCallingPackage(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = callingPageIndex;
        if (length < i4) {
            return null;
        }
        return (String) objArr[i4];
    }

    public static int getCallingPageIndex() {
        return callingPageIndex;
    }

    public static int getFlags(Object[] objArr) {
        if (objArr == null) {
            return -1;
        }
        int length = objArr.length;
        int i4 = flagsIndex;
        if (length < i4) {
            return -1;
        }
        return ((Integer) objArr[i4]).intValue();
    }

    public static int getFlagsIndex() {
        return flagsIndex;
    }

    public static Object getIApplicationThread(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = appThreadIndex;
        if (length < i4) {
            return null;
        }
        return objArr[i4];
    }

    public static Intent getIntent(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = intentIndex;
        if (length < i4) {
            return null;
        }
        return (Intent) objArr[i4];
    }

    public static int getIntentIndex() {
        return intentIndex;
    }

    public static Bundle getOptions(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = optionsIndex;
        if (length < i4) {
            return null;
        }
        return (Bundle) objArr[i4];
    }

    public static int getOptionsIndex() {
        return optionsIndex;
    }

    public static Object getProfilerInfo(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = profilerInfoIndex;
        if (length < i4) {
            return null;
        }
        return objArr[i4];
    }

    public static int getProfilerInfoIndex() {
        return profilerInfoIndex;
    }

    public static int getRequestCode(Object[] objArr) {
        if (objArr == null) {
            return -1;
        }
        int length = objArr.length;
        int i4 = requestCodeIndex;
        if (length < i4) {
            return -1;
        }
        return ((Integer) objArr[i4]).intValue();
    }

    public static int getRequestCodeIndex() {
        return requestCodeIndex;
    }

    public static String getResolvedType(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = resolvedTypeIndex;
        if (length < i4) {
            return null;
        }
        return (String) objArr[i4];
    }

    public static int getResolvedTypeIndex() {
        return resolvedTypeIndex;
    }

    public static IBinder getResultTo(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = resultToIndex;
        if (length < i4) {
            return null;
        }
        return (IBinder) objArr[i4];
    }

    public static int getResultToIndex() {
        return resultToIndex;
    }

    public static String getResultWho(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i4 = resultWhoIndex;
        if (length < i4) {
            return null;
        }
        return (String) objArr[i4];
    }

    public static int getResultWhoIndex() {
        return resultWhoIndex;
    }

    public static void setAppThreadIndex(int i4) {
        appThreadIndex = i4;
    }

    public static void setCallingPageIndex(int i4) {
        callingPageIndex = i4;
    }

    public static void setFlagsIndex(int i4) {
        flagsIndex = i4;
    }

    public static void setIntentIndex(int i4) {
        intentIndex = i4;
    }

    public static void setOptionsIndex(int i4) {
        optionsIndex = i4;
    }

    public static void setProfilerInfoIndex(int i4) {
        profilerInfoIndex = i4;
    }

    public static void setRequestCodeIndex(int i4) {
        requestCodeIndex = i4;
    }

    public static void setResolvedTypeIndex(int i4) {
        resolvedTypeIndex = i4;
    }

    public static void setResultToIndex(int i4) {
        resultToIndex = i4;
    }

    public static void setResultWhoIndex(int i4) {
        resultWhoIndex = i4;
    }
}
