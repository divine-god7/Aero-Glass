package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ui6 implements cm6 {
    public static volatile ui6 U;
    public final mr6 A;
    public final e36 B;
    public final cs6 C;
    public final String D;
    public na6 E;
    public hv6 F;
    public dx5 G;
    public yd6 H;
    public qe6 I;
    public lw5 J;
    public Boolean L;
    public long M;
    public volatile Boolean N;
    public volatile boolean O;
    public int P;
    public int Q;
    public final long S;
    public final long T;
    public final Context o;
    public final boolean p;
    public final av6 q;
    public final aw5 r;
    public final zg6 s;
    public final gf6 t;
    public final xb6 u;
    public final vd6 v;
    public final vy6 w;
    public final fe6 x;
    public final av6 y;
    public final ld6 z;
    public boolean K = false;
    public final AtomicInteger R = new AtomicInteger(0);

    public ui6(zm6 zm6Var) {
        Context context;
        long currentTimeMillis;
        long elapsedRealtime;
        boolean z = false;
        Context context2 = zm6Var.a;
        av6 av6Var = new av6((byte) 27);
        this.q = av6Var;
        nr6.a = av6Var;
        this.o = context2;
        this.p = zm6Var.e;
        this.N = zm6Var.b;
        this.D = zm6Var.h;
        byte b = 1;
        this.O = true;
        if (ex6.b == null) {
            Object obj = ex6.a;
            synchronized (obj) {
                try {
                    if (ex6.b == null) {
                        synchronized (obj) {
                            zv6 zv6Var = ex6.b;
                            Context applicationContext = context2.getApplicationContext();
                            if (applicationContext == null) {
                                applicationContext = context2;
                            }
                            if (zv6Var != null) {
                                if (zv6Var.a != applicationContext) {
                                }
                            }
                            if (zv6Var != null) {
                                Iterator it = bw6.a.values().iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                                rx6.a();
                            }
                            ex6.b = new zv6(applicationContext, eg6.a(new f7(applicationContext)));
                            ex6.c.incrementAndGet();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
        this.y = av6.r;
        ju6 ju6Var = new ju6(context2, gt6.a, ah.a, gt1.c);
        String concat = "com.google.android.gms.measurement#".concat(String.valueOf(context2.getPackageName()));
        ls4 b2 = ls4.b();
        b2.d = new c23(concat, new String[0], (byte) 29);
        ju6Var.b(0, b2.a());
        AtomicReference atomicReference = ow6.j;
        if (atomicReference.get() == null) {
            try {
                context = context2.getApplicationContext();
            } catch (NullPointerException unused) {
                ow6.b();
                ms6.b(Level.WARNING, (Executor) ow6.l.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                context = null;
            }
            if (context != null) {
                while (!atomicReference.compareAndSet(null, context) && atomicReference.get() == null) {
                }
            }
        }
        Long l = zm6Var.f;
        if (l != null) {
            currentTimeMillis = l.longValue();
        } else {
            this.y.getClass();
            currentTimeMillis = System.currentTimeMillis();
        }
        this.S = currentTimeMillis;
        Long l2 = zm6Var.g;
        if (l2 != null) {
            elapsedRealtime = l2.longValue();
        } else {
            this.y.getClass();
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.T = elapsedRealtime;
        aw5 aw5Var = new aw5(this);
        aw5Var.r = y57.D;
        this.r = aw5Var;
        zg6 zg6Var = new zg6(this);
        zg6Var.U();
        this.s = zg6Var;
        gf6 gf6Var = new gf6(this);
        gf6Var.U();
        this.t = gf6Var;
        vy6 vy6Var = new vy6(this);
        vy6Var.U();
        this.w = vy6Var;
        this.x = new fe6(new qs1(zm6Var, this));
        this.B = new e36(this);
        ld6 ld6Var = new ld6(this);
        ld6Var.T();
        this.z = ld6Var;
        mr6 mr6Var = new mr6(this);
        mr6Var.T();
        this.A = mr6Var;
        vd6 vd6Var = new vd6(this);
        vd6Var.T();
        this.v = vd6Var;
        cs6 cs6Var = new cs6(this);
        ((ui6) cs6Var.o).P++;
        cs6Var.U();
        this.C = cs6Var;
        xb6 xb6Var = new xb6(this);
        xb6Var.U();
        this.u = xb6Var;
        n36 n36Var = zm6Var.d;
        boolean z2 = n36Var == null || n36Var.p == 0;
        if (this.o.getApplicationContext() instanceof Application) {
            l(mr6Var);
            if (((ui6) mr6Var.o).o.getApplicationContext() instanceof Application) {
                Application application = (Application) ((ui6) mr6Var.o).o.getApplicationContext();
                x76 x76Var = mr6Var.q;
                if (x76Var == null) {
                    x76Var = new x76(mr6Var, b);
                    mr6Var.q = x76Var;
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(x76Var);
                    application.registerActivityLifecycleCallbacks(mr6Var.q);
                    gf6 gf6Var2 = ((ui6) mr6Var.o).t;
                    m(gf6Var2);
                    gf6Var2.B.a("Registered activity lifecycle callback");
                }
            }
        } else {
            m(gf6Var);
            gf6Var.w.a("Application context is not an Application");
        }
        xb6Var.b0(new m30(this, zm6Var, z, (byte) 13));
    }

    public static ui6 c(Context context, n36 n36Var, Long l, Long l2) {
        Bundle bundle;
        if (n36Var != null) {
            Bundle bundle2 = n36Var.r;
            n36Var = new n36(n36Var.o, n36Var.p, n36Var.q, bundle2, null);
        }
        o35.t(context);
        o35.t(context.getApplicationContext());
        if (U == null) {
            synchronized (ui6.class) {
                try {
                    if (U == null) {
                        U = new ui6(new zm6(context, n36Var, l, l2));
                    }
                } finally {
                }
            }
        } else if (n36Var != null && (bundle = n36Var.r) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            o35.t(U);
            U.N = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        o35.t(U);
        return U;
    }

    public static final void j(u56 u56Var) {
        if (u56Var != null) {
            return;
        }
        kp.w("Component not created");
    }

    public static final void k(ur5 ur5Var) {
        if (ur5Var != null) {
            return;
        }
        kp.w("Component not created");
    }

    public static final void l(e86 e86Var) {
        if (e86Var == null) {
            kp.w("Component not created");
        } else {
            if (e86Var.p) {
                return;
            }
            kp.w("Component not initialized: ".concat(String.valueOf(e86Var.getClass())));
        }
    }

    public static final void m(yl6 yl6Var) {
        if (yl6Var == null) {
            kp.w("Component not created");
        } else {
            if (yl6Var.p) {
                return;
            }
            kp.w("Component not initialized: ".concat(String.valueOf(yl6Var.getClass())));
        }
    }

    @Override // defpackage.cm6
    public final av6 a() {
        return this.q;
    }

    @Override // defpackage.cm6
    public final av6 b() {
        return this.y;
    }

    @Override // defpackage.cm6
    public final gf6 d() {
        gf6 gf6Var = this.t;
        m(gf6Var);
        return gf6Var;
    }

    @Override // defpackage.cm6
    public final xb6 e() {
        xb6 xb6Var = this.u;
        m(xb6Var);
        return xb6Var;
    }

    @Override // defpackage.cm6
    public final Context f() {
        return this.o;
    }

    public final boolean g() {
        return h() == 0;
    }

    public final int h() {
        xb6 xb6Var = this.u;
        m(xb6Var);
        xb6Var.G();
        aw5 aw5Var = this.r;
        if (aw5Var.e0()) {
            return 1;
        }
        m(xb6Var);
        xb6Var.G();
        if (!this.O) {
            return 8;
        }
        zg6 zg6Var = this.s;
        k(zg6Var);
        zg6Var.G();
        Boolean valueOf = zg6Var.W().contains("measurement_enabled") ? Boolean.valueOf(zg6Var.W().getBoolean("measurement_enabled", true)) : null;
        if (valueOf != null) {
            return valueOf.booleanValue() ? 0 : 3;
        }
        av6 av6Var = ((ui6) aw5Var.o).q;
        Boolean d0 = aw5Var.d0("firebase_analytics_collection_enabled");
        return d0 != null ? d0.booleanValue() ? 0 : 4 : (this.N == null || this.N.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r7.M) > 1000) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            r7 = this;
            boolean r0 = r7.K
            r1 = 0
            if (r0 == 0) goto L96
            xb6 r0 = r7.u
            m(r0)
            r0.G()
            java.lang.Boolean r0 = r7.L
            av6 r2 = r7.y
            if (r0 == 0) goto L35
            long r3 = r7.M
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L35
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L8f
            r2.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r7.M
            long r3 = r3 - r5
            long r3 = java.lang.Math.abs(r3)
            r5 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8f
        L35:
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r7.M = r2
            vy6 r0 = r7.w
            k(r0)
            java.lang.String r2 = "android.permission.INTERNET"
            boolean r2 = r0.q0(r2)
            if (r2 == 0) goto L75
            java.lang.String r2 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r2 = r0.q0(r2)
            if (r2 == 0) goto L75
            android.content.Context r2 = r7.o
            qn0 r3 = defpackage.nl5.a(r2)
            boolean r3 = r3.c()
            r4 = 1
            if (r3 != 0) goto L74
            aw5 r3 = r7.r
            boolean r3 = r3.T()
            if (r3 != 0) goto L74
            boolean r3 = defpackage.vy6.S0(r2)
            if (r3 == 0) goto L75
            boolean r2 = defpackage.vy6.o0(r2)
            if (r2 == 0) goto L75
        L74:
            r1 = r4
        L75:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r7.L = r2
            if (r1 == 0) goto L8f
            yd6 r1 = r7.q()
            java.lang.String r1 = r1.Y()
            boolean r0 = r0.a0(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.L = r0
        L8f:
            java.lang.Boolean r7 = r7.L
            boolean r7 = r7.booleanValue()
            return r7
        L96:
            java.lang.String r7 = "AppMeasurement is not initialized"
            defpackage.kp.w(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui6.i():boolean");
    }

    public final na6 n() {
        l(this.E);
        return this.E;
    }

    public final hv6 o() {
        l(this.F);
        return this.F;
    }

    public final dx5 p() {
        m(this.G);
        return this.G;
    }

    public final yd6 q() {
        l(this.H);
        return this.H;
    }

    public final qe6 r() {
        j(this.I);
        return this.I;
    }
}
