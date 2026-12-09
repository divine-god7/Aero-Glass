package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p92 extends t92 {
    public s92 D;
    public boolean E;

    @Override // defpackage.t92, defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        return this.D == s92.o ? d33Var.j0(i) : d33Var.g(i);
    }

    @Override // defpackage.t92
    public final long e1(d33 d33Var, long j) {
        int j0 = this.D == s92.o ? d33Var.j0(od0.h(j)) : d33Var.g(od0.h(j));
        if (j0 < 0) {
            j0 = 0;
        }
        if (j0 < 0) {
            j72.a("height must be >= 0");
        }
        return pd0.h(0, Integer.MAX_VALUE, j0, j0);
    }

    @Override // defpackage.t92
    public final boolean f1() {
        return this.E;
    }

    @Override // defpackage.t92, defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        return this.D == s92.o ? d33Var.j0(i) : d33Var.g(i);
    }
}
