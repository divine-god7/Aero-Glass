package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y51 {
    public static volatile y51 a;
    public static final y51 b;

    static {
        y51 y51Var = new y51();
        Map map = Collections.EMPTY_MAP;
        b = y51Var;
    }

    public static y51 a() {
        y51 y51Var;
        rw3 rw3Var = rw3.c;
        y51 y51Var2 = a;
        if (y51Var2 != null) {
            return y51Var2;
        }
        synchronized (y51.class) {
            try {
                y51Var = a;
                if (y51Var == null) {
                    Class cls = x51.a;
                    y51 y51Var3 = null;
                    if (cls != null) {
                        try {
                            y51Var3 = (y51) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    y51Var = y51Var3 != null ? y51Var3 : b;
                    a = y51Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y51Var;
    }
}
