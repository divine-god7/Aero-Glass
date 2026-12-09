package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.provider.Settings;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vv1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ vv1(vy4 vy4Var, boolean z, uz4 uz4Var, boolean z2, pg1 pg1Var, bg1 bg1Var, int i) {
        this.r = vy4Var;
        this.p = z;
        this.s = uz4Var;
        this.q = z2;
        this.t = pg1Var;
        this.u = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        g53 C;
        boolean z;
        byte b = this.o;
        Object obj3 = yb0.a;
        boolean z2 = this.p;
        t45 t45Var = t45.a;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.s;
        Object obj7 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                HomeActivity homeActivity = (HomeActivity) obj7;
                sy1 sy1Var = (sy1) obj6;
                w83 w83Var = (w83) obj5;
                w83 w83Var2 = (w83) obj4;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = HomeActivity.J0;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P = ih1Var.P();
                    if (P == obj3) {
                        P = new yv1(sy1Var, (byte) 0);
                        ih1Var.m0(P);
                    }
                    zf1 zf1Var = (zf1) P;
                    long j = qy1.b;
                    zf1Var.getClass();
                    ih1Var.d0(-1265478058);
                    d53 d53Var = d53.a;
                    if (z2 || Build.VERSION.SDK_INT < 33) {
                        ih1Var.d0(1366265595);
                        Object P2 = ih1Var.P();
                        if (P2 == obj3) {
                            P2 = new eg3(zf1Var, (byte) 7);
                            ih1Var.m0(P2);
                        }
                        C = n63.C(d53Var, (bg1) P2);
                        z = false;
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(1366343436);
                        ih1Var.q(false);
                        Object P3 = ih1Var.P();
                        if (P3 == obj3) {
                            P3 = e3.y();
                            ih1Var.m0(P3);
                        }
                        RuntimeShader b2 = v24.b(P3);
                        long a = ((mp2) ((be5) ih1Var.j(qc0.u))).a();
                        Object P4 = ih1Var.P();
                        if (P4 == obj3) {
                            P4 = new dd2();
                            ih1Var.m0(P4);
                        }
                        dd2 dd2Var = (dd2) P4;
                        b92 b92Var = new b92(a);
                        boolean e = ih1Var.e(a) | ih1Var.h(dd2Var);
                        Object P5 = ih1Var.P();
                        if (e || P5 == obj3) {
                            P5 = new fe2(a, dd2Var, null);
                            ih1Var.m0(P5);
                        }
                        kp0.n((pg1) P5, ih1Var, b92Var);
                        boolean h = ih1Var.h(dd2Var) | ih1Var.h(b2);
                        Object P6 = ih1Var.P();
                        if (h || P6 == obj3) {
                            P6 = new zy(zf1Var, dd2Var, b2, j);
                            ih1Var.m0(P6);
                        }
                        C = n63.C(d53Var, (bg1) P6);
                        z = false;
                    }
                    ih1Var.q(z);
                    boolean z3 = (((Boolean) w83Var.getValue()).booleanValue() && ((Boolean) w83Var2.getValue()).booleanValue() && sy1Var != null) ? true : z;
                    boolean f = ih1Var.f(w83Var);
                    Object P7 = ih1Var.P();
                    if (f || P7 == obj3) {
                        P7 = new tc(w83Var, (byte) 21);
                        ih1Var.m0(P7);
                    }
                    homeActivity.o(C, z3, this.q, (zf1) P7, ih1Var, 0);
                    break;
                }
            case 1:
                b80 b80Var = (b80) obj7;
                Boolean bool = (Boolean) obj6;
                Boolean bool2 = (Boolean) obj5;
                ab0 ab0Var = (ab0) obj4;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    boolean g = ih1Var2.g(z2);
                    Object P8 = ih1Var2.P();
                    if (g || P8 == obj3) {
                        P8 = new so(z2 ? ro.u : ro.t);
                        ih1Var2.m0(P8);
                    }
                    so soVar = (so) P8;
                    if (this.q) {
                        ih1Var2.d0(761423097);
                    } else {
                        ih1Var2.d0(-1776552793);
                        t11 t11Var = zy3.a;
                        ContentResolver contentResolver = ((Context) ih1Var2.j(e7.b)).getContentResolver();
                        contentResolver.getClass();
                        Boolean valueOf = Boolean.valueOf(Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) == 0.0f);
                        boolean h2 = ih1Var2.h(contentResolver);
                        Object P9 = ih1Var2.P();
                        if (h2 || P9 == obj3) {
                            P9 = new h9(contentResolver, null, (byte) 13);
                            ih1Var2.m0(P9);
                        }
                        r8 = ((Boolean) or4.P(valueOf, contentResolver, (pg1) P9, ih1Var2, 0).getValue()).booleanValue();
                    }
                    ih1Var2.q(false);
                    float b3 = ((tu0) ih1Var2.j(qc0.h)).b();
                    boolean c = ih1Var2.c(b3);
                    Object P10 = ih1Var2.P();
                    if (c || P10 == obj3) {
                        P10 = new lz(b3);
                        ih1Var2.m0(P10);
                    }
                    b33.b(new yw3[]{oj3.a.a((lz) P10), l62.a.a(soVar), tw4.a.a(b80Var), zy3.a.a(Boolean.valueOf(r8)), ly4.a.a(bool), ly4.b.a(bool2)}, ab0Var, ih1Var2, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                ih6.i((vy4) obj7, this.p, (uz4) obj6, this.q, (pg1) obj5, (bg1) obj4, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ vv1(HomeActivity homeActivity, boolean z, sy1 sy1Var, boolean z2, w83 w83Var, w83 w83Var2) {
        this.r = homeActivity;
        this.p = z;
        this.s = sy1Var;
        this.q = z2;
        this.t = w83Var;
        this.u = w83Var2;
    }

    public /* synthetic */ vv1(boolean z, boolean z2, b80 b80Var, Boolean bool, Boolean bool2, ab0 ab0Var) {
        this.p = z;
        this.q = z2;
        this.r = b80Var;
        this.s = bool;
        this.t = bool2;
        this.u = ab0Var;
    }
}
