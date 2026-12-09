package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class uk4 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ nu p;
    public final /* synthetic */ bm4 q;

    public /* synthetic */ uk4(bm4 bm4Var, nu nuVar) {
        this.o = (byte) 0;
        this.q = bm4Var;
        this.p = nuVar;
    }

    @Override // defpackage.zf1
    public final Object a() {
        String b;
        byte b2 = this.o;
        t45 t45Var = t45.a;
        bm4 bm4Var = this.q;
        nu nuVar = this.p;
        switch (b2) {
            case u42.s /* 0 */:
                if (!ko4.C(bm4Var.a)) {
                    f94 f94Var = bm4Var.b;
                    bk bkVar = (bk) v70.w0(f94Var.d);
                    s20 s20Var = f94Var.b;
                    if (s20Var != null) {
                        b = sp6.a(s20Var.b);
                    } else {
                        ug0 ug0Var = f94Var.c;
                        b = ug0Var != null ? ug0Var.b() : null;
                    }
                    if (bkVar == null) {
                        if (b == null) {
                            ((bg1) nuVar.e).k(bm4Var.a);
                            break;
                        } else {
                            ((bg1) nuVar.g).k(b);
                            break;
                        }
                    } else {
                        ((pg1) nuVar.a).f(bkVar, vy3.e);
                        break;
                    }
                }
                break;
            case 1:
                ((bg1) nuVar.e).k(bm4Var.a);
                break;
            default:
                ((bg1) nuVar.f).k(bm4Var.a);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ uk4(nu nuVar, bm4 bm4Var, byte b) {
        this.o = b;
        this.p = nuVar;
        this.q = bm4Var;
    }
}
