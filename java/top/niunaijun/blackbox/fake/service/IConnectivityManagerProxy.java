package top.niunaijun.blackbox.fake.service;

import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.lifecycle.x;
import black.android.net.BRIConnectivityManagerStub;
import black.android.os.BRServiceManager;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import k0.l2;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.fake.hook.ScanClass;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({VpnCommonProxy.class})
public class IConnectivityManagerProxy extends BinderInvocationStub {
    public static final String TAG = "IConnectivityManagerProxy";

    @ProxyMethod("addDefaultNetworkActiveListener")
    public static class AddDefaultNetworkActiveListener extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting addDefaultNetworkActiveListener for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Default network active listener added successfully");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Default network active listener failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    @ProxyMethod("getActiveNetwork")
    public static class GetActiveNetwork extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Network network;
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                try {
                    try {
                        network = (Network) Network.class.getConstructor(Integer.TYPE).newInstance(1);
                    } catch (Exception unused) {
                        Slog.w(IConnectivityManagerProxy.TAG, "Could not create Network object, falling back to original method");
                        return method.invoke(obj, objArr);
                    }
                } catch (Exception unused2) {
                    Constructor declaredConstructor = Network.class.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    network = (Network) declaredConstructor.newInstance(new Object[0]);
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Created mock Network object for sandboxed app (fallback)");
                return network;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error creating Network object: "), IConnectivityManagerProxy.TAG);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getActiveNetworkInfo")
    public static class GetActiveNetworkInfo extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    try {
                        Method method2 = objInvoke.getClass().getMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                        method2.setAccessible(true);
                        method2.invoke(objInvoke, NetworkInfo.DetailedState.CONNECTED, null, null);
                    } catch (Exception unused) {
                    }
                    return objInvoke;
                }
            } catch (Exception unused2) {
            }
            Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for getActiveNetworkInfo");
            return IConnectivityManagerProxy.c();
        }
    }

    @ProxyMethod("getActiveNetworkInfoForUid")
    public static class GetActiveNetworkInfoForUid extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for UID: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getActiveNetworkInfoForUid for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for UID");
                    return createBasicNetworkInfo();
                }
                try {
                    Method method2 = objInvoke.getClass().getMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                    method2.setAccessible(true);
                    method2.invoke(objInvoke, NetworkInfo.DetailedState.CONNECTED, null, null);
                } catch (Exception unused) {
                }
                return objInvoke;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getActiveNetworkInfoForUid, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getAllNetworkInfo")
    public static class GetAllNetworkInfo extends MethodHook {
        private Object createNetworkInfoArray() {
            try {
                return IConnectivityManagerProxy.createNetworkInfoArray();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo array: "), IConnectivityManagerProxy.TAG);
                return new Object[0];
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo array for getAllNetworkInfo");
                return createNetworkInfoArray();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getAllNetworkInfo, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createNetworkInfoArray();
            }
        }
    }

    @ProxyMethod("getAllNetworks")
    public static class GetAllNetworks extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Method method2;
            Object objInvoke;
            try {
                Object objInvoke2 = method.invoke(obj, objArr);
                if (objInvoke2 != null && Array.getLength(objInvoke2) > 0) {
                    return objInvoke2;
                }
            } catch (Exception unused) {
            }
            Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback Network[] for getAllNetworks");
            try {
                try {
                    method2 = obj.getClass().getMethod("getActiveNetwork", new Class[0]);
                } catch (NoSuchMethodException unused2) {
                    Method[] methods = obj.getClass().getMethods();
                    int length = methods.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            method2 = null;
                            break;
                        }
                        Method method3 = methods[i4];
                        if (method3.getName().equals("getActiveNetwork")) {
                            method2 = method3;
                            break;
                        }
                        i4++;
                    }
                }
                if (method2 != null && (objInvoke = method2.invoke(obj, new Object[0])) != null) {
                    Object objNewInstance = Array.newInstance(objInvoke.getClass(), 1);
                    Array.set(objNewInstance, 0, objInvoke);
                    Slog.d(IConnectivityManagerProxy.TAG, "Refilled getAllNetworks with Active Network: " + objInvoke);
                    return objNewInstance;
                }
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Failed to use Active Network for fallback: "), IConnectivityManagerProxy.TAG);
            }
            try {
                Class<?> cls = Class.forName("android.net.Network");
                Object objNewInstance2 = Array.newInstance(cls, 1);
                Array.set(objNewInstance2, 0, cls.getConstructor(Integer.TYPE).newInstance(1));
                return objNewInstance2;
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Failed to create fallback Network[]: "), IConnectivityManagerProxy.TAG);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getDnsServers")
    public static class GetDnsServers extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(InetAddress.getByName("8.8.8.8"));
                arrayList.add(InetAddress.getByName("8.8.4.4"));
                Slog.d(IConnectivityManagerProxy.TAG, "Returning system DNS servers for sandboxed app");
                return arrayList;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error creating DNS servers list: "), IConnectivityManagerProxy.TAG);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getLinkProperties")
    public static class GetLinkProperties extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Object objCreateLinkProperties = IConnectivityManagerProxy.createLinkProperties();
                if (objCreateLinkProperties != null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "Created LinkProperties with DNS configuration for sandboxed app (fallback)");
                    return objCreateLinkProperties;
                }
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error creating LinkProperties: "), IConnectivityManagerProxy.TAG);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkCapabilities")
    public static class GetNetworkCapabilities extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    try {
                        Method method2 = objInvoke.getClass().getMethod("addCapability", Integer.TYPE);
                        method2.setAccessible(true);
                        method2.invoke(objInvoke, 12);
                        method2.invoke(objInvoke, 16);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    return objInvoke;
                }
                Object objCreateNetworkCapabilities = IConnectivityManagerProxy.createNetworkCapabilities();
                if (objCreateNetworkCapabilities != null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "Created enhanced NetworkCapabilities for sandboxed app (fallback)");
                    return objCreateNetworkCapabilities;
                }
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error creating NetworkCapabilities: "), IConnectivityManagerProxy.TAG);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkForType")
    public static class GetNetworkForType extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Network network;
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkForType for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                try {
                    try {
                        try {
                            network = (Network) Network.class.getConstructor(Integer.TYPE).newInstance(1);
                        } catch (Exception unused) {
                            Constructor declaredConstructor = Network.class.getDeclaredConstructor(new Class[0]);
                            declaredConstructor.setAccessible(true);
                            network = (Network) declaredConstructor.newInstance(new Object[0]);
                        }
                        Slog.d(IConnectivityManagerProxy.TAG, "Created fallback Network for type");
                        return network;
                    } catch (Exception unused2) {
                        Slog.w(IConnectivityManagerProxy.TAG, "Could not create Network object, returning null");
                        return null;
                    }
                } catch (Exception e4) {
                    Slog.w(IConnectivityManagerProxy.TAG, "Failed to create fallback Network: " + e4.getMessage());
                    return null;
                }
            } catch (Exception e5) {
                x.p(e5, new StringBuilder("Error in getNetworkForType: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfo extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for getNetworkInfo");
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Error in getNetworkInfo, creating fallback: " + e4.getMessage());
                return IConnectivityManagerProxy.c();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithInt extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for int: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with int parameter for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for int parameter");
                    return createBasicNetworkInfo();
                }
                try {
                    Method method2 = objInvoke.getClass().getMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                    method2.setAccessible(true);
                    method2.invoke(objInvoke, NetworkInfo.DetailedState.CONNECTED, null, null);
                } catch (Exception unused) {
                }
                return objInvoke;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with int, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithNetwork extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for Network: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with Network parameter for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for Network parameter");
                    return createBasicNetworkInfo();
                }
                try {
                    Method method2 = objInvoke.getClass().getMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                    method2.setAccessible(true);
                    method2.invoke(objInvoke, NetworkInfo.DetailedState.CONNECTED, null, null);
                } catch (Exception unused) {
                }
                return objInvoke;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with Network, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString10 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (10): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (10) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (10)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (10), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString11 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (11): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (11) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (11)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (11), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString12 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (12): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (12) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (12)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (12), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString13 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (13): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (13) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (13)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (13), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString14 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (14): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (14) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (14)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (14), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString15 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (15): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (15) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (15)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (15), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString16 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (16): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (16) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (16)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (16), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString17 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (17): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (17) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (17)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (17), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString18 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (18): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (18) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (18)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (18), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString19 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (19): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (19) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (19)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (19), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString2 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (2): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (2) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (2)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (2), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString3 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (3): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (3) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (3)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (3), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString4 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (4): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (4) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (4)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (4), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString5 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (5): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (5) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (5)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (5), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString6 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (6): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (6) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (6)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (6), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString7 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (7): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (7) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (7)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (7), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString8 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (8): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (8) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (8)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (8), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString9 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.c();
            } catch (Exception e4) {
                x.l(e4, new StringBuilder("Failed to create fallback NetworkInfo for String (9): "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting getNetworkInfo with String parameter (9) for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "Creating fallback NetworkInfo for String parameter (9)");
                return createBasicNetworkInfo();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in getNetworkInfo with String (9), creating fallback: "), IConnectivityManagerProxy.TAG);
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getPrivateDnsServerName")
    public static class GetPrivateDnsServerName extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Disabling private DNS for sandboxed app");
            return null;
        }
    }

    @ProxyMethod("isActiveNetworkMetered")
    public static class IsActiveNetworkMetered extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting isActiveNetworkMetered for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                Slog.d(IConnectivityManagerProxy.TAG, "isActiveNetworkMetered failed, returning false for full access");
                return Boolean.FALSE;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in isActiveNetworkMetered, returning false: "), IConnectivityManagerProxy.TAG);
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("isNetworkValidated")
    public static class IsNetworkValidated extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Network validation enabled for sandboxed app");
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("isPrivateDnsActive")
    public static class IsPrivateDnsActive extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Private DNS disabled for sandboxed app");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("registerDefaultNetworkCallback")
    public static class RegisterDefaultNetworkCallback extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting registerDefaultNetworkCallback for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Default network callback registration successful");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Default network callback registration failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    @ProxyMethod("registerNetworkCallback")
    public static class RegisterNetworkCallback extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting registerNetworkCallback for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Network callback registration successful");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Network callback registration failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    @ProxyMethod("registerNetworkCallback")
    public static class RegisterNetworkCallbackWithRequest extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting registerNetworkCallback with NetworkRequest for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Network callback registration with request successful");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Network callback registration with request failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    @ProxyMethod("removeDefaultNetworkActiveListener")
    public static class RemoveDefaultNetworkActiveListener extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting removeDefaultNetworkActiveListener for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Default network active listener removed successfully");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Default network active listener removal failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    @ProxyMethod("requestNetwork")
    public static class RequestNetwork extends MethodHook {
        private Object createMockNetworkRequestResult() {
            try {
                Class.forName("android.net.NetworkRequest");
                Slog.d(IConnectivityManagerProxy.TAG, "Created fallback NetworkRequest for internet access");
                return null;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Could not create NetworkRequest fallback: "), IConnectivityManagerProxy.TAG);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting requestNetwork call for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    Slog.d(IConnectivityManagerProxy.TAG, "requestNetwork succeeded via original method");
                    return objInvoke;
                }
                Slog.w(IConnectivityManagerProxy.TAG, "requestNetwork failed, creating fallback result");
                return createMockNetworkRequestResult();
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Error in requestNetwork, creating fallback: "), IConnectivityManagerProxy.TAG);
                return createMockNetworkRequestResult();
            }
        }
    }

    @ProxyMethod("unregisterNetworkCallback")
    public static class UnregisterNetworkCallback extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IConnectivityManagerProxy.TAG, "Intercepting unregisterNetworkCallback for internet access");
            try {
                Object objInvoke = method.invoke(obj, objArr);
                Slog.d(IConnectivityManagerProxy.TAG, "Network callback unregistration successful");
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(IConnectivityManagerProxy.TAG, "Network callback unregistration failed: " + e4.getMessage());
                return 0;
            }
        }
    }

    public IConnectivityManagerProxy() {
        super(BRServiceManager.get().getService("connectivity"));
    }

    public static /* bridge */ /* synthetic */ Object c() {
        return createNetworkInfo(1, 0, "WIFI", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createLinkProperties() {
        try {
            Constructor<?> declaredConstructor = Class.forName("android.net.LinkProperties").getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.add(InetAddress.getByName("8.8.8.8"));
                arrayList.add(InetAddress.getByName("8.8.4.4"));
                objNewInstance.getClass().getMethod("setDnsServers", List.class).invoke(objNewInstance, arrayList);
            } catch (Exception e4) {
                Slog.w(TAG, "Could not set DNS servers: " + e4.getMessage());
            }
            return objNewInstance;
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Failed to create LinkProperties via reflection: "), TAG);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createNetworkCapabilities() {
        try {
            Constructor<?> declaredConstructor = Class.forName("android.net.NetworkCapabilities").getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            try {
                Method method = objNewInstance.getClass().getMethod("addTransportType", Integer.TYPE);
                method.invoke(objNewInstance, 1);
                method.invoke(objNewInstance, 0);
            } catch (Exception e4) {
                Slog.w(TAG, "Could not add transport types: " + e4.getMessage());
            }
            try {
                Method method2 = objNewInstance.getClass().getMethod("addCapability", Integer.TYPE);
                method2.invoke(objNewInstance, 12);
                method2.invoke(objNewInstance, 16);
                method2.invoke(objNewInstance, 14);
                method2.invoke(objNewInstance, 13);
                method2.invoke(objNewInstance, 15);
                method2.invoke(objNewInstance, 20);
            } catch (Exception e5) {
                Slog.w(TAG, "Could not add capabilities: " + e5.getMessage());
            }
            return objNewInstance;
        } catch (Exception e6) {
            x.p(e6, new StringBuilder("Failed to create NetworkCapabilities via reflection: "), TAG);
            return null;
        }
    }

    private static Object createNetworkInfo(int i4, int i5, String str, String str2) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                NetworkInfo networkInfoC = l2.c(i4, i5, str, str2);
                networkInfoC.setDetailedState(NetworkInfo.DetailedState.CONNECTED, null, null);
                return networkInfoC;
            }
            try {
                Class<?> cls = Class.forName("android.net.NetworkInfo");
                Class<?> cls2 = Integer.TYPE;
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(cls2, cls2, String.class, String.class);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(Integer.valueOf(i4), Integer.valueOf(i5), str, str2);
                cls.getDeclaredMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class).invoke(objNewInstance, NetworkInfo.DetailedState.CONNECTED, null, null);
                return objNewInstance;
            } catch (Exception e4) {
                Slog.w(TAG, "Failed to create NetworkInfo via reflection: " + e4.getMessage());
                return null;
            }
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Failed to create NetworkInfo: "), TAG);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createNetworkInfoArray() {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                NetworkInfo networkInfoB = l2.b();
                NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.CONNECTED;
                networkInfoB.setDetailedState(detailedState, null, null);
                NetworkInfo networkInfoI = l2.i();
                networkInfoI.setDetailedState(detailedState, null, null);
                return new NetworkInfo[]{networkInfoB, networkInfoI};
            }
            try {
                Class<?> cls = Class.forName("android.net.NetworkInfo");
                Class<?> cls2 = Integer.TYPE;
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(cls2, cls2, String.class, String.class);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(1, 0, "WIFI", "");
                Method declaredMethod = cls.getDeclaredMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                NetworkInfo.DetailedState detailedState2 = NetworkInfo.DetailedState.CONNECTED;
                declaredMethod.invoke(objNewInstance, detailedState2, null, null);
                Object objNewInstance2 = declaredConstructor.newInstance(0, 0, "MOBILE", "");
                declaredMethod.invoke(objNewInstance2, detailedState2, null, null);
                Object[] objArr = (Object[]) Array.newInstance(cls, 2);
                Array.set(objArr, 0, objNewInstance);
                Array.set(objArr, 1, objNewInstance2);
                return objArr;
            } catch (Exception e4) {
                Slog.w(TAG, "Failed to create NetworkInfo array via reflection: " + e4.getMessage());
                return new Object[0];
            }
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Failed to create fallback NetworkInfo array: "), TAG);
            return new Object[0];
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRIConnectivityManagerStub.get().asInterface(BRServiceManager.get().getService("connectivity"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("connectivity");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
