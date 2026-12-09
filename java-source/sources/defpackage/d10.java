package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d10 implements c95 {
    public Object o = k10.p;
    public x30 p;
    public final /* synthetic */ i10 q;

    public d10(i10 i10Var) {
        this.q = i10Var;
    }

    @Override // defpackage.c95
    public final void a(u94 u94Var, int i) {
        x30 x30Var = this.p;
        if (x30Var != null) {
            x30Var.a(u94Var, i);
        }
    }

    public final Object b(pe0 pe0Var) {
        i50 i50Var;
        Object obj = this.o;
        boolean z = true;
        if (obj == k10.p || obj == k10.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i10.u;
            i10 i10Var = this.q;
            i50 i50Var2 = (i50) atomicReferenceFieldUpdater.get(i10Var);
            while (true) {
                if (i10Var.x()) {
                    this.o = k10.l;
                    Throwable l = i10Var.l();
                    if (l != null) {
                        int i = om4.a;
                        throw l;
                    }
                    z = false;
                } else {
                    long andIncrement = i10.q.getAndIncrement(i10Var);
                    long j = k10.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (i50Var2.s != j2) {
                        i50Var = i10Var.i(j2, i50Var2);
                        if (i50Var == null) {
                            continue;
                        }
                    } else {
                        i50Var = i50Var2;
                    }
                    Object K = i10Var.K(i50Var, i2, andIncrement, null);
                    m04 m04Var = k10.m;
                    if (K == m04Var) {
                        kp.w("unreachable");
                        return null;
                    }
                    m04 m04Var2 = k10.o;
                    if (K == m04Var2) {
                        if (andIncrement < i10Var.r()) {
                            i50Var.a();
                        }
                        i50Var2 = i50Var;
                    } else {
                        if (K == k10.n) {
                            i10 i10Var2 = this.q;
                            x30 I = b33.I(n63.E(pe0Var));
                            try {
                                this.p = I;
                                Object K2 = i10Var2.K(i50Var, i2, andIncrement, this);
                                if (K2 == m04Var) {
                                    a(i50Var, i2);
                                } else {
                                    if (K2 == m04Var2) {
                                        if (andIncrement < i10Var2.r()) {
                                            i50Var.a();
                                        }
                                        i50 i50Var3 = (i50) i10.u.get(i10Var2);
                                        while (true) {
                                            if (i10Var2.x()) {
                                                x30 x30Var = this.p;
                                                x30Var.getClass();
                                                this.p = null;
                                                this.o = k10.l;
                                                Throwable l2 = i10Var.l();
                                                if (l2 == null) {
                                                    x30Var.h(Boolean.FALSE);
                                                } else {
                                                    x30Var.h(new k24(l2));
                                                }
                                            } else {
                                                long andIncrement2 = i10.q.getAndIncrement(i10Var2);
                                                long j3 = k10.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (i50Var3.s != j4) {
                                                    i50 i4 = i10Var2.i(j4, i50Var3);
                                                    if (i4 != null) {
                                                        i50Var3 = i4;
                                                    }
                                                }
                                                Object K3 = i10Var2.K(i50Var3, i3, andIncrement2, this);
                                                if (K3 == k10.m) {
                                                    a(i50Var3, i3);
                                                    break;
                                                }
                                                if (K3 == k10.o) {
                                                    if (andIncrement2 < i10Var2.r()) {
                                                        i50Var3.a();
                                                    }
                                                } else {
                                                    if (K3 == k10.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    i50Var3.a();
                                                    this.o = K3;
                                                    this.p = null;
                                                }
                                            }
                                        }
                                    } else {
                                        i50Var.a();
                                        this.o = K2;
                                        this.p = null;
                                    }
                                    I.i(Boolean.TRUE, null);
                                }
                                return I.t();
                            } catch (Throwable th) {
                                I.B();
                                throw th;
                            }
                        }
                        i50Var.a();
                        this.o = K;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object c() {
        Object obj = this.o;
        m04 m04Var = k10.p;
        if (obj == m04Var) {
            kp.w("`hasNext()` has not been invoked");
            return null;
        }
        this.o = m04Var;
        if (obj != k10.l) {
            return obj;
        }
        Throwable o = this.q.o();
        int i = om4.a;
        throw o;
    }
}
