package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w92 extends t92 {
    public s92 D;
    public boolean E;

    @Override // defpackage.t92, defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        return this.D == s92.o ? d33Var.V(i) : d33Var.g0(i);
    }

    @Override // defpackage.t92
    public final long e1(d33 d33Var, long j) {
        int V = this.D == s92.o ? d33Var.V(od0.g(j)) : d33Var.g0(od0.g(j));
        if (V < 0) {
            V = 0;
        }
        if (V < 0) {
            j72.a("width must be >= 0");
        }
        return pd0.h(V, V, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.t92
    public final boolean f1() {
        return this.E;
    }

    @Override // defpackage.t92, defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        return this.D == s92.o ? d33Var.V(i) : d33Var.g0(i);
    }
}
