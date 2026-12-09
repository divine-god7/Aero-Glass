package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r54 implements yl2, Serializable {
    public static final AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(r54.class, Object.class, "p");
    public volatile zf1 o;
    public volatile Object p;

    @Override // defpackage.yl2
    public final Object getValue() {
        Object obj = this.p;
        if (obj != c53.A) {
            return obj;
        }
        zf1 zf1Var = this.o;
        if (zf1Var != null) {
            Object a = zf1Var.a();
            if (yk2.s(this, a)) {
                this.o = null;
                return a;
            }
        }
        return this.p;
    }

    public final String toString() {
        return this.p != c53.A ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
