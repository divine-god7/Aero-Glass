package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kc implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ rc p;
    public final /* synthetic */ ht4 q;

    public /* synthetic */ kc(rc rcVar, ht4 ht4Var, byte b) {
        this.o = b;
        this.p = rcVar;
        this.q = ht4Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        byte b2 = 3;
        ht4 ht4Var = this.q;
        rc rcVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                jc jcVar = rcVar.f;
                la laVar = new la(ht4Var, (byte) 4);
                ez3 ez3Var = new ez3();
                rcVar.e.d("dataBuilder", jcVar, new v5(ez3Var, laVar, b2));
                Object obj = ez3Var.o;
                if (obj != null) {
                    return (gt4) obj;
                }
                x92.g0("result");
                throw null;
            case 1:
                jc jcVar2 = rcVar.g;
                kc kcVar = new kc(rcVar, ht4Var, (byte) 2);
                ez3 ez3Var2 = new ez3();
                rcVar.e.d("positioner", jcVar2, new v5(ez3Var2, kcVar, b2));
                Object obj2 = ez3Var2.o;
                if (obj2 != null) {
                    return (vy3) obj2;
                }
                x92.g0("result");
                throw null;
            default:
                Object a = rcVar.c.a();
                ok2 ok2Var = (ok2) (((ok2) a).e0() ? a : null);
                return ok2Var == null ? vy3.e : ht4Var.o(ok2Var).k(ok2Var.U(0L));
        }
    }
}
