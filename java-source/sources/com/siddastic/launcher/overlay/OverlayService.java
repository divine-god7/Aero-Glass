package com.siddastic.launcher.overlay;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityWindowInfo;
import com.siddastic.launcher.overlay.OverlayService;
import defpackage.ab0;
import defpackage.ah1;
import defpackage.aj3;
import defpackage.b33;
import defpackage.b80;
import defpackage.b95;
import defpackage.be4;
import defpackage.bg1;
import defpackage.bj3;
import defpackage.c23;
import defpackage.c53;
import defpackage.c81;
import defpackage.cj3;
import defpackage.d53;
import defpackage.d7;
import defpackage.dm2;
import defpackage.dp0;
import defpackage.dq1;
import defpackage.e7;
import defpackage.ec4;
import defpackage.eh2;
import defpackage.el1;
import defpackage.ey3;
import defpackage.f44;
import defpackage.f74;
import defpackage.fb2;
import defpackage.fj3;
import defpackage.g53;
import defpackage.g70;
import defpackage.gk2;
import defpackage.gl2;
import defpackage.gr4;
import defpackage.hj3;
import defpackage.ho4;
import defpackage.i33;
import defpackage.ih1;
import defpackage.ik4;
import defpackage.je;
import defpackage.k24;
import defpackage.kl1;
import defpackage.kn4;
import defpackage.kp0;
import defpackage.lb;
import defpackage.lo4;
import defpackage.me0;
import defpackage.mg0;
import defpackage.mn0;
import defpackage.mo1;
import defpackage.n63;
import defpackage.n74;
import defpackage.nb2;
import defpackage.ne0;
import defpackage.nl0;
import defpackage.nr4;
import defpackage.o35;
import defpackage.o74;
import defpackage.o85;
import defpackage.on0;
import defpackage.ox1;
import defpackage.pg1;
import defpackage.qc0;
import defpackage.qg1;
import defpackage.qh1;
import defpackage.ql0;
import defpackage.qm3;
import defpackage.qs1;
import defpackage.ri3;
import defpackage.s85;
import defpackage.sb0;
import defpackage.si3;
import defpackage.t45;
import defpackage.t85;
import defpackage.th4;
import defpackage.tm3;
import defpackage.to3;
import defpackage.tu0;
import defpackage.u7;
import defpackage.u85;
import defpackage.ui1;
import defpackage.ui3;
import defpackage.ux5;
import defpackage.vi3;
import defpackage.w70;
import defpackage.w83;
import defpackage.w85;
import defpackage.wz;
import defpackage.x10;
import defpackage.x33;
import defpackage.x92;
import defpackage.xb3;
import defpackage.xf2;
import defpackage.y4;
import defpackage.yb0;
import defpackage.z7;
import defpackage.zd3;
import defpackage.zf1;
import defpackage.zm4;
import defpackage.zw;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class OverlayService extends AccessibilityService implements qh1 {
    public static final aj3 R = new aj3();
    public static volatile OverlayService S;
    public static final nr4 T;
    public static final nr4 U;
    public static final float V;
    public final tm3 A;
    public final tm3 B;
    public final tm3 C;
    public boolean D;
    public final tm3 E;
    public final tm3 F;
    public final qm3 G;
    public final tm3 H;
    public final gr4 I;
    public final ArrayList J;
    public final tm3 K;
    public boolean L;
    public final z7 M;
    public hj3 N;
    public hj3 O;
    public qs1 P;
    public final tm3 Q;
    public volatile ec4 o;
    public gk2 r;
    public x33 s;
    public xb3 t;
    public u7 u;
    public x10 v;
    public f74 w;
    public y4 x;
    public final Object p = new Object();
    public boolean q = false;
    public final me0 y = n63.e();
    public final kn4 z = o35.f(null);

    static {
        int i = b80.m;
        long j = b80.b;
        T = new nr4(j);
        U = new nr4(j);
        List list = ui1.a;
        V = 24.0f;
    }

    public OverlayService() {
        Boolean bool = Boolean.FALSE;
        this.A = ux5.x(bool);
        this.B = ux5.x(Boolean.TRUE);
        zw zwVar = zw.q;
        this.C = ux5.x(zwVar);
        this.E = ux5.x(zwVar);
        this.F = ux5.x(bool);
        this.G = new qm3(0);
        this.H = ux5.x(null);
        this.I = new gr4(new si3(this, (byte) 2));
        this.J = new ArrayList();
        this.K = ux5.x(null);
        this.M = new z7(this, (byte) 5);
        this.Q = ux5.x(bool);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r1 != defpackage.zw.p) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r11, defpackage.ab0 r12, defpackage.ih1 r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.overlay.OverlayService.a(boolean, ab0, ih1, int, int):void");
    }

    public final void b(final xf2 xf2Var, final f44 f44Var, ih1 ih1Var, final int i) {
        int i2;
        ey3 ey3Var;
        pg1 pg1Var;
        ih1Var.e0(-888106005);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(xf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var.f(f44Var) : ih1Var.h(f44Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(this) ? 256 : 128;
        }
        if (!ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            ih1Var.X();
        } else {
            if (!xf2Var.V || xf2Var.Q == fb2.q || !((Boolean) this.B.getValue()).booleanValue()) {
                ey3Var = ih1Var.u();
                if (ey3Var != null) {
                    final byte b = 0;
                    pg1Var = new pg1(this) { // from class: xi3
                        public final /* synthetic */ OverlayService p;

                        {
                            this.p = this;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b2 = b;
                            t45 t45Var = t45.a;
                            int i3 = i;
                            f44 f44Var2 = f44Var;
                            xf2 xf2Var2 = xf2Var;
                            OverlayService overlayService = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            aj3 aj3Var = OverlayService.R;
                            switch (b2) {
                                case u42.s /* 0 */:
                                    overlayService.b(xf2Var2, f44Var2, ih1Var2, e44.Z(i3 | 1));
                                    break;
                                default:
                                    overlayService.b(xf2Var2, f44Var2, ih1Var2, e44.Z(i3 | 1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            d53 d53Var = d53.a;
            g53 d = th4.d(d53Var, 1.0f);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U2 = w70.U(ih1Var, d);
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
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new zd3((byte) 13);
                ih1Var.m0(P);
            }
            nb2.b(f44Var, (bg1) P, null, xf2Var.Q, Boolean.FALSE, false, (n74) this.H.getValue(), false, true, false, ih1Var, ((i2 >> 3) & 14) | 102785072, 676);
            ik4.a(ih1Var, th4.e(th4.d(d53Var, 1.0f), 60.0f));
            ih1Var.q(true);
        }
        ey3Var = ih1Var.u();
        if (ey3Var != null) {
            final byte b2 = 1;
            pg1Var = new pg1(this) { // from class: xi3
                public final /* synthetic */ OverlayService p;

                {
                    this.p = this;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b22 = b2;
                    t45 t45Var = t45.a;
                    int i3 = i;
                    f44 f44Var2 = f44Var;
                    xf2 xf2Var2 = xf2Var;
                    OverlayService overlayService = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    aj3 aj3Var = OverlayService.R;
                    switch (b22) {
                        case u42.s /* 0 */:
                            overlayService.b(xf2Var2, f44Var2, ih1Var2, e44.Z(i3 | 1));
                            break;
                        default:
                            overlayService.b(xf2Var2, f44Var2, ih1Var2, e44.Z(i3 | 1));
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    public final void c(xf2 xf2Var, ih1 ih1Var, int i) {
        int i2;
        int i3;
        ih1Var.e0(455391868);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = i | (ih1Var.h(xf2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(this) ? 32 : 16;
        }
        byte b2 = 1;
        byte b3 = 3;
        if (!ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            i3 = i;
            ih1Var.X();
        } else {
            if (!xf2Var.S || !xf2Var.W) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new vi3(this, xf2Var, i, b);
                    return;
                }
                return;
            }
            u85 k = dq1.k(g().f.h(), ((Boolean) this.Q.getValue()).booleanValue(), ((Boolean) g().g.getValue()).booleanValue() || ((Boolean) g().i.getValue()).booleanValue(), g().f().size() > 1, ih1Var);
            t85.a(g(), k, ih1Var, 0);
            boolean e = g().e();
            u85 u85Var = u85.o;
            if (e) {
                k = u85Var;
            }
            boolean z = k != u85Var;
            Boolean valueOf = Boolean.valueOf(z);
            boolean h = ih1Var.h(this) | ih1Var.g(z);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (h || P == g70Var) {
                P = new cj3(this, z, (ne0) null);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, valueOf);
            boolean h2 = ih1Var.h(this);
            Object P2 = ih1Var.P();
            if (h2 || P2 == g70Var) {
                P2 = new ui3(this, b2);
                ih1Var.m0(P2);
            }
            kp0.i(t45.a, (bg1) P2, ih1Var);
            s85 g = g();
            g.getClass();
            float g2 = g.g(b95.o);
            String d = ho4.d(2131756242, ih1Var);
            String d2 = ho4.d(2131756242, ih1Var);
            c81 c81Var = th4.c;
            boolean h3 = ih1Var.h(this);
            Object P3 = ih1Var.P();
            if (h3 || P3 == g70Var) {
                P3 = new ui3(this, b);
                ih1Var.m0(P3);
            }
            bg1 bg1Var = (bg1) P3;
            boolean h4 = ih1Var.h(this);
            Object P4 = ih1Var.P();
            if (h4 || P4 == g70Var) {
                P4 = new ui3(this, b3);
                ih1Var.m0(P4);
            }
            bg1 bg1Var2 = (bg1) P4;
            Boolean bool = (Boolean) this.F.getValue();
            bool.booleanValue();
            List f = g().f();
            s85 g3 = g();
            boolean f2 = ih1Var.f(g3);
            Object P5 = ih1Var.P();
            if (f2 || P5 == g70Var) {
                je jeVar = new je(0, g3, s85.class, "openPanel", "openPanel()V", 0, (byte) 27);
                ih1Var.m0(jeVar);
                P5 = jeVar;
            }
            zf1 zf1Var = (zf1) ((ah1) P5);
            s85 g4 = g();
            boolean f3 = ih1Var.f(g4);
            u85 u85Var2 = k;
            Object P6 = ih1Var.P();
            if (f3 || P6 == g70Var) {
                ql0 ql0Var = new ql0(1, g4, s85.class, "holdSwitch", "holdSwitch(Z)V", 0, (byte) 25);
                ih1Var.m0(ql0Var);
                P6 = ql0Var;
            }
            dq1.a(u85Var2, g2, d, d2, c81Var, bg1Var, bg1Var2, false, bool, f, zf1Var, (bg1) ((ah1) P6), ih1Var, 12607488, 0);
            i3 = i;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new vi3(this, xf2Var, i3, (byte) 3);
        }
    }

    @Override // defpackage.qh1
    public final Object d() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = new ec4(this);
                    }
                } finally {
                }
            }
        }
        return this.o.d();
    }

    public final void e(xf2 xf2Var, ih1 ih1Var, int i) {
        int i2;
        int i3;
        byte b;
        Object mg0Var;
        ne0 ne0Var;
        Boolean bool;
        Object dp0Var;
        qs1 qs1Var;
        Object obj;
        final OverlayService overlayService = this;
        ih1Var.e0(1185911153);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(xf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(overlayService) ? 32 : 16;
        }
        byte b3 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            boolean h = ih1Var.h(overlayService);
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (h || P == obj2) {
                P = new ui3(overlayService, b3);
                ih1Var.m0(P);
            }
            kp0.i(t45.a, (bg1) P, ih1Var);
            boolean z = xf2Var.S;
            boolean z2 = xf2Var.a;
            boolean z3 = z && xf2Var.W;
            final boolean z4 = overlayService.g().e() && z3;
            Object obj3 = (Context) ih1Var.j(e7.b);
            Boolean valueOf = Boolean.valueOf(z4);
            boolean h2 = ih1Var.h(overlayService) | ih1Var.g(z4) | ih1Var.h(obj3);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj2) {
                ne0Var = null;
                mg0Var = new mg0((Object) overlayService, z4, obj3, ne0Var, (byte) 6);
                ih1Var.m0(mg0Var);
            } else {
                mg0Var = P2;
                ne0Var = null;
            }
            kp0.n((pg1) mg0Var, ih1Var, valueOf);
            Boolean valueOf2 = Boolean.valueOf(z3);
            boolean g = ih1Var.g(z3) | ih1Var.h(overlayService);
            Object P3 = ih1Var.P();
            if (g || P3 == obj2) {
                P3 = new cj3(z3, overlayService, ne0Var);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, valueOf2);
            Object P4 = ih1Var.P();
            if (P4 == obj2) {
                P4 = overlayService.getMainExecutor();
                ih1Var.m0(P4);
            }
            Executor executor = (Executor) P4;
            executor.getClass();
            qs1 qs1Var2 = overlayService.P;
            boolean z5 = z4 && !z2;
            Object P5 = ih1Var.P();
            if (P5 == obj2) {
                P5 = ux5.x(Boolean.FALSE);
                ih1Var.m0(P5);
            }
            w83 w83Var = (w83) P5;
            Boolean valueOf3 = Boolean.valueOf(z5);
            boolean h3 = ih1Var.h(qs1Var2) | ih1Var.g(z5) | ih1Var.h(executor);
            Object P6 = ih1Var.P();
            if (h3 || P6 == obj2) {
                bool = valueOf3;
                dp0Var = new dp0(qs1Var2, z5, w83Var, executor, (ne0) null);
                qs1Var = qs1Var2;
                ih1Var.m0(dp0Var);
            } else {
                dp0Var = P6;
                bool = valueOf3;
                qs1Var = qs1Var2;
            }
            kp0.o(qs1Var, bool, (pg1) dp0Var, ih1Var);
            final int d0 = (z4 && ((Boolean) w83Var.getValue()).booleanValue() && !z2) ? ((tu0) ih1Var.j(qc0.h)).d0(V) : 0;
            Integer valueOf4 = Integer.valueOf(d0);
            boolean h4 = ih1Var.h(overlayService) | ih1Var.d(d0);
            Object P7 = ih1Var.P();
            if (h4 || P7 == obj2) {
                P7 = new eh2(overlayService, d0, ne0Var, (byte) 3);
                ih1Var.m0(P7);
            }
            kp0.n((pg1) P7, ih1Var, valueOf4);
            Object P8 = ih1Var.P();
            if (P8 == obj2) {
                P8 = new bj3();
                ih1Var.m0(P8);
            }
            Object obj4 = (bj3) P8;
            Object F = ux5.F(Boolean.valueOf(z2), ih1Var);
            Boolean valueOf5 = Boolean.valueOf(z4);
            boolean g2 = ih1Var.g(z4) | ih1Var.h(obj4) | ih1Var.f(F) | ih1Var.h(overlayService);
            Object P9 = ih1Var.P();
            if (g2 || P9 == obj2) {
                boolean z6 = z4;
                Object lbVar = new lb((byte) 4, obj4, (Object) this, F, z6);
                overlayService = this;
                obj = obj4;
                z4 = z6;
                ih1Var.m0(lbVar);
                P9 = lbVar;
            } else {
                obj = obj4;
            }
            kp0.i(valueOf5, (bg1) P9, ih1Var);
            boolean d = ih1Var.d(d0) | ih1Var.h(obj);
            Object P10 = ih1Var.P();
            if (d || P10 == obj2) {
                P10 = new nl0(d0, obj, b2);
                ih1Var.m0(P10);
            }
            kp0.t((zf1) P10, ih1Var);
            if (!z3) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new vi3(overlayService, xf2Var, i, b3);
                    return;
                }
                return;
            }
            ab0 I = d7.I(-746535551, new qg1() { // from class: wi3
                @Override // defpackage.qg1
                public final Object e(Object obj5, Object obj6, Object obj7) {
                    g70 g70Var;
                    si1 si1Var = (si1) obj5;
                    ih1 ih1Var2 = (ih1) obj6;
                    int intValue = ((Integer) obj7).intValue();
                    aj3 aj3Var = OverlayService.R;
                    si1Var.getClass();
                    byte b4 = 4;
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(si1Var) ? 4 : 2;
                    }
                    if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                        OverlayService overlayService2 = overlayService;
                        List f = overlayService2.g().f();
                        s85 g3 = overlayService2.g();
                        boolean f2 = ih1Var2.f(g3);
                        Object P11 = ih1Var2.P();
                        g70 g70Var2 = yb0.a;
                        if (f2 || P11 == g70Var2) {
                            g70Var = g70Var2;
                            P11 = new ql0(1, g3, s85.class, "levelOf", "levelOf(Lcom/siddastic/launcher/core/designsystem/component/VolumeStream;)F", 0, (byte) 26);
                            ih1Var2.m0(P11);
                        } else {
                            g70Var = g70Var2;
                        }
                        bg1 bg1Var = (bg1) ((ah1) P11);
                        boolean h5 = ih1Var2.h(overlayService2);
                        Object P12 = ih1Var2.P();
                        if (h5 || P12 == g70Var) {
                            P12 = new ri3(overlayService2, (byte) 3);
                            ih1Var2.m0(P12);
                        }
                        pg1 pg1Var = (pg1) P12;
                        s85 g4 = overlayService2.g();
                        boolean f3 = ih1Var2.f(g4);
                        Object P13 = ih1Var2.P();
                        if (f3 || P13 == g70Var) {
                            P13 = new ql0(1, g4, s85.class, "closePanel", "closePanel(Lcom/siddastic/launcher/core/designsystem/component/VolumePanelClose;)V", 0, (byte) 27);
                            ih1Var2.m0(P13);
                        }
                        bg1 bg1Var2 = (bg1) ((ah1) P13);
                        boolean h6 = ih1Var2.h(overlayService2);
                        Object P14 = ih1Var2.P();
                        if (h6 || P14 == g70Var) {
                            P14 = new ri3(overlayService2, b4);
                            ih1Var2.m0(P14);
                        }
                        g26.b(z4, f, bg1Var, pg1Var, bg1Var2, si1Var, null, (pg1) P14, d0 > 0, ih1Var2, (intValue << 15) & 458752, 64);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var);
            if (d0 > 0) {
                ih1Var.d0(-918901205);
                Object P11 = ih1Var.P();
                if (P11 == obj2) {
                    P11 = new el1();
                    ih1Var.m0(P11);
                }
                i3 = i;
                b = 1;
                kl1.a(mo1.q, (el1) P11, 0.0f, null, null, d7.I(-1464414224, new be4(I, (byte) 8), ih1Var), ih1Var, 196662, 28);
                ih1Var.q(false);
            } else {
                i3 = i;
                b = 1;
                ih1Var.d0(-918611386);
                I.e(U, ih1Var, 54);
                ih1Var.q(false);
            }
        } else {
            i3 = i;
            b = 1;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new vi3(overlayService, xf2Var, i3, b);
        }
    }

    public final x10 f() {
        x10 x10Var = this.v;
        if (x10Var != null) {
            return x10Var;
        }
        x92.g0("reports");
        throw null;
    }

    public final s85 g() {
        return (s85) this.I.getValue();
    }

    public final void h() {
        hj3 hj3Var = this.N;
        if (hj3Var == null) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        if (((Boolean) this.F.getValue()).booleanValue()) {
            hj3Var.f(b33.W(dq1.t * f), b33.W(dq1.u * f), 49, 0);
            return;
        }
        boolean z = getResources().getConfiguration().getLayoutDirection() == 1;
        int W = b33.W(dq1.r * f);
        float f2 = dq1.s * f;
        hj3Var.f(W, b33.W(f2), (z ? 8388611 : 8388613) | 48, b33.W((getResources().getDisplayMetrics().heightPixels * 0.34f) - (f2 / 2.0f)));
    }

    public final List i(Context context, WindowManager windowManager, f44 f44Var) {
        this.P = Build.VERSION.SDK_INT < 31 ? null : new qs1(windowManager);
        hj3 hj3Var = new hj3(context, windowManager, -2, new ui3(this, (byte) 5), null, new ab0(1865008275, true, new dm2(this, f44Var, (byte) 6)), 184);
        hj3 hj3Var2 = new hj3(context, windowManager, -1, null, null, new ab0(-2143356619, true, new ri3(this, (byte) 0)), 248);
        hj3 hj3Var3 = new hj3(context, windowManager, 0, null, null, new ab0(-1397967179, true, new ri3(this, (byte) 1)), 240);
        this.N = hj3Var3;
        h();
        hj3 hj3Var4 = new hj3(context, windowManager, -1, null, new si3(this, (byte) 0), new ab0(-43703358, true, new ri3(this, (byte) 2)), 120);
        this.O = hj3Var4;
        return w70.R(hj3Var, hj3Var2, hj3Var3, hj3Var4);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Object k24Var;
        ArrayList arrayList;
        int i;
        int i2;
        accessibilityEvent.getClass();
        try {
            k24Var = getWindows();
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        List<AccessibilityWindowInfo> list = (List) k24Var;
        if (list != null) {
            List<AccessibilityWindowInfo> list2 = list;
            arrayList = new ArrayList(w70.s(list2, 10));
            for (AccessibilityWindowInfo accessibilityWindowInfo : list2) {
                Rect rect = new Rect();
                accessibilityWindowInfo.getClass();
                accessibilityWindowInfo.getBoundsInScreen(rect);
                arrayList.add(new o74(accessibilityWindowInfo.getType(), rect.left, rect.top, rect.right, rect.bottom));
            }
        } else {
            arrayList = null;
        }
        int i3 = getResources().getDisplayMetrics().widthPixels;
        int h = this.G.h();
        boolean z = this.D;
        zw zwVar = zw.q;
        zw zwVar2 = zw.o;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (h < 1) {
                h = 1;
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    o74 o74Var = (o74) obj;
                    if (o74Var.a == 3 && (i = o74Var.c) < h && (i2 = o74Var.e) > 0 && i2 - i <= h * 3 && o74Var.d - o74Var.b >= i3 / 2) {
                        zwVar = zwVar2;
                        break;
                    }
                }
            }
            if (z) {
                zwVar = zw.p;
            }
        }
        if (zwVar == zwVar2) {
            this.D = true;
        }
        this.C.setValue(zwVar);
        if (accessibilityEvent.getEventType() != 32) {
            return;
        }
        u7 u7Var = this.u;
        if (u7Var == null) {
            x92.g0("access");
            throw null;
        }
        this.B.setValue(Boolean.valueOf(u7Var.e()));
        tm3 tm3Var = this.A;
        boolean booleanValue = ((Boolean) tm3Var.getValue()).booleanValue();
        CharSequence packageName = accessibilityEvent.getPackageName();
        String obj2 = packageName != null ? packageName.toString() : null;
        CharSequence className = accessibilityEvent.getClassName();
        String obj3 = className != null ? className.toString() : null;
        String packageName2 = getPackageName();
        packageName2.getClass();
        boolean z2 = (accessibilityEvent.getContentChangeTypes() & 56) != 0;
        if (obj2 != null && !obj2.equals("com.android.systemui") && !x92.j(obj3, "com.siddastic.launcher.overlay.OverlayWindow") && !z2) {
            booleanValue = obj2.equals(packageName2);
        }
        tm3Var.setValue(Boolean.valueOf(booleanValue));
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        this.F.setValue(Boolean.valueOf(configuration.orientation == 2));
        h();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.q) {
            this.q = true;
            on0 on0Var = ((mn0) ((fj3) d())).a;
            this.r = (gk2) on0Var.d.get();
            this.s = (x33) on0Var.B.get();
            this.t = (xb3) on0Var.r.get();
            this.u = on0Var.b();
            this.v = (x10) on0Var.s.get();
            this.w = (f74) on0Var.K.get();
            this.x = (y4) on0Var.D.get();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (f().c()) {
            f().d("Overlays service ended", null);
        }
        if (S == this) {
            S = null;
        }
        f74 f74Var = this.w;
        if (f74Var == null) {
            x92.g0("screenLock");
            throw null;
        }
        f74Var.a = null;
        s85 g = g();
        g.getClass();
        g.b(new ox1(g, (byte) 1));
        if (this.L) {
            try {
                unregisterReceiver(this.M);
            } catch (Throwable unused) {
            }
        }
        int i = 0;
        this.L = false;
        n63.l(this.y, null);
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hj3) obj).d();
        }
        this.J.clear();
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
        s85 g = g();
        zm4 zm4Var = g.l;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        g.l = null;
        g.g.setValue(Boolean.FALSE);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final boolean onKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (!this.J.isEmpty()) {
            byte b = 1;
            if (!g().e() || keyEvent.getKeyCode() != 4) {
                xf2 xf2Var = (xf2) this.z.getValue();
                if (xf2Var != null && xf2Var.S && xf2Var.W && !((Boolean) this.A.getValue()).booleanValue()) {
                    s85 g = g();
                    int keyCode = keyEvent.getKeyCode();
                    g.getClass();
                    if (keyCode != 24 && keyCode != 25) {
                        return false;
                    }
                    if (g().k) {
                        s85 g2 = g();
                        c23 c23Var = g2.a;
                        if (c23Var != null) {
                            g2.b(new o85(g2, c23Var, b));
                            return false;
                        }
                    } else {
                        int action = keyEvent.getAction();
                        if (action != 0) {
                            if (action == 1) {
                                s85 g3 = g();
                                int keyCode2 = keyEvent.getKeyCode();
                                g3.getClass();
                                if (keyCode2 != 24 && keyCode2 != 25) {
                                    return true;
                                }
                                zm4 zm4Var = g3.l;
                                if (zm4Var != null) {
                                    zm4Var.e(null);
                                }
                                g3.l = null;
                                g3.g.setValue(Boolean.FALSE);
                                return true;
                            }
                        } else if (keyEvent.getRepeatCount() == 0) {
                            g().d(keyEvent.getKeyCode(), this.y);
                        }
                    }
                }
            } else if (keyEvent.getAction() == 1) {
                g().c(w85.q);
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        r3 = r3.getWindowInsets();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        r0 = r0.getCurrentWindowMetrics();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
    
        r0 = r0.getWindowInsets();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01e7, code lost:
    
        r0 = new defpackage.i62(r11, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f2, code lost:
    
        if (r0 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01f4, code lost:
    
        r16.N = null;
        r16.O = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0200, code lost:
    
        if (f().c() == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0202, code lost:
    
        f().d("Overlays' windows refused by Android", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x020b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x020e, code lost:
    
        if (r0.a <= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0218, code lost:
    
        if (f().c() == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x021a, code lost:
    
        f().d("Overlays' windows through the service's own window manager", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0223, code lost:
    
        defpackage.a80.k0(r16.J, (java.lang.Iterable) r0.b);
        r0 = g();
        r2 = r0.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0232, code lost:
    
        if (r2 != null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0235, code lost:
    
        r0.b(new defpackage.o85(r0, r2, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0240, code lost:
    
        if (r16.L != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0242, code lost:
    
        r0 = r16.M;
        r2 = new android.content.IntentFilter();
        r2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        r2.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        defpackage.o35.V(r16, r0, r2, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0257, code lost:
    
        r16.L = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0259, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d9 A[LOOP:3: B:98:0x01d3->B:100:0x01d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onServiceConnected() {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.overlay.OverlayService.onServiceConnected():void");
    }
}
