package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class st6 {
    public static final StackTraceElement a(ax axVar) {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        jp0 jp0Var = (jp0) axVar.getClass().getAnnotation(jp0.class);
        String str2 = null;
        if (jp0Var == null || jp0Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = axVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(axVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? jp0Var.l()[i] : -1;
        ki0 ki0Var = c46.b;
        ki0 ki0Var2 = c46.a;
        if (ki0Var == null) {
            try {
                ki0 ki0Var3 = new ki0(Class.class.getDeclaredMethod("getModule", null), axVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), axVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), (byte) 14);
                c46.b = ki0Var3;
                ki0Var = ki0Var3;
            } catch (Exception unused2) {
                c46.b = ki0Var2;
                ki0Var = ki0Var2;
            }
        }
        if (ki0Var != ki0Var2 && (method = (Method) ki0Var.p) != null && (invoke = method.invoke(axVar.getClass(), null)) != null && (method2 = (Method) ki0Var.q) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = (Method) ki0Var.r;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = jp0Var.c();
        } else {
            str = str2 + '/' + jp0Var.c();
        }
        return new StackTraceElement(str, jp0Var.m(), jp0Var.f(), i2);
    }
}
