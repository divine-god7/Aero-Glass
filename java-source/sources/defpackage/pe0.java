package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class pe0 extends ax {
    public final rh0 p;
    public transient ne0 q;

    public pe0(ne0 ne0Var) {
        this(ne0Var, ne0Var != null ? ne0Var.g() : null);
    }

    @Override // defpackage.ne0
    public rh0 g() {
        rh0 rh0Var = this.p;
        rh0Var.getClass();
        return rh0Var;
    }

    @Override // defpackage.ax
    public void u() {
        Unsafe unsafe;
        long j;
        ne0 ne0Var = this.q;
        if (ne0Var != null && ne0Var != this) {
            ph0 q = g().q(za6.p);
            q.getClass();
            qw0 qw0Var = (qw0) ne0Var;
            do {
                unsafe = cq.a;
                j = qw0.v;
            } while (unsafe.getObjectVolatile(qw0Var, j) == e44.b);
            Object objectVolatile = unsafe.getObjectVolatile(qw0Var, j);
            x30 x30Var = objectVolatile instanceof x30 ? (x30) objectVolatile : null;
            if (x30Var != null) {
                x30Var.q();
            }
        }
        this.q = s90.p;
    }

    public pe0(ne0 ne0Var, rh0 rh0Var) {
        super(ne0Var);
        this.p = rh0Var;
    }
}
