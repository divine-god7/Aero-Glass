package com.siddastic.launcher;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import androidx.core.content.FileProvider;
import com.siddastic.launcher.HomeActivity;
import defpackage.a06;
import defpackage.a22;
import defpackage.b32;
import defpackage.b80;
import defpackage.bg1;
import defpackage.c23;
import defpackage.c3;
import defpackage.cs3;
import defpackage.d3;
import defpackage.d7;
import defpackage.dw1;
import defpackage.dx4;
import defpackage.eb6;
import defpackage.et2;
import defpackage.ey3;
import defpackage.f44;
import defpackage.f85;
import defpackage.fi1;
import defpackage.fv0;
import defpackage.g53;
import defpackage.gc5;
import defpackage.gk2;
import defpackage.gr4;
import defpackage.gx2;
import defpackage.ih1;
import defpackage.io3;
import defpackage.j47;
import defpackage.jf2;
import defpackage.jw6;
import defpackage.k5;
import defpackage.k8;
import defpackage.kc5;
import defpackage.kl1;
import defpackage.kp;
import defpackage.kp0;
import defpackage.ks3;
import defpackage.l14;
import defpackage.la0;
import defpackage.la3;
import defpackage.la5;
import defpackage.m70;
import defpackage.me2;
import defpackage.mo1;
import defpackage.mw1;
import defpackage.n;
import defpackage.n63;
import defpackage.nb2;
import defpackage.ne0;
import defpackage.o3;
import defpackage.o85;
import defpackage.ot2;
import defpackage.ov1;
import defpackage.ox1;
import defpackage.pg1;
import defpackage.pl6;
import defpackage.q12;
import defpackage.q72;
import defpackage.qd5;
import defpackage.qh1;
import defpackage.qm3;
import defpackage.rd5;
import defpackage.s85;
import defpackage.sd5;
import defpackage.se1;
import defpackage.sg3;
import defpackage.sy1;
import defpackage.sz1;
import defpackage.t45;
import defpackage.t57;
import defpackage.td5;
import defpackage.tm3;
import defpackage.u42;
import defpackage.u7;
import defpackage.ud5;
import defpackage.uj1;
import defpackage.uv1;
import defpackage.ux5;
import defpackage.v55;
import defpackage.vf0;
import defpackage.w70;
import defpackage.w83;
import defpackage.w85;
import defpackage.wd2;
import defpackage.wt6;
import defpackage.wv1;
import defpackage.x10;
import defpackage.x33;
import defpackage.x7;
import defpackage.x92;
import defpackage.xb3;
import defpackage.xf2;
import defpackage.xk;
import defpackage.xu2;
import defpackage.xv1;
import defpackage.y02;
import defpackage.y4;
import defpackage.y84;
import defpackage.ya5;
import defpackage.yb0;
import defpackage.yd5;
import defpackage.z2;
import defpackage.z7;
import defpackage.zf1;
import defpackage.zm4;
import defpackage.zn;
import defpackage.zv1;
import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class HomeActivity extends la0 implements qh1 {
    public static final /* synthetic */ int J0 = 0;
    public final gr4 A0;
    public final gr4 B0;
    public final y84 C0;
    public final qm3 D0;
    public final qm3 E0;
    public final qm3 F0;
    public final tm3 G0;
    public final sz1 H0;
    public long I0;
    public volatile z2 J;
    public final Object K = new Object();
    public boolean L = false;
    public final q72 M;
    public la5 N;
    public gk2 O;
    public dx4 P;
    public u7 Q;
    public y02 R;
    public gc5 S;
    public q12 T;
    public kc5 U;
    public fv0 V;
    public x33 W;
    public xb3 X;
    public yd5 Y;
    public k8 Z;
    public k8 a0;
    public x10 b0;
    public io3 c0;
    public jf2 d0;
    public y4 e0;
    public final gr4 f0;
    public final gr4 g0;
    public final o3 h0;
    public final z7 i0;
    public zn j0;
    public sg3 k0;
    public q72 l0;
    public c23 m0;
    public l14 n0;
    public gx2 o0;
    public et2 p0;
    public ya5 q0;
    public k5 r0;
    public la3 s0;
    public f44 t0;
    public final o3 u0;
    public final tm3 v0;
    public final tm3 w0;
    public final o3 x0;
    public final b32 y0;
    public final wd2 z0;

    public HomeActivity() {
        final byte b = 0;
        j(new ov1(this));
        this.M = new q72((bg1) new uv1(this, b));
        final byte b2 = 1;
        this.f0 = new gr4(new wv1(this, b2));
        final byte b3 = 2;
        this.g0 = new gr4(new wv1(this, b3));
        this.h0 = m(new c3(this) { // from class: bw1
            public final /* synthetic */ HomeActivity p;

            {
                this.p = this;
            }

            @Override // defpackage.c3
            public final void b(Object obj) {
                ud5 ud5Var;
                byte b4 = b;
                HomeActivity homeActivity = this.p;
                b3 b3Var = (b3) obj;
                switch (b4) {
                    case u42.s /* 0 */:
                        int i = HomeActivity.J0;
                        b3Var.getClass();
                        if (b3Var.o != -1) {
                            homeActivity.u().a(t57.B());
                            homeActivity.z().c();
                            return;
                        }
                        return;
                    case 1:
                        int i2 = HomeActivity.J0;
                        b3Var.getClass();
                        f44 f44Var = homeActivity.t0;
                        if (f44Var == null) {
                            x92.g0("widgetAdder");
                            throw null;
                        }
                        if (b3Var.o == -1) {
                            ud5Var = f44Var.k();
                        } else {
                            f44Var.cancel();
                            ud5Var = rd5.a;
                        }
                        homeActivity.t(ud5Var);
                        return;
                    default:
                        int i3 = HomeActivity.J0;
                        b3Var.getClass();
                        homeActivity.u().a(t57.w(ro3.t, b3Var.o == -1, 12));
                        return;
                }
            }
        }, new d3((byte) 6));
        this.i0 = new z7(this, b3);
        byte b4 = 5;
        this.u0 = m(new c3(this) { // from class: bw1
            public final /* synthetic */ HomeActivity p;

            {
                this.p = this;
            }

            @Override // defpackage.c3
            public final void b(Object obj) {
                ud5 ud5Var;
                byte b42 = b2;
                HomeActivity homeActivity = this.p;
                b3 b3Var = (b3) obj;
                switch (b42) {
                    case u42.s /* 0 */:
                        int i = HomeActivity.J0;
                        b3Var.getClass();
                        if (b3Var.o != -1) {
                            homeActivity.u().a(t57.B());
                            homeActivity.z().c();
                            return;
                        }
                        return;
                    case 1:
                        int i2 = HomeActivity.J0;
                        b3Var.getClass();
                        f44 f44Var = homeActivity.t0;
                        if (f44Var == null) {
                            x92.g0("widgetAdder");
                            throw null;
                        }
                        if (b3Var.o == -1) {
                            ud5Var = f44Var.k();
                        } else {
                            f44Var.cancel();
                            ud5Var = rd5.a;
                        }
                        homeActivity.t(ud5Var);
                        return;
                    default:
                        int i3 = HomeActivity.J0;
                        b3Var.getClass();
                        homeActivity.u().a(t57.w(ro3.t, b3Var.o == -1, 12));
                        return;
                }
            }
        }, new d3(b4));
        this.v0 = ux5.x(null);
        Boolean bool = Boolean.FALSE;
        this.w0 = ux5.x(bool);
        this.x0 = m(new c3(this) { // from class: bw1
            public final /* synthetic */ HomeActivity p;

            {
                this.p = this;
            }

            @Override // defpackage.c3
            public final void b(Object obj) {
                ud5 ud5Var;
                byte b42 = b3;
                HomeActivity homeActivity = this.p;
                b3 b3Var = (b3) obj;
                switch (b42) {
                    case u42.s /* 0 */:
                        int i = HomeActivity.J0;
                        b3Var.getClass();
                        if (b3Var.o != -1) {
                            homeActivity.u().a(t57.B());
                            homeActivity.z().c();
                            return;
                        }
                        return;
                    case 1:
                        int i2 = HomeActivity.J0;
                        b3Var.getClass();
                        f44 f44Var = homeActivity.t0;
                        if (f44Var == null) {
                            x92.g0("widgetAdder");
                            throw null;
                        }
                        if (b3Var.o == -1) {
                            ud5Var = f44Var.k();
                        } else {
                            f44Var.cancel();
                            ud5Var = rd5.a;
                        }
                        homeActivity.t(ud5Var);
                        return;
                    default:
                        int i3 = HomeActivity.J0;
                        b3Var.getClass();
                        homeActivity.u().a(t57.w(ro3.t, b3Var.o == -1, 12));
                        return;
                }
            }
        }, new d3(b4));
        this.y0 = new b32();
        this.z0 = new wd2();
        this.A0 = new gr4(new wv1(this, (byte) 3));
        this.B0 = new gr4(new wv1(this, (byte) 4));
        this.C0 = new y84();
        this.D0 = new qm3(0);
        this.E0 = new qm3(0);
        this.F0 = new qm3(0);
        this.G0 = ux5.x(bool);
        this.H0 = new sz1();
    }

    public static void s(HomeActivity homeActivity, String str, String str2, File file, int i) {
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        Uri uri = null;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        if (file != null) {
            uri = FileProvider.b(0, homeActivity, homeActivity.getPackageName() + ".reports").c(file);
        }
        PackageManager packageManager = homeActivity.getPackageManager();
        packageManager.getClass();
        try {
            homeActivity.startActivity(wt6.a(packageManager, str, str2, uri));
            me2Var = me2Var2;
        } catch (ActivityNotFoundException unused) {
            me2Var = me2.p;
        } catch (AndroidRuntimeException | SecurityException unused2) {
        }
        if (me2Var != me2Var2) {
            b32 b32Var = homeActivity.y0;
            String string = homeActivity.getString(2131755045);
            string.getClass();
            b32Var.a(string, true);
        }
    }

    public final s85 A() {
        return (s85) this.B0.getValue();
    }

    public final gc5 B() {
        gc5 gc5Var = this.S;
        if (gc5Var != null) {
            return gc5Var;
        }
        x92.g0("widgets");
        throw null;
    }

    public final void C(String str) {
        if (v().c()) {
            v().d("Home " + str + ", " + j47.a(this), null);
        }
    }

    public final void D(Bundle bundle) {
        super.onCreate(bundle);
        r().b();
    }

    public final void E() {
        super.onDestroy();
        se1 se1Var = r().s;
        if (se1Var != null) {
            se1Var.p = null;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        xk.a(this);
    }

    @Override // defpackage.qh1
    public final Object d() {
        return r().d();
    }

    @Override // defpackage.la0, defpackage.yu1
    public final f85 e() {
        return u42.v(this, super.e());
    }

    public final void n(xf2 xf2Var, b80 b80Var, xf2 xf2Var2, xf2 xf2Var3, ot2 ot2Var, sy1 sy1Var, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1Var.e0(-1458116604);
        int i2 = i | (ih1Var.h(xf2Var) ? 4 : 2) | (ih1Var.f(b80Var) ? 32 : 16) | (ih1Var.h(xf2Var2) ? 256 : 128) | (ih1Var.h(xf2Var3) ? 2048 : 1024) | (ih1Var.f(ot2Var) ? 16384 : 8192) | (ih1Var.h(this) ? 8388608 : 4194304);
        if (ih1Var.U(i2 & 1, (4793491 & i2) != 4793490)) {
            w70.c(xf2Var, b80Var, d7.I(-2076790421, new vf0((Object) ot2Var, (Object) this, (Object) xf2Var2, (Object) xf2Var3, (Object) sy1Var, (Object) zf1Var, (byte) 2), ih1Var), ih1Var, (i2 & 14) | 384 | (i2 & 112), 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new uj1(this, xf2Var, b80Var, xf2Var2, xf2Var3, ot2Var, sy1Var, zf1Var, i);
        }
    }

    public final void o(g53 g53Var, boolean z, boolean z2, zf1 zf1Var, ih1 ih1Var, int i) {
        ey3 u;
        zv1 zv1Var;
        ih1Var.e0(-30429029);
        int i2 = i | (ih1Var.f(g53Var) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024) | (ih1Var.h(this) ? 16384 : 8192);
        byte b = 1;
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            Object[] objArr = new Object[0];
            boolean h = ih1Var.h(this);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (h || P == obj) {
                P = new xv1(this, b);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) ux5.C(objArr, (zf1) P, ih1Var, 0);
            boolean f = ((i2 & 896) == 256) | ih1Var.f(w83Var) | ih1Var.h(this);
            Object P2 = ih1Var.P();
            ne0 ne0Var = null;
            if (f || P2 == obj) {
                P2 = new n(this, z2, w83Var, (ne0) null);
                ih1Var.m0(P2);
            }
            t45 t45Var = t45.a;
            kp0.n((pg1) P2, ih1Var, t45Var);
            boolean h2 = ih1Var.h(this);
            Object P3 = ih1Var.P();
            if (h2 || P3 == obj) {
                P3 = new dw1(this, ne0Var, b);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, t45Var);
            nb2.a(6, ih1Var, true);
            xf2 xf2Var = (xf2) u42.l(y().c, ih1Var, 0, 7).getValue();
            if (xf2Var == null) {
                u = ih1Var.u();
                if (u != null) {
                    zv1Var = new zv1(this, g53Var, z, z2, zf1Var, i, (byte) 1);
                    u.d = zv1Var;
                }
                return;
            }
            mo1 T = kp0.T(xf2Var.b, xf2Var.a, ih1Var);
            kl1.a(T, kl1.b(T, false, false, ih1Var, 0, 14), 0.0f, null, null, d7.I(1411780366, new zv1(this, g53Var, zf1Var, z, z2), ih1Var), ih1Var, 196608, 28);
        } else {
            ih1Var.X();
        }
        u = ih1Var.u();
        if (u != null) {
            zv1Var = new zv1(this, g53Var, z, z2, zf1Var, i, (byte) 3);
            u.d = zv1Var;
        }
    }

    @Override // defpackage.la0, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ud5 ud5Var;
        if (i != 4271) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        f44 f44Var = this.t0;
        if (f44Var == null) {
            x92.g0("widgetAdder");
            throw null;
        }
        if (i2 == -1) {
            ud5Var = f44Var.z();
        } else {
            f44Var.cancel();
            ud5Var = rd5.a;
        }
        t(ud5Var);
    }

    @Override // defpackage.la0, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        this.M.q(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022a  */
    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.HomeActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        a22.a(this);
        unregisterReceiver(this.i0);
        ks3 z = z();
        eb6 eb6Var = z.a;
        cs3 cs3Var = z.i;
        synchronized (eb6Var) {
            a06 a06Var = eb6Var.b;
            synchronized (a06Var) {
                a06Var.a.t("unregisterListener", new Object[0]);
                a06Var.d.remove(cs3Var);
                a06Var.a();
            }
        }
        s85 A = A();
        A.getClass();
        A.b(new ox1(A, (byte) 1));
        B().r();
        E();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        byte b = 1;
        if (!jw6.a(i, keyEvent)) {
            xf2 xf2Var = (xf2) y().c.o.getValue();
            if (xf2Var != null && xf2Var.S) {
                A().getClass();
                if (i == 24 || i == 25) {
                    if (A().k) {
                        s85 A = A();
                        c23 c23Var = A.a;
                        if (c23Var != null) {
                            A.b(new o85(A, c23Var, b));
                        }
                        return super.onKeyDown(i, keyEvent);
                    }
                    if (keyEvent.getRepeatCount() == 0) {
                        A().d(i, n63.w(this));
                    }
                }
            }
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (A().k == false) goto L18;
     */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyUp(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            r6.getClass()
            boolean r0 = defpackage.jw6.a(r5, r6)
            r1 = 1
            if (r0 == 0) goto Lb
            goto L47
        Lb:
            s85 r0 = r4.A()
            r0.getClass()
            r2 = 24
            if (r5 == r2) goto L1a
            r2 = 25
            if (r5 != r2) goto L48
        L1a:
            zm4 r2 = r0.l
            r3 = 0
            if (r2 == 0) goto L22
            r2.e(r3)
        L22:
            r0.l = r3
            tm3 r0 = r0.g
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.setValue(r2)
            gk2 r0 = r4.y()
            ay3 r0 = r0.c
            in4 r0 = r0.o
            java.lang.Object r0 = r0.getValue()
            xf2 r0 = (defpackage.xf2) r0
            if (r0 == 0) goto L48
            boolean r0 = r0.S
            if (r0 != r1) goto L48
            s85 r0 = r4.A()
            boolean r0 = r0.k
            if (r0 != 0) goto L48
        L47:
            return r1
        L48:
            boolean r4 = super.onKeyUp(r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.HomeActivity.onKeyUp(int, android.view.KeyEvent):boolean");
    }

    @Override // defpackage.la0, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        fi1 fi1Var = (fi1) this.A0.getValue();
        xf2 xf2Var = (xf2) y().c.o.getValue();
        fi1Var.c(intent, xf2Var != null && xf2Var.M);
        boolean hasWindowFocus = hasWindowFocus();
        if (x92.j(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.HOME")) {
            qm3 qm3Var = this.D0;
            qm3Var.i(qm3Var.h() + 1);
            boolean z = (intent.getFlags() & 4194304) != 0;
            if (hasWindowFocus && !z) {
                qm3 qm3Var2 = this.E0;
                qm3Var2.i(qm3Var2.h() + 1);
            }
        }
        if (intent.getBooleanExtra("com.siddastic.launcher.ADD_TODAY_WIDGET", false)) {
            this.G0.setValue(Boolean.TRUE);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C("paused");
        if (this.I0 > 0 && SystemClock.uptimeMillis() - this.I0 < 1500) {
            sz1 sz1Var = this.H0;
            sz1Var.c = true;
            qm3 qm3Var = sz1Var.a;
            sz1Var.d = false;
            qm3Var.i(qm3Var.h() + 1);
        }
        this.I0 = 0L;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C("resumed");
        sz1 sz1Var = this.H0;
        boolean z = sz1Var.c;
        qm3 qm3Var = sz1Var.b;
        byte b = 0;
        if (z) {
            sz1Var.c = false;
            qm3Var.i(qm3Var.h() + 1);
        }
        ne0 ne0Var = null;
        kp0.M(n63.w(this), null, new mw1(this, ne0Var, b), 3);
        kp0.M(n63.w(this), null, new m70(this, ne0Var, (byte) 2), 3);
    }

    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        f44 f44Var = this.t0;
        if (f44Var != null) {
            f44Var.E(bundle);
        } else {
            x92.g0("widgetAdder");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        C("started");
        B().p();
        byte b = 1;
        u().b(v55.G, x().b() ? xu2.a(this, true) ? "running" : "refused" : "off");
        kp0.M(n63.w(this), null, new mw1(this, null, b), 3);
        x().a();
        et2 et2Var = this.p0;
        if (et2Var != null) {
            et2Var.b();
        } else {
            x92.g0("listenerWatch");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        C("stopped");
        A().c(w85.r);
        B().e();
        ((fi1) this.A0.getValue()).a();
        sz1 sz1Var = this.H0;
        if (sz1Var.c) {
            sz1Var.d = true;
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C(z ? "focused" : "unfocused");
        if (z) {
            return;
        }
        s85 A = A();
        zm4 zm4Var = A.l;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        A.l = null;
        A.g.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (defpackage.kp0.Z(r12, r2, r0) == r11) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r13 == r11) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.ne0 r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.ew1
            if (r0 == 0) goto L13
            r0 = r13
            ew1 r0 = (defpackage.ew1) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            ew1 r0 = new ew1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.t
            int r1 = r0.v
            r6 = 0
            r8 = 3
            r9 = 2
            r10 = 1
            bi0 r11 = defpackage.bi0.o
            if (r1 == 0) goto L47
            if (r1 == r10) goto L3f
            if (r1 == r9) goto L35
            if (r1 != r8) goto L2e
            defpackage.u42.R(r13)
            return r13
        L2e:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            r12 = 0
            return r12
        L35:
            boolean r1 = r0.s
            long r2 = r0.r
            defpackage.u42.R(r13)
            r4 = r2
            r3 = r12
            goto L86
        L3f:
            long r1 = r0.r
            defpackage.u42.R(r13)
            r3 = r12
            r4 = r1
            goto L64
        L47:
            defpackage.u42.R(r13)
            long r4 = java.lang.System.currentTimeMillis()
            lq0 r13 = defpackage.vw0.a
            bq0 r13 = defpackage.bq0.q
            fw1 r2 = new fw1
            r7 = 1
            r3 = r12
            r2.<init>(r3, r4, r6, r7)
            r0.r = r4
            r0.v = r10
            java.lang.Object r13 = defpackage.kp0.Z(r13, r2, r0)
            if (r13 != r11) goto L64
            goto La5
        L64:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
            if (r1 != 0) goto L6f
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L6f:
            lq0 r12 = defpackage.vw0.a
            bq0 r12 = defpackage.bq0.q
            fw1 r2 = new fw1
            r7 = 0
            r2.<init>(r3, r4, r6, r7)
            r0.r = r4
            r0.s = r1
            r0.v = r9
            java.lang.Object r12 = defpackage.kp0.Z(r12, r2, r0)
            if (r12 != r11) goto L86
            goto La5
        L86:
            y4 r12 = r3.u()
            c5 r13 = defpackage.t57.y()
            r12.a(r13)
            gr4 r12 = r3.g0
            java.lang.Object r12 = r12.getValue()
            bs3 r12 = (defpackage.bs3) r12
            r0.r = r4
            r0.s = r1
            r0.v = r8
            java.lang.Object r12 = r12.a(r3, r0)
            if (r12 != r11) goto La6
        La5:
            return r11
        La6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.HomeActivity.p(ne0):java.lang.Object");
    }

    public final void q() {
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        u7 u7Var = this.Q;
        if (u7Var == null) {
            x92.g0("defaultHome");
            throw null;
        }
        Intent f = u7Var.f();
        if (f == null) {
            return;
        }
        u().a(t57.k());
        try {
            this.x0.X(f);
            me2Var = me2Var2;
        } catch (ActivityNotFoundException unused) {
            me2Var = me2.p;
        } catch (AndroidRuntimeException | SecurityException unused2) {
        }
        if (me2Var == me2Var2 || pl6.c(this, new Intent("android.settings.HOME_SETTINGS")) == me2Var2) {
            return;
        }
        pl6.c(this, new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"));
    }

    public final z2 r() {
        if (this.J == null) {
            synchronized (this.K) {
                try {
                    if (this.J == null) {
                        this.J = new z2(this);
                    }
                } finally {
                }
            }
        }
        return this.J;
    }

    public final void t(ud5 ud5Var) {
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        boolean z = ud5Var instanceof qd5;
        rd5 rd5Var = rd5.a;
        ne0 ne0Var = null;
        if (z) {
            try {
                this.u0.X(((qd5) ud5Var).a());
                me2Var = me2Var2;
            } catch (ActivityNotFoundException unused) {
                me2Var = me2.p;
            } catch (AndroidRuntimeException | SecurityException unused2) {
            }
            if (me2Var != me2Var2) {
                f44 f44Var = this.t0;
                if (f44Var == null) {
                    x92.g0("widgetAdder");
                    throw null;
                }
                f44Var.cancel();
                t(rd5Var);
                return;
            }
            return;
        }
        if (!(ud5Var instanceof td5)) {
            if (ud5Var instanceof sd5) {
                kp0.M(n63.w(this), null, new x7(ud5Var, this, ne0Var, (byte) 7), 3);
                return;
            } else {
                if (ud5Var.equals(rd5Var)) {
                    return;
                }
                kp.r();
                return;
            }
        }
        if (B().m(this, ((td5) ud5Var).a(), 4271)) {
            return;
        }
        f44 f44Var2 = this.t0;
        if (f44Var2 == null) {
            x92.g0("widgetAdder");
            throw null;
        }
        f44Var2.cancel();
        t(rd5Var);
    }

    public final y4 u() {
        y4 y4Var = this.e0;
        if (y4Var != null) {
            return y4Var;
        }
        x92.g0("analytics");
        throw null;
    }

    public final x10 v() {
        x10 x10Var = this.b0;
        if (x10Var != null) {
            return x10Var;
        }
        x92.g0("bugReports");
        throw null;
    }

    public final y02 w() {
        y02 y02Var = this.R;
        if (y02Var != null) {
            return y02Var;
        }
        x92.g0("home");
        throw null;
    }

    public final gx2 x() {
        gx2 gx2Var = this.o0;
        if (gx2Var != null) {
            return gx2Var;
        }
        x92.g0("lockScreen");
        throw null;
    }

    public final gk2 y() {
        gk2 gk2Var = this.O;
        if (gk2Var != null) {
            return gk2Var;
        }
        x92.g0("settings");
        throw null;
    }

    public final ks3 z() {
        return (ks3) this.f0.getValue();
    }
}
