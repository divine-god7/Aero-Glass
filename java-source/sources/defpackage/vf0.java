package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.siddastic.launcher.HomeActivity;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vf0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ vf0(z8 z8Var, si1 si1Var, zf1 zf1Var, bg1 bg1Var, g53 g53Var, o95 o95Var, int i) {
        this.o = (byte) 8;
        this.p = z8Var;
        this.t = si1Var;
        this.q = zf1Var;
        this.r = bg1Var;
        this.s = g53Var;
        this.u = o95Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        Object saVar;
        Context context;
        y4 y4Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.u;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.q;
        Object obj7 = this.t;
        Object obj8 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                re0 re0Var = (re0) obj8;
                Boolean bool = (Boolean) obj6;
                da1 da1Var = (da1) obj5;
                te0 te0Var = (te0) obj4;
                si1 si1Var = (si1) obj7;
                kg0 kg0Var = (kg0) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    int ordinal = re0Var.ordinal();
                    if (ordinal == 11) {
                        ih1Var.d0(-1709115127);
                        cg0.q(re0.z, uf2.g(), ho4.d(2131755363, ih1Var), x92.j(bool, Boolean.TRUE), da1Var.o, si1Var, te0Var.a, ro.a, false, null, te0Var.b, ih1Var, 6, 768);
                        ih1Var.q(false);
                        break;
                    } else if (ordinal == 17) {
                        ih1Var.d0(-1708503993);
                        cg0.q(re0.F, (d52) uf2.z0.getValue(), ho4.d(2131755376, ih1Var), kg0Var.c, da1Var.o, si1Var, te0Var.a, ro.e, false, null, te0Var.b, ih1Var, 6, 768);
                        ih1Var.q(false);
                        break;
                    } else if (ordinal == 18) {
                        ih1Var.d0(-1707899431);
                        cg0.q(re0.G, uf2.n(), ho4.d(2131755369, ih1Var), true, da1Var.o, si1Var, te0Var.a, ro.a, false, null, te0Var.b, ih1Var, 3078, 768);
                        ih1Var.q(false);
                        break;
                    } else {
                        ih1Var.d0(-1024906422);
                        cg0.o(re0Var, cg0.x(re0Var), ho4.d(cg0.y(re0Var), ih1Var), da1Var.o, si1Var, te0Var.a, te0Var.b, ih1Var, 0);
                        ih1Var.q(false);
                        break;
                    }
                }
            case 1:
                g11 g11Var = (g11) obj8;
                y4 y4Var2 = (y4) obj5;
                zf1 zf1Var = (zf1) obj4;
                b32 b32Var = (b32) obj7;
                String str = (String) obj3;
                bk bkVar = (bk) obj;
                vy3 vy3Var = (vy3) obj2;
                bkVar.getClass();
                vy3Var.getClass();
                me2 g = g11Var.c.g(bkVar.a, kp0.X(vy3Var), (Bundle) ((bg1) obj6).k(vy3Var));
                if (g == me2.o) {
                    Map singletonMap = Collections.singletonMap("source", "drawer");
                    singletonMap.getClass();
                    y4Var2.a(new c5("app_open", singletonMap));
                }
                tu6.b(g11Var, zf1Var, b32Var, str, g);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ot2 ot2Var = (ot2) obj8;
                HomeActivity homeActivity = (HomeActivity) obj6;
                xf2 xf2Var = (xf2) obj5;
                xf2 xf2Var2 = (xf2) obj4;
                sy1 sy1Var = (sy1) obj7;
                zf1 zf1Var2 = (zf1) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i = HomeActivity.J0;
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    b33.b(new yw3[]{ps1.a.a(ot2Var), rj1.a.a(homeActivity.y0), g5.a.a(homeActivity.u()), z84.a.a(homeActivity.C0), xd2.a.a(homeActivity.z0)}, d7.I(1368585771, new nl((Object) homeActivity, (Object) xf2Var, (Object) xf2Var2, (Object) sy1Var, (Object) zf1Var2, (byte) 7), ih1Var2), ih1Var2, 48);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                String str2 = (String) obj;
                vy3 vy3Var2 = (vy3) obj2;
                str2.getClass();
                vy3Var2.getClass();
                ((y4) obj8).a(new c5("drawer_search"));
                ((w83) obj6).setValue(vy3Var2);
                Boolean bool2 = Boolean.TRUE;
                ((w83) obj5).setValue(bool2);
                ((w83) obj4).setValue(str2);
                ((w83) obj7).setValue(bool2);
                ((w83) obj3).setValue(bool2);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                rf3.t((ym4) obj8, (xe4) obj6, (si1) obj7, (rg1) obj5, (ve4) obj4, (zf1) obj3, (ih1) obj, e44.Z(32769));
                break;
            case 5:
                ((Integer) obj2).getClass();
                l46.a((yq3) obj8, (z8) obj6, (si1) obj7, (zf1) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(385));
                break;
            case 6:
                y4 y4Var3 = (y4) obj8;
                ai0 ai0Var = (ai0) obj6;
                bg1 bg1Var = (bg1) obj5;
                Context context2 = (Context) obj4;
                od odVar = (od) obj7;
                uf4 uf4Var = (uf4) obj3;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    String d = ho4.d(2131755700, ih1Var3);
                    d52 d52Var = (d52) uf2.W.getValue();
                    long j = re4.w;
                    d53 d53Var = d53.a;
                    g53 V = kp0.V(d53Var, "settingsRate");
                    boolean h = ih1Var3.h(y4Var3) | ih1Var3.h(ai0Var) | ih1Var3.h(bg1Var) | ih1Var3.h(context2) | ih1Var3.h(odVar);
                    Object P = ih1Var3.P();
                    g70 g70Var = yb0.a;
                    if (h || P == g70Var) {
                        context = context2;
                        y4Var = y4Var3;
                        saVar = new sa(y4Var, ai0Var, bg1Var, context, odVar, (byte) 9);
                        ih1Var3.m0(saVar);
                    } else {
                        saVar = P;
                        context = context2;
                        y4Var = y4Var3;
                    }
                    vl1.c(d, V, null, (zf1) saVar, false, d52Var, j, null, null, ih1Var3, 1572912, 404);
                    String str3 = uf4Var.a;
                    d52 d52Var2 = (d52) uf2.T.getValue();
                    long j2 = re4.m;
                    g53 V2 = kp0.V(d53Var, "shareLauncher");
                    boolean h2 = ih1Var3.h(y4Var) | ih1Var3.h(context) | ih1Var3.h(uf4Var);
                    Object P2 = ih1Var3.P();
                    if (h2 || P2 == g70Var) {
                        P2 = new d(y4Var, context, uf4Var, (byte) 1);
                        ih1Var3.m0(P2);
                    }
                    vl1.c(str3, V2, null, (zf1) P2, false, d52Var2, j2, null, null, ih1Var3, 1572912, 404);
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ih6.j((Set) obj8, (pg1) obj6, (zf1) obj5, (bg1) obj4, (g53) obj7, (bz4) obj3, (ih1) obj, e44.Z(385));
                break;
            default:
                ((Integer) obj2).getClass();
                oh6.b((z8) obj8, (si1) obj7, (zf1) obj6, (bg1) obj5, (g53) obj4, (o95) obj3, (ih1) obj, e44.Z(385));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ vf0(Object obj, Object obj2, si1 si1Var, lg1 lg1Var, Object obj3, Object obj4, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.t = si1Var;
        this.r = lg1Var;
        this.s = obj3;
        this.u = obj4;
    }

    public /* synthetic */ vf0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
        this.u = obj6;
    }

    public /* synthetic */ vf0(Set set, pg1 pg1Var, zf1 zf1Var, bg1 bg1Var, g53 g53Var, bz4 bz4Var, int i) {
        this.o = (byte) 7;
        this.p = set;
        this.q = pg1Var;
        this.r = zf1Var;
        this.s = bg1Var;
        this.t = g53Var;
        this.u = bz4Var;
    }
}
