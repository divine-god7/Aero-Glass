package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rw3 {
    public static final rw3 c = new rw3();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final n13 a = new n13((byte) 0);

    public final z64 a(Class cls) {
        z51 z51Var;
        z64 w;
        Class cls2;
        k92.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        z64 z64Var = (z64) concurrentHashMap.get(cls);
        if (z64Var != null) {
            return z64Var;
        }
        Class cls3 = c74.a;
        if (!uh1.class.isAssignableFrom(cls) && (cls2 = c74.a) != null && !cls2.isAssignableFrom(cls)) {
            kp.q("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        vx3 a = ((m13) this.a.o).a(cls);
        if ((a.d & 2) == 2) {
            if (uh1.class.isAssignableFrom(cls)) {
                w = h43.j(c74.c, a61.a, a.a);
            } else {
                x45 x45Var = c74.b;
                z51 z51Var2 = a61.b;
                if (z51Var2 == null) {
                    kp.w("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = h43.j(x45Var, z51Var2, a.a);
            }
        } else if (uh1.class.isAssignableFrom(cls)) {
            w = g43.w(a, na3.b, zs2.b, c74.c, ru3.D(a.a()) != 1 ? a61.a : null, a23.b);
        } else {
            ma3 ma3Var = na3.a;
            ys2 ys2Var = zs2.a;
            x45 x45Var2 = c74.b;
            if (ru3.D(a.a()) != 1) {
                z51 z51Var3 = a61.b;
                if (z51Var3 == null) {
                    kp.w("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                z51Var = z51Var3;
            } else {
                z51Var = null;
            }
            w = g43.w(a, ma3Var, ys2Var, x45Var2, z51Var, a23.a);
        }
        z64 z64Var2 = (z64) concurrentHashMap.putIfAbsent(cls, w);
        return z64Var2 != null ? z64Var2 : w;
    }
}
