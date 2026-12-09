package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface na0 {
    default Object a(Class cls) {
        return g(jx3.a(cls));
    }

    zw3 b(jx3 jx3Var);

    default Set c(jx3 jx3Var) {
        return (Set) b(jx3Var).get();
    }

    default zw3 d(Class cls) {
        return f(jx3.a(cls));
    }

    ii3 e(jx3 jx3Var);

    zw3 f(jx3 jx3Var);

    default Object g(jx3 jx3Var) {
        zw3 f = f(jx3Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }
}
