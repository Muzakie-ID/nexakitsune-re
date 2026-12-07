package top.niunaijun.blackbox.utils;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4582a;

    public /* synthetic */ g(int i4) {
        this.f4582a = i4;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.f4582a) {
            case 0:
                return SystemHookManager.lambda$hookConfigurationController$1(obj, method, objArr);
            default:
                return SystemHookManager.lambda$hookClientTransactionListenerController$0(obj, method, objArr);
        }
    }
}
