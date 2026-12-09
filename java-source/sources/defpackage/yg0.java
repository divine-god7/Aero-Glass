package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yg0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ vp2 p;

    public /* synthetic */ yg0(vp2 vp2Var, byte b) {
        this.o = b;
        this.p = vp2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        vp2 vp2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ok2 ok2Var = (ok2) obj;
                rv4 d = vp2Var.d();
                if (d != null) {
                    d.c = ok2Var;
                }
                return t45Var;
            case 1:
                tm3 tm3Var = vp2Var.t;
                bv4 bv4Var = (bv4) obj;
                String str = bv4Var.a.p;
                rg rgVar = vp2Var.j;
                if (!x92.j(str, rgVar != null ? rgVar.p : null)) {
                    vp2Var.k.setValue(nu1.o);
                    if (((Boolean) tm3Var.getValue()).booleanValue()) {
                        tm3Var.setValue(Boolean.FALSE);
                    } else {
                        vp2Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = aw4.b;
                vp2Var.f(j);
                vp2Var.e(j);
                vp2Var.u.k(bv4Var);
                ey3 ey3Var = vp2Var.b;
                fy3 fy3Var = ey3Var.a;
                if (fy3Var != null) {
                    fy3Var.a(ey3Var, null);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                vp2Var.r.b(((h52) obj).a);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(vp2Var.r.b(((h52) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                vp2Var.q.setValue(bool);
                return t45Var;
        }
    }
}
