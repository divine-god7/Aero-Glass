package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wr5 {
    public static volatile wr5 a;
    public static final wr5 b;

    static {
        wr5 wr5Var = new wr5();
        Map map = Collections.EMPTY_MAP;
        b = wr5Var;
    }

    public static wr5 a() {
        wr5 wr5Var = a;
        if (wr5Var != null) {
            return wr5Var;
        }
        synchronized (wr5.class) {
            try {
                wr5 wr5Var2 = a;
                if (wr5Var2 != null) {
                    return wr5Var2;
                }
                int i = dr5.a;
                wr5 d = as5.d();
                a = d;
                return d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
