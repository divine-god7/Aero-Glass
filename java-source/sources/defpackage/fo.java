package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fo extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo(Object obj, byte b) {
        super(1);
        this.p = b;
        this.q = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        t45 t45Var = t45.a;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((zf1) obj2).a();
                return t45Var;
            default:
                h01 h01Var = (h01) obj;
                tt1 tt1Var = (tt1) obj2;
                ha haVar = tt1Var.l;
                if (tt1Var.n && tt1Var.A && haVar != null) {
                    sk L = h01Var.L();
                    long t = L.t();
                    L.i().o();
                    try {
                        ((sk) ((m04) L.o).p).i().e(haVar, 1);
                        tt1Var.c(h01Var);
                    } finally {
                        ru3.w(L, t);
                    }
                } else {
                    tt1Var.c(h01Var);
                }
                return t45Var;
        }
    }
}
