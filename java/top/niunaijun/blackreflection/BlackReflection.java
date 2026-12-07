package top.niunaijun.blackreflection;

import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import top.niunaijun.blackreflection.annotation.BClass;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BConstructor;
import top.niunaijun.blackreflection.annotation.BConstructorNotProcess;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BParamClass;
import top.niunaijun.blackreflection.annotation.BParamClassName;
import top.niunaijun.blackreflection.utils.Reflector;

/* JADX INFO: loaded from: classes.dex */
public class BlackReflection {
    public static boolean CACHE = false;
    public static boolean DEBUG = false;
    private static final Map<Class<?>, Object> sProxyCache = new HashMap();
    private static final Map<Class<?>, Object> sProxyWithExceptionCache = new HashMap();
    private static final WeakHashMap<Object, Map<Class<?>, Object>> sCallerProxyCache = new WeakHashMap<>();

    public static <T> T create(Class<T> cls, Object obj, final boolean z3) {
        try {
            T t3 = (T) getProxy(cls, obj, z3);
            if (t3 != null) {
                return t3;
            }
            final WeakReference weakReference = obj == null ? null : new WeakReference(obj);
            final Class<?> classNameByBlackClass = getClassNameByBlackClass(cls);
            T t4 = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: top.niunaijun.blackreflection.BlackReflection.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj2, Method method, Object[] objArr) {
                    String name = method.getName();
                    Class<?> returnType = method.getReturnType();
                    try {
                        WeakReference weakReference2 = weakReference;
                        boolean z4 = weakReference2 == null;
                        Object obj3 = z4 ? null : weakReference2.get();
                        BField bField = (BField) method.getAnnotation(BField.class);
                        BFieldNotProcess bFieldNotProcess = (BFieldNotProcess) method.getAnnotation(BFieldNotProcess.class);
                        if (bField == null && bFieldNotProcess == null) {
                            if (((BFieldSetNotProcess) method.getAnnotation(BFieldSetNotProcess.class)) != null) {
                                Reflector reflectorField = Reflector.on((Class<?>) classNameByBlackClass).field(name.substring(5));
                                if (z4) {
                                    reflectorField.set(objArr[0]);
                                } else {
                                    if (obj3 == null) {
                                        return 0;
                                    }
                                    reflectorField.set(obj3, objArr[0]);
                                }
                                return 0;
                            }
                            if (((BFieldCheckNotProcess) method.getAnnotation(BFieldCheckNotProcess.class)) != null) {
                                try {
                                    return Reflector.on((Class<?>) classNameByBlackClass).field(name.substring(7)).getField();
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }
                            Class<?>[] paramClass = BlackReflection.getParamClass(method);
                            if (((BMethodCheckNotProcess) method.getAnnotation(BMethodCheckNotProcess.class)) != null) {
                                try {
                                    return Reflector.on((Class<?>) classNameByBlackClass).method(name.substring(7), paramClass).getMethod();
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                            BConstructor bConstructor = (BConstructor) method.getAnnotation(BConstructor.class);
                            BConstructorNotProcess bConstructorNotProcess = (BConstructorNotProcess) method.getAnnotation(BConstructorNotProcess.class);
                            if (bConstructor == null && bConstructorNotProcess == null) {
                                Reflector reflectorMethod = Reflector.on((Class<?>) classNameByBlackClass).method(name, paramClass);
                                if (z4) {
                                    return reflectorMethod.call(objArr);
                                }
                                return obj3 == null ? BlackReflection.generateNullValue(returnType) : reflectorMethod.callByCaller(obj3, objArr);
                            }
                            return Reflector.on((Class<?>) classNameByBlackClass).constructor(paramClass).newInstance(objArr);
                        }
                        Reflector reflectorField2 = Reflector.on((Class<?>) classNameByBlackClass).field(name);
                        if (z4) {
                            return reflectorField2.get();
                        }
                        return obj3 == null ? BlackReflection.generateNullValue(returnType) : reflectorField2.get(obj3);
                    } catch (Throwable th) {
                        if (BlackReflection.DEBUG) {
                            if (th.getCause() != null) {
                                th.getCause().printStackTrace();
                            } else {
                                th.printStackTrace();
                            }
                        }
                        if (th instanceof BlackNullPointerException) {
                            throw new NullPointerException(th.getMessage());
                        }
                        if (z3) {
                            throw th;
                        }
                        return BlackReflection.generateNullValue(returnType);
                    }
                }
            });
            if (obj == null) {
                if (z3) {
                    sProxyWithExceptionCache.put((Class<?>) cls, t4);
                } else {
                    sProxyCache.put((Class<?>) cls, t4);
                }
            }
            return t4;
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object generateNullValue(Class<?> cls) {
        if (cls == Void.TYPE) {
            return 0;
        }
        if (cls.isPrimitive()) {
            throw new BlackNullPointerException("value is null!");
        }
        return null;
    }

    private static Class<?> getClassNameByBlackClass(Class<?> cls) {
        BClass bClass = (BClass) cls.getAnnotation(BClass.class);
        BClassName bClassName = (BClassName) cls.getAnnotation(BClassName.class);
        BClassNameNotProcess bClassNameNotProcess = (BClassNameNotProcess) cls.getAnnotation(BClassNameNotProcess.class);
        if (bClass == null && bClassName == null && bClassNameNotProcess == null) {
            throw new RuntimeException("Not found @BlackClass or @BlackStrClass");
        }
        if (bClass != null) {
            return bClass.value();
        }
        return bClassName != null ? Class.forName(bClassName.value()) : Class.forName(bClassNameNotProcess.value());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Class<?>[] getParamClass(Method method) {
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] clsArr = new Class[parameterTypes.length];
        for (int i4 = 0; i4 < parameterTypes.length; i4++) {
            Annotation[] annotationArr = parameterAnnotations[i4];
            int length = annotationArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    clsArr[i4] = parameterTypes[i4];
                    break;
                }
                Annotation annotation = annotationArr[i5];
                if (annotation instanceof BParamClassName) {
                    clsArr[i4] = Class.forName(((BParamClassName) annotation).value());
                    break;
                }
                if (annotation instanceof BParamClass) {
                    clsArr[i4] = ((BParamClass) annotation).value();
                    break;
                }
                i5++;
            }
        }
        return clsArr;
    }

    private static <T> T getProxy(Class<T> cls, Object obj, boolean z3) {
        if (obj != null) {
            return null;
        }
        try {
            T t3 = z3 ? (T) sProxyWithExceptionCache.get(cls) : (T) sProxyCache.get(cls);
            if (t3 != null) {
                return t3;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
