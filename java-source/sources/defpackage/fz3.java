package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class fz3 {
    public static final gz3 a;

    static {
        gz3 gz3Var = null;
        try {
            gz3Var = (gz3) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (gz3Var == null) {
            gz3Var = new gz3();
        }
        a = gz3Var;
    }

    public static o60 a(Class cls) {
        a.getClass();
        return new o60(cls);
    }
}
