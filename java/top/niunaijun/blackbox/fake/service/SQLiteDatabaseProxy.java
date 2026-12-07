package top.niunaijun.blackbox.fake.service;

import android.database.sqlite.SQLiteException;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class SQLiteDatabaseProxy extends ClassInvocationStub {
    public static final String TAG = "SQLiteDatabaseProxy";

    @ProxyMethod("execSQL")
    public static class ExecSQL extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String str = (String) objArr[0];
                if (str == null || !str.contains("DurableJob")) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: execSQL called with DurableJob table, ignoring");
                return null;
            } catch (SQLiteException e4) {
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: execSQL failed, ignoring", e4);
                return null;
            } catch (Exception e5) {
                Slog.e(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: execSQL error", e5);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("query")
    public static class Query extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String str = (String) objArr[0];
                if (str == null || !str.equals("DurableJob")) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: query called on DurableJob table, returning empty cursor");
                return null;
            } catch (SQLiteException e4) {
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: query failed, returning null", e4);
                return null;
            } catch (Exception e5) {
                Slog.e(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: query error", e5);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("rawQuery")
    public static class RawQuery extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String str = (String) objArr[0];
                if (str == null || !str.contains("DurableJob")) {
                    return method.invoke(obj, objArr);
                }
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: rawQuery called with DurableJob table, returning empty cursor");
                return null;
            } catch (SQLiteException e4) {
                Slog.w(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: rawQuery failed, returning null", e4);
                return null;
            } catch (Exception e5) {
                Slog.e(SQLiteDatabaseProxy.TAG, "SQLiteDatabase: rawQuery error", e5);
                return method.invoke(obj, objArr);
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
