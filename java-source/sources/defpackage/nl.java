package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.LauncherApplication;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nl implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ nl(si1 si1Var, zf1 zf1Var, vy3 vy3Var, vy3 vy3Var2, zf1 zf1Var2, int i) {
        this.o = (byte) 12;
        this.s = si1Var;
        this.p = zf1Var;
        this.q = vy3Var;
        this.r = vy3Var2;
        this.t = zf1Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        w83 w83Var;
        HomeActivity homeActivity;
        Throwable th;
        dx4 dx4Var;
        la5 la5Var;
        q12 q12Var;
        kc5 kc5Var;
        fv0 fv0Var;
        lg1 lg1Var;
        io3 io3Var;
        pg1 pg1Var;
        byte b = this.o;
        Object obj5 = yb0.a;
        byte b2 = 1;
        t45 t45Var = t45.a;
        Object obj6 = this.t;
        Object obj7 = this.s;
        Object obj8 = this.r;
        Object obj9 = this.q;
        Object obj10 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                qm.g((List) obj10, (s32) obj9, (pg1) obj8, (si1) obj7, (g53) obj6, (ih1) obj, e44.Z(1));
                return t45Var;
            case 1:
                y4 y4Var = (y4) obj8;
                b32 b32Var = (b32) obj7;
                String str = (String) obj6;
                bk bkVar = (bk) obj;
                vy3 vy3Var = (vy3) obj2;
                bkVar.getClass();
                vy3Var.getClass();
                int ordinal = ((fn) obj10).c.g(bkVar.a, kp0.X(vy3Var), (Bundle) ((bg1) obj9).k(vy3Var)).ordinal();
                if (ordinal == 0) {
                    Map singletonMap = Collections.singletonMap("source", "app_library");
                    singletonMap.getClass();
                    y4Var.a(new c5("app_open", singletonMap));
                } else if (ordinal != 3 && b32Var != null) {
                    b32Var.a(str, true);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ct3 ct3Var = (ct3) obj10;
                vu1 vu1Var = (vu1) obj8;
                pm3 pm3Var = (pm3) obj7;
                w83 w83Var2 = (w83) obj6;
                xs3 xs3Var = (xs3) obj;
                float floatValue = ((Float) obj2).floatValue();
                xs3Var.getClass();
                xs3Var.a();
                List list = cg0.a;
                float x = b33.x(pm3Var.h(), 0.0f, 1.0f);
                pm3Var.i(pm3Var.h() - (floatValue / ((int) (((xq4) ct3Var).M & 4294967295L))));
                float x2 = b33.x(pm3Var.h(), 0.0f, 1.0f);
                ((rj3) obj9).a((pm3Var.h() - x2) * ((int) (((xq4) ct3Var).M & 4294967295L)));
                if (x2 != x && (x2 == 0.0f || x2 == 1.0f)) {
                    vu1Var.a(26);
                }
                if (x2 != x) {
                    ((bg1) w83Var2.getValue()).k(Float.valueOf(x2));
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                rl0.i((j12) obj10, (rd4) obj9, (zf1) obj8, (bg1) obj7, (bg1) obj6, (ih1) obj, e44.Z(24577));
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                si1 si1Var = (si1) obj7;
                yf yfVar = (yf) obj9;
                String str2 = (String) obj8;
                String str3 = (String) obj6;
                List list2 = (List) obj10;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    g53 n = b33.n(yfVar, ((Boolean) ih1Var.j(zy3.a)).booleanValue());
                    float f = ip1.a;
                    g53 d = th4.d(th4.n(u42.E(n, 16.0f, 0.0f, 2), 0.0f, 320.0f, 1), 1.0f);
                    Object P = ih1Var.P();
                    if (P == obj5) {
                        P = fj.i;
                        ih1Var.m0(P);
                    }
                    g53 a = tq4.a(d, t45Var, (PointerInputEventHandler) P);
                    boolean f2 = ih1Var.f(str2);
                    Object P2 = ih1Var.P();
                    if (f2 || P2 == obj5) {
                        P2 = new ti(str2, (byte) 15);
                        ih1Var.m0(P2);
                    }
                    d7.b(si1Var, va4.b(a, false, (bg1) P2), new vn1(34.0f), b33.Z(ih1Var), null, null, b33.d0(ih1Var), null, d7.I(-1604793107, new vj((Object) str2, (Object) str3, (Object) list2, (Object) si1Var, (byte) 4), ih1Var), ih1Var, 100663296, 176);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 5:
                ((Integer) obj2).getClass();
                az6.a((la5) obj10, (gk2) obj9, (xf2) obj8, (pd) obj7, (zf1) obj6, (ih1) obj, e44.Z(4105));
                return t45Var;
            case 6:
                bk bkVar2 = (bk) obj10;
                uk ukVar = bkVar2.a;
                Object obj11 = (bg1) obj9;
                Object obj12 = (jd5) obj8;
                w83 w83Var3 = (w83) obj7;
                qs1 qs1Var = (qs1) obj6;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Object tg4Var = new tg4(ukVar.c, ukVar.a, ukVar.b, null, bkVar2.b);
                    String d2 = ho4.d(2131755982, ih1Var2);
                    boolean f3 = ih1Var2.f(obj11) | ih1Var2.f(obj12) | ih1Var2.f(tg4Var);
                    Object P3 = ih1Var2.P();
                    if (f3 || P3 == obj5) {
                        P3 = new j5(obj11, obj12, tg4Var, w83Var3, (byte) 6);
                        ih1Var2.m0(P3);
                    }
                    vl1.a(d2, (zf1) P3, null, false, false, ih1Var2, 0, 28);
                    ih1Var2.d0(1470171845);
                    boolean f4 = ih1Var2.f(bkVar2);
                    Object P4 = ih1Var2.P();
                    if (f4 || P4 == obj5) {
                        qs1Var.getClass();
                        ukVar.getClass();
                        P4 = ((jk5) qs1Var.o).g.l(ukVar);
                        ih1Var2.m0(P4);
                    }
                    for (sn snVar : (List) P4) {
                        String str4 = snVar.c;
                        boolean f5 = ih1Var2.f(obj11) | ih1Var2.f(obj12) | ih1Var2.f(tg4Var) | ih1Var2.h(snVar);
                        Object P5 = ih1Var2.P();
                        if (f5 || P5 == obj5) {
                            obj3 = obj12;
                            obj4 = obj11;
                            w83 w83Var4 = w83Var3;
                            P5 = new sa(obj4, obj3, tg4Var, snVar, w83Var4, (byte) 2);
                            w83Var = w83Var4;
                            ih1Var2.m0(P5);
                        } else {
                            obj3 = obj12;
                            obj4 = obj11;
                            w83Var = w83Var3;
                        }
                        vl1.a(str4, (zf1) P5, null, false, false, ih1Var2, 0, 28);
                        w83Var3 = w83Var;
                        obj11 = obj4;
                        obj12 = obj3;
                    }
                    w83 w83Var5 = w83Var3;
                    ih1Var2.q(false);
                    String d3 = ho4.d(2131755980, ih1Var2);
                    Object P6 = ih1Var2.P();
                    if (P6 == obj5) {
                        P6 = new tc(w83Var5, (byte) 18);
                        ih1Var2.m0(P6);
                    }
                    vl1.a(d3, (zf1) P6, null, false, false, ih1Var2, 48, 28);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                HomeActivity homeActivity2 = (HomeActivity) obj10;
                xf2 xf2Var = (xf2) obj9;
                xf2 xf2Var2 = (xf2) obj8;
                sy1 sy1Var = (sy1) obj7;
                zf1 zf1Var = (zf1) obj6;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                int i = HomeActivity.J0;
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    w83 l = u42.l(homeActivity2.w().q, ih1Var3, 0, 7);
                    w83 l2 = u42.l(homeActivity2.v().h, ih1Var3, 0, 7);
                    la5 la5Var2 = homeActivity2.N;
                    if (la5Var2 == null) {
                        x92.g0("wallpapers");
                        throw null;
                    }
                    gk2 y = homeActivity2.y();
                    dx4 dx4Var2 = homeActivity2.P;
                    if (dx4Var2 == null) {
                        x92.g0("themes");
                        throw null;
                    }
                    xf2 xf2Var3 = xf2Var == null ? xf2Var2 : xf2Var;
                    int h = homeActivity2.D0.h();
                    int h2 = homeActivity2.E0.h();
                    int h3 = homeActivity2.F0.h();
                    boolean booleanValue = ((Boolean) homeActivity2.G0.getValue()).booleanValue();
                    Boolean bool = (Boolean) homeActivity2.v0.getValue();
                    boolean booleanValue2 = ((Boolean) homeActivity2.w0.getValue()).booleanValue();
                    boolean h4 = ih1Var3.h(homeActivity2);
                    Object P7 = ih1Var3.P();
                    if (h4 || P7 == obj5) {
                        homeActivity = homeActivity2;
                        th = null;
                        dx4Var = dx4Var2;
                        la5Var = la5Var2;
                        Object jeVar = new je(0, homeActivity, HomeActivity.class, "setPasscode", "setPasscode()V", 0, (byte) 16);
                        ih1Var3.m0(jeVar);
                        P7 = jeVar;
                    } else {
                        homeActivity = homeActivity2;
                        la5Var = la5Var2;
                        th = null;
                        dx4Var = dx4Var2;
                    }
                    tc2 tc2Var = (ah1) P7;
                    boolean h5 = ih1Var3.h(homeActivity);
                    Object P8 = ih1Var3.P();
                    if (h5 || P8 == obj5) {
                        Object jeVar2 = new je(0, homeActivity, HomeActivity.class, "askToBeHome", "askToBeHome()V", 0, (byte) 17);
                        ih1Var3.m0(jeVar2);
                        P8 = jeVar2;
                    }
                    tc2 tc2Var2 = (ah1) P8;
                    boolean h6 = ih1Var3.h(homeActivity);
                    Object P9 = ih1Var3.P();
                    if (h6 || P9 == obj5) {
                        Object ql0Var = new ql0(1, homeActivity, HomeActivity.class, "pinShortcut", "pinShortcut(Lcom/siddastic/launcher/core/data/apps/AppShortcut;)V", 0, (byte) 16);
                        ih1Var3.m0(ql0Var);
                        P9 = ql0Var;
                    }
                    tc2 tc2Var3 = (ah1) P9;
                    cu1 cu1Var = (cu1) l.getValue();
                    boolean h7 = ih1Var3.h(homeActivity);
                    Object P10 = ih1Var3.P();
                    if (h7 || P10 == obj5) {
                        Object ql0Var2 = new ql0(1, homeActivity, HomeActivity.class, "rebind", "rebind(Lcom/siddastic/launcher/feature/home/WidgetTile;)V", 0, (byte) 17);
                        ih1Var3.m0(ql0Var2);
                        P10 = ql0Var2;
                    }
                    tc2 tc2Var4 = (ah1) P10;
                    q12 q12Var2 = homeActivity.T;
                    if (q12Var2 == null) {
                        Throwable th2 = th;
                        x92.g0("viewport");
                        throw th2;
                    }
                    kc5 kc5Var2 = homeActivity.U;
                    if (kc5Var2 == null) {
                        Throwable th3 = th;
                        x92.g0("widgetPhotos");
                        throw th3;
                    }
                    fv0 fv0Var2 = homeActivity.V;
                    if (fv0Var2 == null) {
                        Throwable th4 = th;
                        x92.g0("depthCutouts");
                        throw th4;
                    }
                    boolean h8 = ih1Var3.h(homeActivity);
                    Object P11 = ih1Var3.P();
                    if (h8 || P11 == obj5) {
                        q12Var = q12Var2;
                        kc5Var = kc5Var2;
                        fv0Var = fv0Var2;
                        Object ql0Var3 = new ql0(1, homeActivity, HomeActivity.class, "exportLayout", "exportLayout(Landroid/net/Uri;)V", 0, (byte) 18);
                        ih1Var3.m0(ql0Var3);
                        P11 = ql0Var3;
                    } else {
                        q12Var = q12Var2;
                        kc5Var = kc5Var2;
                        fv0Var = fv0Var2;
                    }
                    tc2 tc2Var5 = (ah1) P11;
                    boolean h9 = ih1Var3.h(homeActivity);
                    Object P12 = ih1Var3.P();
                    if (h9 || P12 == obj5) {
                        Object ql0Var4 = new ql0(1, homeActivity, HomeActivity.class, "importLayout", "importLayout(Landroid/net/Uri;)V", 0, (byte) 19);
                        ih1Var3.m0(ql0Var4);
                        P12 = ql0Var4;
                    }
                    tc2 tc2Var6 = (ah1) P12;
                    if (homeActivity.v().c()) {
                        ih1Var3.d0(-583380377);
                        boolean h10 = ih1Var3.h(homeActivity);
                        Object P13 = ih1Var3.P();
                        if (h10 || P13 == obj5) {
                            Object jeVar3 = new je(0, homeActivity, HomeActivity.class, "shareBugReport", "shareBugReport()V", 0, (byte) 18);
                            ih1Var3.m0(jeVar3);
                            P13 = jeVar3;
                        }
                        ih1Var3.q(false);
                        lg1Var = (ah1) P13;
                    } else {
                        ih1Var3.d0(-583358926);
                        ih1Var3.q(false);
                        lg1Var = null;
                    }
                    io3 io3Var2 = homeActivity.c0;
                    if (io3Var2 == null) {
                        x92.g0("paymentGuard");
                        throw null;
                    }
                    boolean h11 = ih1Var3.h(homeActivity);
                    Object P14 = ih1Var3.P();
                    if (h11 || P14 == obj5) {
                        io3Var = io3Var2;
                        Object wc1Var = new wc1(2, homeActivity, HomeActivity.class, "sendFeedback", "sendFeedback(Lcom/siddastic/launcher/core/data/analytics/FeedbackKind;Ljava/lang/String;)V", 0, (byte) 1);
                        ih1Var3.m0(wc1Var);
                        P14 = wc1Var;
                    } else {
                        io3Var = io3Var2;
                    }
                    tc2 tc2Var7 = (ah1) P14;
                    boolean booleanValue3 = ((Boolean) l2.getValue()).booleanValue();
                    x10 v = homeActivity.v();
                    boolean h12 = ih1Var3.h(v);
                    Object P15 = ih1Var3.P();
                    if (h12 || P15 == obj5) {
                        P15 = new je(0, v, x10.class, "answerRestart", "answerRestart()V", 0, (byte) 19);
                        ih1Var3.m0(P15);
                    }
                    tc2 tc2Var8 = (ah1) P15;
                    ks3 z = homeActivity.z();
                    boolean h13 = ih1Var3.h(homeActivity);
                    Object P16 = ih1Var3.P();
                    if (h13 || P16 == obj5) {
                        Object ql0Var5 = new ql0(1, homeActivity, HomeActivity.class, "askInAppReview", "askInAppReview(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 15);
                        ih1Var3.m0(ql0Var5);
                        P16 = ql0Var5;
                    }
                    tc2 tc2Var9 = (ah1) P16;
                    sz1 sz1Var = homeActivity.H0;
                    x33 x33Var = homeActivity.W;
                    if (x33Var == null) {
                        x92.g0("playback");
                        throw null;
                    }
                    xb3 xb3Var = homeActivity.X;
                    if (xb3Var == null) {
                        x92.g0("notifications");
                        throw null;
                    }
                    f44 f44Var = new f44(x33Var, xb3Var.l);
                    s85 A = homeActivity.A();
                    int intValue4 = ((Number) u42.l(homeActivity.x().o, ih1Var3, 384, 5).getValue()).intValue();
                    l14 l14Var = homeActivity.n0;
                    if (l14Var == null) {
                        x92.g0("icons");
                        throw null;
                    }
                    la3 la3Var = homeActivity.s0;
                    if (la3Var == null) {
                        x92.g0("newIconPacks");
                        throw null;
                    }
                    lw2 lw2Var = (lw2) u42.l(homeActivity.x().q, ih1Var3, 0, 7).getValue();
                    boolean z2 = lw2Var != null && lw2Var.o;
                    Application application = homeActivity.getApplication();
                    application.getClass();
                    ye2 ye2Var = ((LauncherApplication) application).u;
                    boolean h14 = ih1Var3.h(homeActivity);
                    Object P17 = ih1Var3.P();
                    if (h14 || P17 == obj5) {
                        P17 = new xv1(homeActivity, (byte) 2);
                        ih1Var3.m0(P17);
                    }
                    zf1 zf1Var2 = (zf1) P17;
                    zf1 zf1Var3 = (zf1) tc2Var;
                    zf1 zf1Var4 = (zf1) tc2Var2;
                    boolean h15 = ih1Var3.h(homeActivity);
                    Object P18 = ih1Var3.P();
                    if (h15 || P18 == obj5) {
                        P18 = new xv1(homeActivity, (byte) 3);
                        ih1Var3.m0(P18);
                    }
                    zf1 zf1Var5 = (zf1) P18;
                    boolean h16 = ih1Var3.h(homeActivity);
                    Object P19 = ih1Var3.P();
                    if (h16 || P19 == obj5) {
                        P19 = new xv1(homeActivity, (byte) 4);
                        ih1Var3.m0(P19);
                    }
                    zf1 zf1Var6 = (zf1) P19;
                    bg1 bg1Var = (bg1) tc2Var3;
                    boolean h17 = ih1Var3.h(homeActivity);
                    Object P20 = ih1Var3.P();
                    byte b3 = 9;
                    if (h17 || P20 == obj5) {
                        P20 = new fr1(homeActivity, b3);
                        ih1Var3.m0(P20);
                    }
                    qg1 qg1Var = (qg1) P20;
                    boolean h18 = ih1Var3.h(homeActivity);
                    Object P21 = ih1Var3.P();
                    if (h18 || P21 == obj5) {
                        P21 = new pw2(homeActivity, (byte) 9);
                        ih1Var3.m0(P21);
                    }
                    pg1 pg1Var2 = (pg1) P21;
                    boolean h19 = ih1Var3.h(homeActivity);
                    Object P22 = ih1Var3.P();
                    if (h19 || P22 == obj5) {
                        P22 = new aw1(homeActivity, (byte) 0);
                        ih1Var3.m0(P22);
                    }
                    bg1 bg1Var2 = (bg1) P22;
                    bg1 bg1Var3 = (bg1) tc2Var4;
                    bg1 bg1Var4 = (bg1) tc2Var5;
                    bg1 bg1Var5 = (bg1) tc2Var6;
                    zf1 zf1Var7 = (zf1) lg1Var;
                    pg1 pg1Var3 = (pg1) tc2Var7;
                    zf1 zf1Var8 = (zf1) tc2Var8;
                    boolean h20 = ih1Var3.h(homeActivity);
                    Object P23 = ih1Var3.P();
                    if (h20 || P23 == obj5) {
                        pg1Var = pg1Var2;
                        P23 = new zn0(homeActivity, null, (byte) 2);
                        ih1Var3.m0(P23);
                    } else {
                        pg1Var = pg1Var2;
                    }
                    bg1 bg1Var6 = (bg1) P23;
                    bg1 bg1Var7 = (bg1) tc2Var9;
                    boolean h21 = ih1Var3.h(homeActivity);
                    Object P24 = ih1Var3.P();
                    if (h21 || P24 == obj5) {
                        P24 = new xv1(homeActivity, (byte) 5);
                        ih1Var3.m0(P24);
                    }
                    zf1 zf1Var9 = (zf1) P24;
                    boolean h22 = ih1Var3.h(homeActivity);
                    Object P25 = ih1Var3.P();
                    if (h22 || P25 == obj5) {
                        P25 = new aw1(homeActivity, (byte) 1);
                        ih1Var3.m0(P25);
                    }
                    iz3 iz3Var = fv0.m;
                    qy1.a(la5Var, y, dx4Var, xf2Var3, h, h2, h3, booleanValue, zf1Var2, bool, booleanValue2, zf1Var3, zf1Var4, zf1Var5, zf1Var6, bg1Var, cu1Var, qg1Var, pg1Var, bg1Var2, q12Var, kc5Var, fv0Var, bg1Var3, bg1Var4, bg1Var5, zf1Var7, io3Var, pg1Var3, booleanValue3, zf1Var8, z, bg1Var6, bg1Var7, zf1Var9, sz1Var, f44Var, A, sy1Var, intValue4, (bg1) P25, l14Var, la3Var, z2, zf1Var, ye2Var, ih1Var3, 8);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                u32 u32Var = (u32) obj8;
                bg1 bg1Var8 = (bg1) obj7;
                List list3 = (List) obj10;
                String str5 = (String) obj6;
                s32 s32Var = (s32) obj9;
                ih1 ih1Var4 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    String str6 = u32Var.b;
                    g53 V = kp0.V(d53.a, "iconPackRow");
                    boolean f6 = ih1Var4.f(bg1Var8) | ih1Var4.h(u32Var);
                    Object P26 = ih1Var4.P();
                    if (f6 || P26 == obj5) {
                        P26 = new w32(bg1Var8, u32Var, (byte) 1);
                        ih1Var4.m0(P26);
                    }
                    vl1.c(str6, V, null, (zf1) P26, false, null, 0L, null, d7.I(993596686, new kk3((Object) str5, (Object) u32Var, (byte) 29), ih1Var4), ih1Var4, 100663344, 244);
                    o26.b(list3, d7.I(688093172, new s50(u32Var, s32Var, b2), ih1Var4), ih1Var4, 48);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case 9:
                ((Integer) obj2).getClass();
                rf3.f((String) obj9, (String) obj8, (g53) obj6, (iw4) obj7, (List) obj10, (ih1) obj, e44.Z(385));
                return t45Var;
            case 10:
                ((Integer) obj2).getClass();
                rf3.m((List) obj10, (String) obj9, (bg1) obj8, (si1) obj7, (g53) obj6, (ih1) obj, e44.Z(1));
                return t45Var;
            case 11:
                ((Integer) obj2).getClass();
                rf3.o((ym4) obj10, (xe4) obj9, (si1) obj7, (rh0) obj8, (zf1) obj6, (ih1) obj, e44.Z(1));
                return t45Var;
            case w17.c /* 12 */:
                ((Integer) obj2).getClass();
                ng3.b((si1) obj7, (zf1) obj10, (vy3) obj9, (vy3) obj8, (zf1) obj6, (ih1) obj, e44.Z(1));
                return t45Var;
            case 13:
                ((Integer) obj2).getClass();
                j46.a((mi5) obj10, (cu1) obj8, (r40) obj6, (si1) obj7, (s32) obj9, (ih1) obj, e44.Z(1));
                return t45Var;
            case 14:
                g53 g53Var = (g53) obj6;
                w83 w83Var6 = (w83) obj10;
                ab0 ab0Var = (ab0) obj9;
                nx nxVar = (nx) obj8;
                zf1 zf1Var10 = (zf1) obj7;
                ih1 ih1Var5 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    Object P27 = ih1Var5.P();
                    if (P27 == obj5) {
                        P27 = new uw1(w83Var6, (byte) 22);
                        ih1Var5.m0(P27);
                    }
                    g53 F = d7.F(g53Var, (bg1) P27);
                    i33 c = wz.c(g70.p, true);
                    int hashCode = Long.hashCode(ih1Var5.T);
                    to3 l3 = ih1Var5.l();
                    g53 U = w70.U(ih1Var5, F);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(gl2.g0);
                    } else {
                        ih1Var5.p0();
                    }
                    lo4.d(c53.t, ih1Var5, c);
                    lo4.d(c53.s, ih1Var5, l3);
                    lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode));
                    lo4.c(ih1Var5);
                    lo4.d(c53.r, ih1Var5, U);
                    ab0Var.f(ih1Var5, 0);
                    nxVar.b(zf1Var10, ih1Var5, 6);
                    ih1Var5.q(true);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            default:
                ((Integer) obj2).getClass();
                ih6.n((vy3) obj10, (vy3) obj9, (zf1) obj8, (uz4) obj7, (ab0) obj6, (ih1) obj, e44.Z(24577));
                return t45Var;
        }
    }

    public /* synthetic */ nl(si1 si1Var, yf yfVar, String str, String str2, List list) {
        this.o = (byte) 4;
        this.s = si1Var;
        this.q = yfVar;
        this.r = str;
        this.t = str2;
        this.p = list;
    }

    public /* synthetic */ nl(u32 u32Var, bg1 bg1Var, List list, String str, s32 s32Var) {
        this.o = (byte) 8;
        this.r = u32Var;
        this.s = bg1Var;
        this.p = list;
        this.t = str;
        this.q = s32Var;
    }

    public /* synthetic */ nl(g53 g53Var, w83 w83Var, ab0 ab0Var, nx nxVar, zf1 zf1Var) {
        this.o = (byte) 14;
        this.t = g53Var;
        this.p = w83Var;
        this.q = ab0Var;
        this.r = nxVar;
        this.s = zf1Var;
    }

    public /* synthetic */ nl(ym4 ym4Var, xe4 xe4Var, si1 si1Var, rh0 rh0Var, zf1 zf1Var, int i) {
        this.o = (byte) 11;
        this.p = ym4Var;
        this.q = xe4Var;
        this.s = si1Var;
        this.r = rh0Var;
        this.t = zf1Var;
    }

    public /* synthetic */ nl(mi5 mi5Var, cu1 cu1Var, r40 r40Var, si1 si1Var, s32 s32Var, int i) {
        this.o = (byte) 13;
        this.p = mi5Var;
        this.r = cu1Var;
        this.t = r40Var;
        this.s = si1Var;
        this.q = s32Var;
    }

    public /* synthetic */ nl(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
    }

    public /* synthetic */ nl(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
    }

    public /* synthetic */ nl(String str, String str2, g53 g53Var, iw4 iw4Var, List list, int i) {
        this.o = (byte) 9;
        this.q = str;
        this.r = str2;
        this.t = g53Var;
        this.s = iw4Var;
        this.p = list;
    }
}
