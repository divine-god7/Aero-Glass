package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class c85 {
    public final d85 a = new d85();

    public final void T(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        d85 d85Var = this.a;
        if (d85Var.d) {
            d85.a(autoCloseable);
            return;
        }
        synchronized (d85Var.a) {
            autoCloseable2 = (AutoCloseable) d85Var.b.put(str, autoCloseable);
        }
        d85.a(autoCloseable2);
    }

    public final void U() {
        d85 d85Var = this.a;
        if (!d85Var.d) {
            d85Var.d = true;
            synchronized (d85Var.a) {
                try {
                    Iterator it = d85Var.b.values().iterator();
                    while (it.hasNext()) {
                        d85.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = d85Var.c.iterator();
                    while (it2.hasNext()) {
                        d85.a((AutoCloseable) it2.next());
                    }
                    d85Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        W();
    }

    public final AutoCloseable V(String str) {
        AutoCloseable autoCloseable;
        d85 d85Var = this.a;
        synchronized (d85Var.a) {
            autoCloseable = (AutoCloseable) d85Var.b.get(str);
        }
        return autoCloseable;
    }

    public void W() {
    }
}
