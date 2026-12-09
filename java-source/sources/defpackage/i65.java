package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class i65 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j65 p;

    public /* synthetic */ i65(j65 j65Var, byte b) {
        this.o = b;
        this.p = j65Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        j65 j65Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                j65Var.d = true;
                j65Var.f.a();
                return t45Var;
            default:
                h01 h01Var = (h01) obj;
                eu1 eu1Var = j65Var.b;
                float f = j65Var.k;
                float f2 = j65Var.l;
                sk L = h01Var.L();
                long t = L.t();
                L.i().o();
                try {
                    ((m04) L.o).q(f, f2, 0L);
                    eu1Var.a(h01Var);
                    return t45Var;
                } finally {
                    ru3.w(L, t);
                }
        }
    }
}
