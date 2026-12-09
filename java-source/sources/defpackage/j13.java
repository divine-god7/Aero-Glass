package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j13 implements zt3 {
    public final qs1 o;
    public b92 p;
    public pk2 q;
    public b92 r;
    public t82 s;

    public j13(qs1 qs1Var) {
        this.o = qs1Var;
    }

    @Override // defpackage.zt3
    public final long b(x82 x82Var, long j, pk2 pk2Var, long j2) {
        t82 t82Var = this.s;
        if (t82Var != null) {
            b92 b92Var = this.p;
            if ((b92Var == null ? false : b92.a(b92Var.a, j)) && this.q == pk2Var) {
                b92 b92Var2 = this.r;
                if (b92Var2 != null ? b92.a(b92Var2.a, j2) : false) {
                    return t82Var.a;
                }
            }
        }
        long b = this.o.b(x82Var, j, pk2Var, j2);
        this.p = new b92(j);
        this.q = pk2Var;
        this.r = new b92(j2);
        this.s = new t82(b);
        return b;
    }
}
