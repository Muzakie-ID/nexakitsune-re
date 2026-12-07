package top.niunaijun.blackbox.core.system.pm;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.ArrayMap;
import android.util.MutableInt;
import android.util.PrintWriterPrinter;
import androidx.lifecycle.x;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import top.niunaijun.blackbox.core.system.pm.BPackage.IntentInfo;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntentResolver<F extends BPackage.IntentInfo, R> {
    private static final boolean DEBUG = false;
    private static final String TAG = "IntentResolver";
    private static final boolean localLOGV = false;
    private static final boolean localVerificationLOGV = false;
    private static final Comparator mResolvePrioritySorter = new Comparator() { // from class: top.niunaijun.blackbox.core.system.pm.IntentResolver.1
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int priority = ((IntentFilter) obj).getPriority();
            int priority2 = ((IntentFilter) obj2).getPriority();
            if (priority > priority2) {
                return -1;
            }
            return priority < priority2 ? 1 : 0;
        }
    };
    private final HashSet<F> mFilters = new HashSet<>();
    private final ArrayMap<String, F[]> mTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mBaseTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mWildTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mSchemeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mActionToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mTypedActionToFilter = new ArrayMap<>();

    public class IteratorWrapper implements Iterator<F> {
        private F mCur;
        private final Iterator<F> mI;

        public IteratorWrapper(Iterator<F> it) {
            this.mI = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.mI.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            F f4 = this.mCur;
            if (f4 != null) {
                IntentResolver.this.removeFilterInternal(f4);
            }
            this.mI.remove();
        }

        @Override // java.util.Iterator
        public F next() {
            F next = this.mI.next();
            this.mCur = next;
            return next;
        }
    }

    private void buildResolveList(Intent intent, FastImmutableArraySet<String> fastImmutableArraySet, boolean z3, boolean z4, String str, String str2, F[] fArr, List<R> list, int i4) {
        F f4;
        String str3;
        Uri uri;
        String str4;
        F[] fArr2 = fArr;
        String action = intent.getAction();
        Uri data = intent.getData();
        String str5 = intent.getPackage();
        int length = fArr2 != null ? fArr2.length : 0;
        int i5 = 0;
        boolean z5 = false;
        while (i5 < length && (f4 = fArr2[i5]) != null) {
            if (z3) {
                Slog.v(TAG, "Matching against filter " + f4);
            }
            if (str5 == null || isPackageForFilter(str5, f4)) {
                if (allowFilterResult(f4, list)) {
                    str3 = action;
                    uri = data;
                    int iMatch = f4.intentFilter.match(action, str, str2, data, fastImmutableArraySet, TAG);
                    if (iMatch >= 0) {
                        if (z3) {
                            Slog.v(TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch) + " hasDefault=" + f4.intentFilter.hasCategory("android.intent.category.DEFAULT"));
                        }
                        if (!z4 || f4.intentFilter.hasCategory("android.intent.category.DEFAULT")) {
                            R rNewResult = newResult(f4, iMatch, i4);
                            if (z3) {
                                Slog.v(TAG, "    Created result: " + rNewResult);
                            }
                            if (rNewResult != null) {
                                list.add(rNewResult);
                            }
                        } else {
                            z5 = true;
                        }
                    } else if (z3) {
                        if (iMatch == -4) {
                            str4 = "category";
                        } else if (iMatch == -3) {
                            str4 = "action";
                        } else if (iMatch != -2) {
                            str4 = iMatch != -1 ? "unknown reason" : "type";
                        } else {
                            str4 = "data";
                        }
                        Slog.v(TAG, "  Filter did not match: ".concat(str4));
                    }
                } else if (z3) {
                    Slog.v(TAG, "  Filter's target already added");
                }
                i5++;
                fArr2 = fArr;
                action = str3;
                data = uri;
            } else if (z3) {
                Slog.v(TAG, "  Filter is not from package " + str5 + "; skipping");
            }
            str3 = action;
            uri = data;
            i5++;
            fArr2 = fArr;
            action = str3;
            data = uri;
        }
        if (z3 && z5) {
            if (list.size() == 0) {
                Slog.v(TAG, "resolveIntent failed: found match, but none with CATEGORY_DEFAULT");
            } else if (list.size() > 1) {
                Slog.v(TAG, "resolveIntent: multiple matches, only some with CATEGORY_DEFAULT");
            }
        }
    }

    private ArrayList<F> collectFilters(F[] fArr, IntentFilter intentFilter) {
        F f4;
        ArrayList<F> arrayList = null;
        if (fArr != null) {
            for (int i4 = 0; i4 < fArr.length && (f4 = fArr[i4]) != null; i4++) {
                if (filterEquals(f4.intentFilter, intentFilter)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(f4);
                }
            }
        }
        return arrayList;
    }

    public static boolean filterEquals(IntentFilter intentFilter, IntentFilter intentFilter2) {
        int iCountActions = intentFilter.countActions();
        if (iCountActions != intentFilter2.countActions()) {
            return false;
        }
        for (int i4 = 0; i4 < iCountActions; i4++) {
            if (!intentFilter2.hasAction(intentFilter.getAction(i4))) {
                return false;
            }
        }
        int iCountCategories = intentFilter.countCategories();
        if (iCountCategories != intentFilter2.countCategories()) {
            return false;
        }
        for (int i5 = 0; i5 < iCountCategories; i5++) {
            if (!intentFilter2.hasCategory(intentFilter.getCategory(i5))) {
                return false;
            }
        }
        int iCountDataSchemes = intentFilter.countDataSchemes();
        if (iCountDataSchemes != intentFilter2.countDataSchemes()) {
            return false;
        }
        for (int i6 = 0; i6 < iCountDataSchemes; i6++) {
            if (!intentFilter2.hasDataScheme(intentFilter.getDataScheme(i6))) {
                return false;
            }
        }
        return intentFilter.countDataSchemeSpecificParts() == intentFilter2.countDataSchemeSpecificParts();
    }

    private static FastImmutableArraySet<String> getFastIntentCategories(Intent intent) {
        Set<String> categories = intent.getCategories();
        if (categories == null) {
            return null;
        }
        return new FastImmutableArraySet<>((String[]) categories.toArray(new String[categories.size()]));
    }

    private final int register_intent_filter(F f4, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i4 = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i4++;
            addFilter(arrayMap, it.next(), f4);
        }
        return i4;
    }

    private final int register_mime_types(F f4, String str) {
        String strIntern;
        Iterator<String> itTypesIterator = f4.intentFilter.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i4 = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i4++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next.concat("/*");
            }
            addFilter(this.mTypeToFilter, next, f4);
            if (iIndexOf > 0) {
                addFilter(this.mBaseTypeToFilter, strIntern, f4);
            } else {
                addFilter(this.mWildTypeToFilter, strIntern, f4);
            }
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void remove_all_objects(ArrayMap<String, F[]> arrayMap, String str, Object obj) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr != null) {
            int length = intentInfoArr.length - 1;
            while (length >= 0 && intentInfoArr[length] == null) {
                length--;
            }
            int i4 = length;
            while (length >= 0) {
                if (intentInfoArr[length] == obj) {
                    int i5 = i4 - length;
                    if (i5 > 0) {
                        System.arraycopy(intentInfoArr, length + 1, intentInfoArr, length, i5);
                    }
                    intentInfoArr[i4] = null;
                    i4--;
                }
                length--;
            }
            if (i4 < 0) {
                arrayMap.remove(str);
            } else if (i4 < intentInfoArr.length / 2) {
                BPackage.IntentInfo[] intentInfoArrNewArray = newArray(i4 + 2);
                System.arraycopy(intentInfoArr, 0, intentInfoArrNewArray, 0, i4 + 1);
                arrayMap.put(str, intentInfoArrNewArray);
            }
        }
    }

    private final int unregister_intent_filter(F f4, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i4 = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i4++;
            remove_all_objects(arrayMap, it.next(), f4);
        }
        return i4;
    }

    private final int unregister_mime_types(F f4, String str) {
        String strIntern;
        Iterator<String> itTypesIterator = f4.intentFilter.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i4 = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i4++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next.concat("/*");
            }
            remove_all_objects(this.mTypeToFilter, next, f4);
            if (iIndexOf > 0) {
                remove_all_objects(this.mBaseTypeToFilter, strIntern, f4);
            } else {
                remove_all_objects(this.mWildTypeToFilter, strIntern, f4);
            }
        }
        return i4;
    }

    public void addFilter(F f4) {
        this.mFilters.add(f4);
        int iRegister_intent_filter = register_intent_filter(f4, f4.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int iRegister_mime_types = register_mime_types(f4, "      Type: ");
        if (iRegister_intent_filter == 0 && iRegister_mime_types == 0) {
            register_intent_filter(f4, f4.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (iRegister_mime_types != 0) {
            register_intent_filter(f4, f4.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }

    public boolean allowFilterResult(F f4, List<R> list) {
        return true;
    }

    public void dumpFilter(PrintWriter printWriter, String str, F f4) {
        printWriter.print(str);
        printWriter.println(f4);
    }

    public void dumpFilterLabel(PrintWriter printWriter, String str, Object obj, int i4) {
        printWriter.print(str);
        printWriter.print(obj);
        printWriter.print(": ");
        printWriter.println(i4);
    }

    public boolean dumpMap(PrintWriter printWriter, String str, String str2, String str3, ArrayMap<String, F[]> arrayMap, String str4, boolean z3, boolean z4) {
        boolean z5;
        String str5;
        F f4;
        PrintWriterPrinter printWriterPrinter;
        String strG = x.g(str3, "  ");
        String strG2 = x.g(str3, "    ");
        ArrayMap arrayMap2 = new ArrayMap();
        String str6 = str2;
        boolean z6 = false;
        PrintWriterPrinter printWriterPrinter2 = null;
        for (int i4 = 0; i4 < arrayMap.size(); i4++) {
            F[] fArrValueAt = arrayMap.valueAt(i4);
            int length = fArrValueAt.length;
            if (!z4 || z3) {
                z5 = z6;
                str6 = str6;
                printWriterPrinter2 = printWriterPrinter2;
                int i5 = 0;
                boolean z7 = false;
                while (i5 < length) {
                    F f5 = fArrValueAt[i5];
                    if (f5 == null) {
                        break;
                    }
                    if (str4 == null || isPackageForFilter(str4, f5)) {
                        if (str6 != null) {
                            printWriter.print(str);
                            printWriter.println(str6);
                            str6 = null;
                        }
                        if (!z7) {
                            printWriter.print(strG);
                            printWriter.print(arrayMap.keyAt(i4));
                            printWriter.println(":");
                            z7 = true;
                        }
                        dumpFilter(printWriter, strG2, f5);
                        if (z3) {
                            if (printWriterPrinter2 == null) {
                                printWriterPrinter2 = new PrintWriterPrinter(printWriter);
                            }
                            f5.intentFilter.dump(printWriterPrinter2, strG2 + "  ");
                        }
                        z5 = true;
                    }
                    i5++;
                    arrayMap = arrayMap;
                }
            } else {
                arrayMap2.clear();
                int i6 = 0;
                while (true) {
                    str5 = str6;
                    if (i6 >= length || (f4 = fArrValueAt[i6]) == null) {
                        break;
                    }
                    if (str4 == null || isPackageForFilter(str4, f4)) {
                        Object objFilterToLabel = filterToLabel(f4);
                        printWriterPrinter = printWriterPrinter2;
                        int iIndexOfKey = arrayMap2.indexOfKey(objFilterToLabel);
                        if (iIndexOfKey < 0) {
                            arrayMap2.put(objFilterToLabel, new MutableInt(1));
                        } else {
                            ((MutableInt) arrayMap2.valueAt(iIndexOfKey)).value++;
                        }
                    } else {
                        printWriterPrinter = printWriterPrinter2;
                    }
                    i6++;
                    str6 = str5;
                    printWriterPrinter2 = printWriterPrinter;
                    z6 = z6;
                }
                z5 = z6;
                PrintWriterPrinter printWriterPrinter3 = printWriterPrinter2;
                str6 = str5;
                int i7 = 0;
                boolean z8 = false;
                while (i7 < arrayMap2.size()) {
                    if (str6 != null) {
                        printWriter.print(str);
                        printWriter.println(str6);
                        str6 = null;
                    }
                    if (!z8) {
                        printWriter.print(strG);
                        printWriter.print(arrayMap.keyAt(i4));
                        printWriter.println(":");
                        z8 = true;
                    }
                    dumpFilterLabel(printWriter, strG2, arrayMap2.keyAt(i7), ((MutableInt) arrayMap2.valueAt(i7)).value);
                    i7++;
                    z5 = true;
                }
                printWriterPrinter2 = printWriterPrinter3;
            }
            z6 = z5;
        }
        return z6;
    }

    public Iterator<F> filterIterator() {
        return new IteratorWrapper(this.mFilters.iterator());
    }

    public void filterResults(List<R> list) {
    }

    public Set<F> filterSet() {
        return Collections.unmodifiableSet(this.mFilters);
    }

    public Object filterToLabel(F f4) {
        return "IntentFilter";
    }

    public ArrayList<F> findFilters(IntentFilter intentFilter) {
        if (intentFilter.countDataSchemes() == 1) {
            return collectFilters(this.mSchemeToFilter.get(intentFilter.getDataScheme(0)), intentFilter);
        }
        if (intentFilter.countDataTypes() != 0 && intentFilter.countActions() == 1) {
            return collectFilters(this.mTypedActionToFilter.get(intentFilter.getAction(0)), intentFilter);
        }
        if (intentFilter.countDataTypes() == 0 && intentFilter.countDataSchemes() == 0 && intentFilter.countActions() == 1) {
            return collectFilters(this.mActionToFilter.get(intentFilter.getAction(0)), intentFilter);
        }
        ArrayList<F> arrayList = null;
        for (F f4 : this.mFilters) {
            if (filterEquals(f4.intentFilter, intentFilter)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(f4);
            }
        }
        return arrayList;
    }

    public boolean isFilterStopped(F f4, int i4) {
        return false;
    }

    public abstract boolean isPackageForFilter(String str, F f4);

    public abstract F[] newArray(int i4);

    /* JADX WARN: Multi-variable type inference failed */
    public R newResult(F f4, int i4, int i5) {
        return f4;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x014d  */
    public List<R> queryIntent(Intent intent, String str, boolean z3, int i4) {
        F[] fArr;
        F[] fArr2;
        F[] fArr3;
        F[] fArr4;
        int iIndexOf;
        F[] fArr5;
        String scheme = intent.getScheme();
        ArrayList arrayList = new ArrayList();
        boolean z4 = (intent.getFlags() & 8) != 0;
        if (z4) {
            Slog.v(TAG, "Resolving type=" + str + " scheme=" + scheme + " defaultOnly=" + z3 + " userId=" + i4 + " of " + intent);
        }
        if (str == null || (iIndexOf = str.indexOf(47)) <= 0) {
            fArr = null;
            fArr2 = null;
            fArr3 = null;
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.equals("*")) {
                if (intent.getAction() != null) {
                    fArr = this.mTypedActionToFilter.get(intent.getAction());
                    if (z4) {
                        Slog.v(TAG, "Typed Action list: " + Arrays.toString(fArr));
                    }
                } else {
                    fArr = null;
                }
                fArr2 = null;
                fArr3 = null;
            } else {
                if (str.length() == iIndexOf + 2 && str.charAt(iIndexOf + 1) == '*') {
                    fArr = this.mBaseTypeToFilter.get(strSubstring);
                    if (z4) {
                        Slog.v(TAG, "First type cut: " + Arrays.toString(fArr));
                    }
                    fArr5 = this.mWildTypeToFilter.get(strSubstring);
                    if (z4) {
                        Slog.v(TAG, "Second type cut: " + Arrays.toString(fArr5));
                    }
                } else {
                    fArr = this.mTypeToFilter.get(str);
                    if (z4) {
                        Slog.v(TAG, "First type cut: " + Arrays.toString(fArr));
                    }
                    fArr5 = this.mWildTypeToFilter.get(strSubstring);
                    if (z4) {
                        Slog.v(TAG, "Second type cut: " + Arrays.toString(fArr5));
                    }
                }
                F[] fArr6 = this.mWildTypeToFilter.get("*");
                if (z4) {
                    Slog.v(TAG, "Third type cut: " + Arrays.toString(fArr6));
                }
                fArr2 = fArr5;
                fArr3 = fArr6;
            }
        }
        if (scheme != null) {
            F[] fArr7 = this.mSchemeToFilter.get(scheme);
            if (z4) {
                Slog.v(TAG, "Scheme list: " + Arrays.toString(fArr7));
            }
            fArr4 = fArr7;
        } else {
            fArr4 = null;
        }
        if (str == null && scheme == null && intent.getAction() != null) {
            fArr = this.mActionToFilter.get(intent.getAction());
            if (z4) {
                Slog.v(TAG, "Action list: " + Arrays.toString(fArr));
            }
        }
        F[] fArr8 = fArr;
        FastImmutableArraySet<String> fastIntentCategories = getFastIntentCategories(intent);
        if (fArr8 != null) {
            buildResolveList(intent, fastIntentCategories, z4, z3, str, scheme, fArr8, arrayList, i4);
        }
        if (fArr2 != null) {
            buildResolveList(intent, fastIntentCategories, z4, z3, str, scheme, fArr2, arrayList, i4);
        }
        if (fArr3 != null) {
            buildResolveList(intent, fastIntentCategories, z4, z3, str, scheme, fArr3, arrayList, i4);
        }
        if (fArr4 != null) {
            buildResolveList(intent, fastIntentCategories, z4, z3, str, scheme, fArr4, arrayList, i4);
        }
        filterResults(arrayList);
        if (z4) {
            Slog.v(r9, "Final result list:");
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                Slog.v(TAG, "  " + arrayList.get(i5));
            }
        }
        return arrayList;
    }

    public List<R> queryIntentFromList(Intent intent, String str, boolean z3, ArrayList<F[]> arrayList, int i4) {
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = (intent.getFlags() & 8) != 0;
        FastImmutableArraySet<String> fastIntentCategories = getFastIntentCategories(intent);
        String scheme = intent.getScheme();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            buildResolveList(intent, fastIntentCategories, z4, z3, str, scheme, arrayList.get(i5), arrayList2, i4);
        }
        filterResults(arrayList2);
        return arrayList2;
    }

    public void removeFilter(F f4) {
        removeFilterInternal(f4);
        this.mFilters.remove(f4);
    }

    public void removeFilterInternal(F f4) {
        int iUnregister_intent_filter = unregister_intent_filter(f4, f4.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int iUnregister_mime_types = unregister_mime_types(f4, "      Type: ");
        if (iUnregister_intent_filter == 0 && iUnregister_mime_types == 0) {
            unregister_intent_filter(f4, f4.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (iUnregister_mime_types != 0) {
            unregister_intent_filter(f4, f4.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }

    public void sortResults(List<R> list) {
        Collections.sort(list, mResolvePrioritySorter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addFilter(ArrayMap<String, F[]> arrayMap, String str, F f4) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr == null) {
            BPackage.IntentInfo[] intentInfoArrNewArray = newArray(2);
            arrayMap.put(str, intentInfoArrNewArray);
            intentInfoArrNewArray[0] = f4;
            return;
        }
        int length = intentInfoArr.length;
        int i4 = length;
        while (i4 > 0 && intentInfoArr[i4 - 1] == null) {
            i4--;
        }
        if (i4 < length) {
            intentInfoArr[i4] = f4;
            return;
        }
        BPackage.IntentInfo[] intentInfoArrNewArray2 = newArray((length * 3) / 2);
        System.arraycopy(intentInfoArr, 0, intentInfoArrNewArray2, 0, length);
        intentInfoArrNewArray2[length] = f4;
        arrayMap.put(str, intentInfoArrNewArray2);
    }
}
