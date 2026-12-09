package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq4 implements bq4, Serializable {
    public final transient Object o = new Object();
    public final bq4 p;
    public volatile transient boolean q;
    public transient Object r;

    public cq4(bq4 bq4Var) {
        bq4Var.getClass();
        this.p = bq4Var;
    }

    @Override // defpackage.bq4
    public final Object get() {
        if (!this.q) {
            synchronized (this.o) {
                try {
                    if (!this.q) {
                        Object obj = this.p.get();
                        this.r = obj;
                        this.q = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.r;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.q) {
            obj = "<supplier that returned " + this.r + ">";
        } else {
            obj = this.p;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
