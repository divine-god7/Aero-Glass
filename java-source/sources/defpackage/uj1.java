package defpackage;

import android.os.Bundle;
import com.siddastic.launcher.HomeActivity;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class uj1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ uj1(ea5 ea5Var, z8 z8Var, bg1 bg1Var, zf1 zf1Var, bg1 bg1Var2, bg1 bg1Var3, bg1 bg1Var4, bg1 bg1Var5, int i) {
        this.o = (byte) 6;
        this.q = ea5Var;
        this.r = z8Var;
        this.s = bg1Var;
        this.p = zf1Var;
        this.t = bg1Var2;
        this.u = bg1Var3;
        this.v = bg1Var4;
        this.w = bg1Var5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        Object[] objArr = 0;
        t45 t45Var = t45.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        Object obj7 = this.s;
        Object obj8 = this.r;
        Object obj9 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                la5 la5Var = (la5) obj9;
                al1 al1Var = (al1) obj8;
                mo1 mo1Var = (mo1) obj7;
                xf2 xf2Var = (xf2) obj6;
                ai0 ai0Var = (ai0) obj5;
                gk2 gk2Var = (gk2) obj4;
                w83 w83Var = (w83) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    r12 U = or4.U(la5Var, false, ih1Var, 2);
                    c81 c81Var = th4.c;
                    i33 c = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, c81Var);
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
                    lo4.d(c53.r, ih1Var, U2);
                    or4.d(U, null, 0.0f, false, ih1Var, 0, 14);
                    si1 a = U.a();
                    if1 if1Var = (if1) w83Var.getValue();
                    boolean z = xf2Var.a;
                    boolean h = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    Object P = ih1Var.P();
                    if (h || P == g70Var) {
                        P = new vj1(ai0Var, gk2Var, objArr == true ? 1 : 0);
                        ih1Var.m0(P);
                    }
                    bg1 bg1Var = (bg1) P;
                    wl1 b2 = a27.b(xf2Var);
                    boolean h2 = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == g70Var) {
                        P2 = new vj1(ai0Var, gk2Var, (byte) 1);
                        ih1Var.m0(P2);
                    }
                    bg1 bg1Var2 = (bg1) P2;
                    boolean h3 = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    zf1 zf1Var = this.p;
                    boolean f = h3 | ih1Var.f(zf1Var);
                    Object P3 = ih1Var.P();
                    if (f || P3 == g70Var) {
                        j5 j5Var = new j5(ai0Var, zf1Var, gk2Var, al1Var, (byte) 3);
                        al1Var = al1Var;
                        ih1Var.m0(j5Var);
                        P3 = j5Var;
                    }
                    zk1.a(a, al1Var, mo1Var, if1Var, z, bg1Var, b2, bg1Var2, (zf1) P3, null, ih1Var, 48);
                    ih1Var.q(true);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                qm.h((gq2) obj9, (s32) obj8, (pg1) obj7, (vy3) obj6, this.p, (zf1) obj5, (si1) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int i = HomeActivity.J0;
                ((HomeActivity) obj9).n((xf2) obj6, (b80) obj8, (xf2) obj7, (xf2) obj5, (ot2) obj4, (sy1) obj3, this.p, (ih1) obj, e44.Z(1769473));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hm4 hm4Var = (hm4) obj9;
                y4 y4Var = (y4) obj7;
                bm4 bm4Var = (bm4) obj6;
                b32 b32Var = (b32) obj5;
                String str = (String) obj4;
                zf1 zf1Var2 = (zf1) obj3;
                bk bkVar = (bk) obj;
                vy3 vy3Var = (vy3) obj2;
                bkVar.getClass();
                vy3Var.getClass();
                me2 g = hm4Var.c.g(bkVar.a, kp0.X(vy3Var), (Bundle) ((bg1) obj8).k(vy3Var));
                a66.b(y4Var, this.p, e94.p, g);
                if (g == me2.o) {
                    Map singletonMap = Collections.singletonMap("source", (!ko4.C(bm4Var.a) ? tn.s : tn.t).o);
                    singletonMap.getClass();
                    y4Var.a(new c5("app_open", singletonMap));
                }
                a66.c(b32Var, str, hm4Var, zf1Var2, g);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                ih6.l((bz4) obj9, (String) obj8, (Set) obj7, (uz4) obj6, this.p, (zf1) obj5, (pg1) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                break;
            case 5:
                tg3 tg3Var = (tg3) obj9;
                Set set = (Set) obj8;
                uz4 uz4Var = (uz4) obj7;
                re reVar = (re) obj6;
                y4 y4Var2 = (y4) obj5;
                pg1 pg1Var = (pg1) obj4;
                bg1 bg1Var3 = (bg1) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    bz4 bz4Var = tg3Var.a;
                    String str2 = tg3Var.b;
                    boolean h4 = ih1Var2.h(reVar);
                    Object P4 = ih1Var2.P();
                    if (h4 || P4 == g70Var) {
                        P4 = new bl(reVar, (byte) 10);
                        ih1Var2.m0(P4);
                    }
                    zf1 zf1Var3 = (zf1) P4;
                    boolean h5 = ih1Var2.h(y4Var2) | ih1Var2.f(pg1Var);
                    Object P5 = ih1Var2.P();
                    if (h5 || P5 == g70Var) {
                        P5 = new dm2(y4Var2, pg1Var, (byte) 17);
                        ih1Var2.m0(P5);
                    }
                    pg1 pg1Var2 = (pg1) P5;
                    boolean h6 = ih1Var2.h(y4Var2) | ih1Var2.f(pg1Var) | ih1Var2.f(bg1Var3);
                    Object P6 = ih1Var2.P();
                    if (h6 || P6 == g70Var) {
                        P6 = new cy2(y4Var2, pg1Var, bg1Var3, (byte) 16);
                        ih1Var2.m0(P6);
                    }
                    ih6.l(bz4Var, str2, set, uz4Var, zf1Var3, this.p, pg1Var2, (bg1) P6, ih1Var2, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                da5.b((ea5) obj9, (z8) obj8, (bg1) obj7, this.p, (bg1) obj6, (bg1) obj5, (bg1) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ uj1(la5 la5Var, al1 al1Var, mo1 mo1Var, xf2 xf2Var, ai0 ai0Var, gk2 gk2Var, zf1 zf1Var, w83 w83Var) {
        this.o = (byte) 0;
        this.q = la5Var;
        this.r = al1Var;
        this.s = mo1Var;
        this.t = xf2Var;
        this.u = ai0Var;
        this.v = gk2Var;
        this.p = zf1Var;
        this.w = w83Var;
    }

    public /* synthetic */ uj1(HomeActivity homeActivity, xf2 xf2Var, b80 b80Var, xf2 xf2Var2, xf2 xf2Var3, ot2 ot2Var, sy1 sy1Var, zf1 zf1Var, int i) {
        this.o = (byte) 2;
        this.q = homeActivity;
        this.t = xf2Var;
        this.r = b80Var;
        this.s = xf2Var2;
        this.u = xf2Var3;
        this.v = ot2Var;
        this.w = sy1Var;
        this.p = zf1Var;
    }

    public /* synthetic */ uj1(Object obj, Object obj2, Object obj3, Object obj4, zf1 zf1Var, zf1 zf1Var2, Object obj5, bg1 bg1Var, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = zf1Var;
        this.u = zf1Var2;
        this.v = obj5;
        this.w = bg1Var;
    }

    public /* synthetic */ uj1(Object obj, Object obj2, Object obj3, Object obj4, zf1 zf1Var, Object obj5, Object obj6, lg1 lg1Var, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = zf1Var;
        this.u = obj5;
        this.v = obj6;
        this.w = lg1Var;
    }
}
