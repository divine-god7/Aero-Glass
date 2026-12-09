package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kt4 implements ht4 {
    public final long o;
    public final /* synthetic */ lt4 p;

    public kt4(lt4 lt4Var, long j) {
        this.p = lt4Var;
        this.o = j;
    }

    @Override // defpackage.ht4
    public final gt4 M0() {
        return oh6.c(this.p);
    }

    @Override // defpackage.ht4
    public final long h(ok2 ok2Var) {
        ok2 ok2Var2 = (ok2) this.p.F.getValue();
        if (ok2Var2 != null) {
            if (ok2Var2.e0()) {
                return ok2Var.x(ok2Var2.c(this.o));
            }
            return 0L;
        }
        k72.d("Tried to open context menu before the anchor was placed.");
        kp.o();
        return 0L;
    }

    @Override // defpackage.ht4
    public final vy3 o(ok2 ok2Var) {
        return o35.i(h(ok2Var), 0L);
    }
}
