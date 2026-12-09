package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gr4 implements yl2, Serializable {
    public zf1 o;
    public volatile Object p;
    public final Object q;

    public gr4(zf1 zf1Var) {
        zf1Var.getClass();
        this.o = zf1Var;
        this.p = c53.A;
        this.q = this;
    }

    public final boolean a() {
        return this.p != c53.A;
    }

    @Override // defpackage.yl2
    public final Object getValue() {
        Object obj;
        Object obj2 = this.p;
        c53 c53Var = c53.A;
        if (obj2 != c53Var) {
            return obj2;
        }
        synchronized (this.q) {
            obj = this.p;
            if (obj == c53Var) {
                zf1 zf1Var = this.o;
                zf1Var.getClass();
                obj = zf1Var.a();
                this.p = obj;
                this.o = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
