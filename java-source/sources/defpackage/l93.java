package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l93 implements w30, c95 {
    public final x30 o;
    public final /* synthetic */ m93 p;

    public l93(m93 m93Var, x30 x30Var) {
        this.p = m93Var;
        this.o = x30Var;
    }

    @Override // defpackage.w30
    public final void F(Object obj) {
        this.o.F(obj);
    }

    @Override // defpackage.c95
    public final void a(u94 u94Var, int i) {
        this.o.a(u94Var, i);
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return this.o.s;
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        this.o.h(obj);
    }

    @Override // defpackage.w30
    public final void i(Object obj, qg1 qg1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m93.w;
        m93 m93Var = this.p;
        atomicReferenceFieldUpdater.set(m93Var, null);
        iz1 iz1Var = new iz1(m93Var, this, (byte) 19);
        x30 x30Var = this.o;
        x30Var.C(t45.a, x30Var.q, new fr1(iz1Var, (byte) 2));
    }

    @Override // defpackage.w30
    public final m04 o(Object obj, qg1 qg1Var) {
        m93 m93Var = this.p;
        dj1 dj1Var = new dj1(m93Var, this);
        m04 G = this.o.G((t45) obj, dj1Var);
        if (G != null) {
            m93.w.set(m93Var, null);
        }
        return G;
    }

    @Override // defpackage.w30
    public final boolean p(Throwable th) {
        return this.o.p(th);
    }
}
