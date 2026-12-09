package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a51 implements tp4, gx3 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();

    public final synchronized void a() {
        jw0 jw0Var = jw0.q;
        y57 y57Var = y57.C;
        synchronized (this) {
            try {
                if (!this.a.containsKey(vn0.class)) {
                    this.a.put(vn0.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.a.get(vn0.class)).put(y57Var, jw0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
