package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dq4 implements bq4 {
    public final Object o = new Object();
    public volatile bq4 p;
    public Object q;

    public dq4(bq4 bq4Var) {
        bq4Var.getClass();
        this.p = bq4Var;
    }

    @Override // defpackage.bq4
    public final Object get() {
        if (this.p != null) {
            synchronized (this.o) {
                try {
                    if (this.p != null) {
                        Object obj = this.p.get();
                        this.q = obj;
                        this.p = null;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.q;
    }

    public final String toString() {
        Object obj = this.p;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.q + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
