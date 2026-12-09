package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o60 implements m60 {
    public static final Map b;
    public final Class a;

    static {
        List R = w70.R(zf1.class, bg1.class, pg1.class, qg1.class, rg1.class, sg1.class, tg1.class, ug1.class, vg1.class, wg1.class, ag1.class, cg1.class, dg1.class, eg1.class, fg1.class, gg1.class, hg1.class, ig1.class, jg1.class, kg1.class, mg1.class, ng1.class, og1.class);
        ArrayList arrayList = new ArrayList(w70.s(R, 10));
        int i = 0;
        for (Object obj : R) {
            int i2 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            arrayList.add(new dm3((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = v23.b0(arrayList);
    }

    public o60(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.m60
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String i;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String i2 = ux5.i(cls.getName());
            return i2 == null ? cls.getCanonicalName() : i2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (i = ux5.i(componentType.getName())) != null) {
            str = i.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    public final String c() {
        String J;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String J2 = ux5.J(cls.getName());
                return J2 == null ? cls.getSimpleName() : J2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (J = ux5.J(componentType.getName())) != null) {
                str = J.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return ko4.M(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int z = ko4.z(simpleName, '$', 0, 6);
            return z == -1 ? simpleName : simpleName.substring(z + 1, simpleName.length());
        }
        return ko4.M(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean d(Object obj) {
        Class cls = this.a;
        cls.getClass();
        Map map = b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return o35.Q(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = o35.M(fz3.a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o60) && o35.M(this).equals(o35.M((o60) obj));
    }

    public final int hashCode() {
        return o35.M(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
