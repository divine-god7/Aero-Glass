package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zv3 extends b0 implements v40, ai0, pb4 {
    public final i10 s;

    public zv3(rh0 rh0Var, i10 i10Var) {
        super(rh0Var, true);
        this.s = i10Var;
    }

    @Override // defpackage.fc2
    public final void G(CancellationException cancellationException) {
        this.s.d(cancellationException, true);
        E(cancellationException);
    }

    @Override // defpackage.pb4
    public final Object a(ne0 ne0Var, Object obj) {
        return this.s.a(ne0Var, obj);
    }

    @Override // defpackage.pb4
    public final Object c(Object obj) {
        return this.s.c(obj);
    }

    @Override // defpackage.fc2, defpackage.yb2
    public final void e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new zb2(I(), null, this);
        }
        G(cancellationException);
    }

    @Override // defpackage.v40
    public final d10 iterator() {
        i10 i10Var = this.s;
        i10Var.getClass();
        return new d10(i10Var);
    }

    @Override // defpackage.b0
    public final void j0(Throwable th, boolean z) {
        if (this.s.d(th, false) || z) {
            return;
        }
        b33.J(this.r, th);
    }

    @Override // defpackage.b0
    public final void k0(Object obj) {
        pb4.v(this.s);
    }

    @Override // defpackage.v40
    public final Object m(ne0 ne0Var) {
        return this.s.m(ne0Var);
    }

    public final void m0(vs1 vs1Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i10 i10Var = this.s;
        i10Var.getClass();
        long j = i10.z;
        do {
            unsafe = cq.a;
            if (unsafe.compareAndSwapObject(i10Var, i10.z, (Object) null, vs1Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(i10Var, j) == null);
        while (true) {
            Object objectVolatile = cq.a.getObjectVolatile(i10Var, j);
            m04 m04Var = k10.q;
            if (objectVolatile != m04Var) {
                if (objectVolatile == k10.r) {
                    kp.w("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    kp.l(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            m04 m04Var2 = k10.r;
            do {
                unsafe2 = cq.a;
                if (unsafe2.compareAndSwapObject(i10Var, i10.z, m04Var, m04Var2)) {
                    vs1Var.k(i10Var.l());
                    return;
                }
            } while (unsafe2.getObjectVolatile(i10Var, j) == m04Var);
        }
    }

    @Override // defpackage.v40
    public final f44 n() {
        return this.s.n();
    }

    @Override // defpackage.v40
    public final Object u() {
        return this.s.u();
    }

    @Override // defpackage.v40
    public final Object z(d90 d90Var) {
        i10 i10Var = this.s;
        i10Var.getClass();
        return i10.F(i10Var, d90Var);
    }
}
