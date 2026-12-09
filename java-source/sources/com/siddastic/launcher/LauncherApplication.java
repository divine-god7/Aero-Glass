package com.siddastic.launcher;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import com.siddastic.launcher.overlay.OverlayService;
import defpackage.af2;
import defpackage.aj3;
import defpackage.bq0;
import defpackage.cn0;
import defpackage.cp;
import defpackage.et2;
import defpackage.gk2;
import defpackage.gp;
import defpackage.gx2;
import defpackage.h9;
import defpackage.i02;
import defpackage.io3;
import defpackage.iz1;
import defpackage.je;
import defpackage.jq1;
import defpackage.kc5;
import defpackage.ko0;
import defpackage.kp0;
import defpackage.l91;
import defpackage.la1;
import defpackage.la5;
import defpackage.lo0;
import defpackage.lq0;
import defpackage.m04;
import defpackage.md5;
import defpackage.me0;
import defpackage.n63;
import defpackage.ne0;
import defpackage.o35;
import defpackage.on0;
import defpackage.qh1;
import defpackage.s10;
import defpackage.ue2;
import defpackage.v10;
import defpackage.ve2;
import defpackage.vo;
import defpackage.vw0;
import defpackage.we2;
import defpackage.x10;
import defpackage.x92;
import defpackage.xa5;
import defpackage.xe2;
import defpackage.xk;
import defpackage.xn;
import defpackage.y02;
import defpackage.ya1;
import defpackage.ya5;
import defpackage.ye2;
import defpackage.yg;
import defpackage.ze2;
import defpackage.zw1;
import java.io.File;
import java.lang.Thread;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class LauncherApplication extends Application implements qh1 {
    public static final /* synthetic */ int D = 0;
    public l91 A;
    public x10 B;
    public s10 C;
    public boolean o = false;
    public final vo p = new vo(new m04(this, (byte) 12));
    public final me0 q;
    public la5 r;
    public gk2 s;
    public io3 t;
    public final ye2 u;
    public gp v;
    public y02 w;
    public ya5 x;
    public gx2 y;
    public et2 z;

    public LauncherApplication() {
        me0 e = n63.e();
        this.q = new me0(e.o.l(new xe2(this)));
        this.u = ye2.v;
    }

    public final gk2 a() {
        gk2 gk2Var = this.s;
        if (gk2Var != null) {
            return gk2Var;
        }
        x92.g0("settings");
        throw null;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(xk.i(context));
    }

    public final void b() {
        if (!this.o) {
            this.o = true;
            on0 on0Var = (on0) ((af2) this.p.d());
            this.r = (la5) on0Var.c.get();
            this.s = (gk2) on0Var.d.get();
            this.t = (io3) on0Var.e.get();
            this.v = (gp) on0Var.g.get();
            this.w = (y02) on0Var.p.get();
            this.x = (ya5) on0Var.q.get();
            this.y = (gx2) on0Var.t.get();
            this.z = (et2) on0Var.u.get();
            this.A = (l91) on0Var.v.get();
            this.B = (x10) on0Var.s.get();
            this.C = (s10) on0Var.x.get();
        }
        super.onCreate();
    }

    @Override // defpackage.qh1
    public final Object d() {
        return this.p.d();
    }

    @Override // android.app.Application
    public final void onCreate() {
        b();
        x10 x10Var = this.B;
        ne0 ne0Var = null;
        if (x10Var == null) {
            x92.g0("bugReports");
            throw null;
        }
        boolean c = x10Var.c();
        byte b = 0;
        byte b2 = 2;
        me0 me0Var = this.q;
        if (c) {
            final x10 x10Var2 = this.B;
            if (x10Var2 == null) {
                x92.g0("bugReports");
                throw null;
            }
            me0Var.getClass();
            x10Var2.e = me0Var;
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t10
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    String str = "CRASH on " + thread.getName();
                    x10 x10Var3 = x10.this;
                    x10Var3.d(str, th);
                    try {
                        a81.U(new File(x10Var3.c, "crashed"), ko4.Q(500, th.toString()));
                    } catch (Throwable unused) {
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
            kp0.M(me0Var, x10Var2.b, new v10(x10Var2, null, (byte) 0), 2);
        }
        s10 s10Var = this.C;
        if (s10Var == null) {
            x92.g0("bugReportSections");
            throw null;
        }
        s10Var.d(me0Var);
        if ((getApplicationInfo().flags & 2) != 0 && !x92.j(Build.FINGERPRINT, "robolectric")) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().penaltyDeath().build());
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectAll().penaltyLog().build());
            iz1 iz1Var = new iz1(new Handler(Looper.getMainLooper()), (byte) 6);
            zw1 zw1Var = new zw1((byte) 6);
            ze2 ze2Var = ze2.v;
            new yg(iz1Var, zw1Var, new jq1((byte) 22)).start();
        }
        lq0 lq0Var = vw0.a;
        byte b3 = 1;
        kp0.M(me0Var, lq0Var, new lo0(b2, ne0Var, b3), 2);
        la5 la5Var = this.r;
        if (la5Var == null) {
            x92.g0("wallpapers");
            throw null;
        }
        xn xnVar = new xn(la5Var, ne0Var, b2);
        byte b4 = 3;
        kp0.M(me0Var, null, xnVar, 3);
        gp gpVar = this.v;
        if (gpVar == null) {
            x92.g0("apps");
            throw null;
        }
        kp0.M(me0Var, null, new cp(gpVar, ne0Var, b3), 3);
        kp0.M(me0Var, null, new cp(gpVar, ne0Var, b2), 3);
        kp0.M(me0Var, null, new cp(gpVar, ne0Var, b4), 3);
        y02 y02Var = this.w;
        if (y02Var == null) {
            x92.g0("home");
            throw null;
        }
        ya1 ya1Var = new ya1(a().b, (byte) 3);
        kp0.M(me0Var, null, new cn0(y02Var, null), 3);
        kp0.M(me0Var, null, new xn(y02Var, ne0Var, b3), 3);
        kp0.M(me0Var, null, new i02(y02Var, ne0Var, b3), 3);
        md5 md5Var = y02Var.h;
        if (md5Var != null) {
            kp0.M(me0Var, null, new h9(y02Var, md5Var, ne0Var, (byte) 8), 3);
        }
        kc5 kc5Var = y02Var.g;
        if (kc5Var != null) {
            kp0.M(me0Var, null, new h9(y02Var, kc5Var, ne0Var, (byte) 9), 3);
        }
        kp0.M(me0Var, null, new i02(y02Var, ne0Var, b2), 3);
        kp0.M(me0Var, null, new la1(y02Var, ya1Var, ne0Var, b3), 3);
        ya5 ya5Var = this.x;
        if (ya5Var == null) {
            x92.g0("shuffler");
            throw null;
        }
        o35.V(ya5Var.a, new xa5(me0Var, ya5Var), new IntentFilter("android.intent.action.USER_PRESENT"), null, 4);
        kp0.M(me0Var, null, new ko0(ya5Var, ne0Var, b4), 3);
        kp0.M(me0Var, null, new we2(this, ne0Var, b), 3);
        kp0.M(me0Var, null, new we2(this, ne0Var, b3), 3);
        kp0.M(me0Var, null, new we2(this, ne0Var, b2), 3);
        bq0 bq0Var = bq0.q;
        kp0.M(me0Var, bq0Var, new ue2(this, ne0Var, b3), 2);
        gx2 gx2Var = this.y;
        if (gx2Var == null) {
            x92.g0("lockScreen");
            throw null;
        }
        gx2Var.e(me0Var);
        et2 et2Var = this.z;
        if (et2Var == null) {
            x92.g0("listenerWatch");
            throw null;
        }
        et2Var.c(me0Var);
        io3 io3Var = this.t;
        if (io3Var == null) {
            x92.g0("paymentGuard");
            throw null;
        }
        aj3 aj3Var = OverlayService.R;
        io3Var.c(new je((byte) 23));
        io3 io3Var2 = this.t;
        if (io3Var2 == null) {
            x92.g0("paymentGuard");
            throw null;
        }
        io3Var2.d(new je((byte) 24));
        kp0.M(me0Var, bq0Var, new ve2(this, ne0Var, b3), 2);
        kp0.M(me0Var, lq0Var, new ue2(this, ne0Var, b), 2);
        kp0.M(me0Var, bq0Var, new ve2(this, ne0Var, b), 2);
    }
}
