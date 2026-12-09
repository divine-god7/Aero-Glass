package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class be4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ab0 p;

    public /* synthetic */ be4(ab0 ab0Var, byte b) {
        this.o = b;
        this.p = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.p;
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (b) {
            case u42.s /* 0 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(th4.c, ih1Var, 54);
                    break;
                }
            case 1:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(b00.a, ih1Var, 0);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(ub1.a, ih1Var, 6);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 0);
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 6);
                    break;
                }
            case 5:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 6);
                    break;
                }
            case 6:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 0);
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 0);
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                aj3 aj3Var = OverlayService.R;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(OverlayService.U, ih1Var, 54);
                    break;
                }
            default:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P = ih1Var.P();
                    if (P == yb0.a) {
                        P = new gv4((byte) 29);
                        ih1Var.m0(P);
                    }
                    g53 a = va4.a(d53.a, (bg1) P);
                    i33 c = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, a);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, c);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    ab0Var.f(ih1Var, 0);
                    ih1Var.q(true);
                    break;
                }
        }
        return t45Var;
    }
}
