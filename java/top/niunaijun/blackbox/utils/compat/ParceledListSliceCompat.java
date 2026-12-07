package top.niunaijun.blackbox.utils.compat;

import black.android.content.pm.BRParceledListSlice;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParceledListSliceCompat {
    public static Object create(List<?> list) {
        Object obj_new = BRParceledListSlice.get()._new(list);
        if (obj_new != null) {
            return obj_new;
        }
        Object obj_new2 = BRParceledListSlice.get()._new();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            BRParceledListSlice.get(obj_new2).append(it.next());
        }
        BRParceledListSlice.get(obj_new2).setLastSlice(true);
        return obj_new2;
    }

    public static boolean isParceledListSlice(Object obj) {
        return obj != null && obj.getClass() == BRParceledListSlice.getRealClass();
    }

    public static boolean isReturnParceledListSlice(Method method) {
        return method != null && method.getReturnType() == BRParceledListSlice.getRealClass();
    }
}
