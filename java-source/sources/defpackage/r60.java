package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r60 {
    public static final r60 c = new r60();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void c(HashMap hashMap, q60 q60Var, qq2 qq2Var, Class cls) {
        qq2 qq2Var2 = (qq2) hashMap.get(q60Var);
        if (qq2Var2 == null || qq2Var == qq2Var2) {
            if (qq2Var2 == null) {
                hashMap.put(q60Var, qq2Var);
            }
        } else {
            String name = q60Var.b.getName();
            String name2 = cls.getName();
            kp.q(yk2.f(ru3.t("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value "), String.valueOf(qq2Var2), ", new value ", String.valueOf(qq2Var)));
        }
    }

    public final p60 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            p60 p60Var = (p60) hashMap2.get(superclass);
            if (p60Var == null) {
                p60Var = a(superclass, null);
            }
            hashMap.putAll(p60Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            p60 p60Var2 = (p60) hashMap2.get(cls2);
            if (p60Var2 == null) {
                p60Var2 = a(cls2, null);
            }
            for (Map.Entry entry : p60Var2.b.entrySet()) {
                c(hashMap, (q60) entry.getKey(), (qq2) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            nd3 nd3Var = (nd3) method.getAnnotation(nd3.class);
            if (nd3Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!br2.class.isAssignableFrom(parameterTypes[0])) {
                        kp.q("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                qq2 value = nd3Var.value();
                if (parameterTypes.length > 1) {
                    if (!qq2.class.isAssignableFrom(parameterTypes[1])) {
                        kp.q("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != qq2.ON_ANY) {
                        kp.q("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    kp.q("cannot have more than 2 params");
                    return null;
                }
                c(hashMap, new q60(i, method), value, cls);
                z = true;
            }
        }
        p60 p60Var3 = new p60(hashMap);
        hashMap2.put(cls, p60Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return p60Var3;
    }

    public final boolean b(Class cls) {
        HashMap hashMap = this.b;
        Boolean bool = (Boolean) hashMap.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method : declaredMethods) {
                if (((nd3) method.getAnnotation(nd3.class)) != null) {
                    a(cls, declaredMethods);
                    return true;
                }
            }
            hashMap.put(cls, Boolean.FALSE);
            return false;
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }
}
