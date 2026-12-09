package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d55 implements yl2, Serializable {
    public zf1 o;
    public Object p;

    @Override // defpackage.yl2
    public final Object getValue() {
        Object obj = this.p;
        if (obj != c53.A) {
            return obj;
        }
        zf1 zf1Var = this.o;
        zf1Var.getClass();
        Object a = zf1Var.a();
        this.p = a;
        this.o = null;
        return a;
    }

    public final String toString() {
        return this.p != c53.A ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
