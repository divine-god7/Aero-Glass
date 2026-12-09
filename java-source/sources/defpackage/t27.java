package defpackage;

import java.util.ArrayDeque;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t27 {
    public final Object a = new Object();
    public ArrayDeque b;
    public boolean c;

    public final void a(e17 e17Var) {
        synchronized (this.a) {
            try {
                ArrayDeque arrayDeque = this.b;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.b = arrayDeque;
                }
                arrayDeque.add(e17Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(t67 t67Var) {
        e17 e17Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            e17Var = (e17) this.b.poll();
                            if (e17Var == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    e17Var.a(t67Var);
                }
            }
        }
    }
}
