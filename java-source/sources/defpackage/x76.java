package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x76 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ x76(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[Catch: all -> 0x0028, RuntimeException -> 0x002c, TryCatch #1 {RuntimeException -> 0x002c, blocks: (B:3:0x0009, B:5:0x0019, B:7:0x001f, B:12:0x004a, B:15:0x0051, B:19:0x0063, B:23:0x0070, B:27:0x002f, B:29:0x0036, B:31:0x0042), top: B:2:0x0009, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(defpackage.s36 r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.p
            mr6 r0 = (defpackage.mr6) r0
            java.lang.Object r0 = r0.o
            r1 = r0
            ui6 r1 = (defpackage.ui6) r1
            gf6 r0 = r1.t     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ui6.m(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            af6 r0 = r0.B     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            java.lang.String r2 = "onActivityCreated"
            r0.a(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            android.content.Intent r0 = r9.q     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r0 == 0) goto L7e
            android.net.Uri r2 = r0.getData()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r2 == 0) goto L2f
            boolean r3 = r2.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r3 != 0) goto L26
            goto L2f
        L26:
            r5 = r2
            goto L48
        L28:
            r0 = move-exception
            r8 = r0
            goto L94
        L2c:
            r0 = move-exception
            r8 = r0
            goto L87
        L2f:
            android.os.Bundle r2 = r0.getExtras()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r3 = 0
            if (r2 == 0) goto L47
            java.lang.String r4 = "com.android.vending.referral_url"
            java.lang.String r2 = r2.getString(r4)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r4 != 0) goto L47
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            goto L26
        L47:
            r5 = r3
        L48:
            if (r5 == 0) goto L7e
            boolean r2 = r5.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r2 != 0) goto L51
            goto L7e
        L51:
            vy6 r2 = r1.w     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ui6.k(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            boolean r0 = defpackage.vy6.Z0(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r0 == 0) goto L60
            java.lang.String r0 = "gs"
        L5e:
            r6 = r0
            goto L63
        L60:
            java.lang.String r0 = "auto"
            goto L5e
        L63:
            java.lang.String r0 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r10 != 0) goto L6e
            r0 = 1
        L6c:
            r4 = r0
            goto L70
        L6e:
            r0 = 0
            goto L6c
        L70:
            xb6 r0 = r1.u     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ui6.m(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            sn6 r2 = new sn6     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r0.b0(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
        L7e:
            ld6 r8 = r1.z
            defpackage.ui6.l(r8)
            r8.b0(r9, r10)
            return
        L87:
            gf6 r0 = r1.t     // Catch: java.lang.Throwable -> L28
            defpackage.ui6.m(r0)     // Catch: java.lang.Throwable -> L28
            af6 r0 = r0.t     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "Throwable caught in onActivityCreated"
            r0.b(r8, r2)     // Catch: java.lang.Throwable -> L28
            goto L7e
        L94:
            ld6 r0 = r1.z
            defpackage.ui6.l(r0)
            r0.b0(r9, r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x76.c(s36, android.os.Bundle):void");
    }

    public void d(s36 s36Var) {
        ld6 ld6Var = ((ui6) ((mr6) this.p).o).z;
        ui6.l(ld6Var);
        synchronized (ld6Var.z) {
            try {
                if (Objects.equals(ld6Var.u, s36Var)) {
                    ld6Var.u = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((ui6) ld6Var.o).r.f0()) {
            ld6Var.t.remove(Integer.valueOf(s36Var.o));
        }
    }

    public void e(s36 s36Var) {
        ui6 ui6Var = (ui6) ((mr6) this.p).o;
        ld6 ld6Var = ui6Var.z;
        ui6.l(ld6Var);
        synchronized (ld6Var.z) {
            ld6Var.y = false;
            ld6Var.v = true;
        }
        ui6 ui6Var2 = (ui6) ld6Var.o;
        ui6Var2.y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (ui6Var2.r.f0()) {
            nc6 X = ld6Var.X(s36Var);
            ld6Var.r = ld6Var.q;
            ld6Var.q = null;
            xb6 xb6Var = ui6Var2.u;
            ui6.m(xb6Var);
            xb6Var.b0(new ed6(ld6Var, X, elapsedRealtime));
        } else {
            ld6Var.q = null;
            xb6 xb6Var2 = ui6Var2.u;
            ui6.m(xb6Var2);
            xb6Var2.b0(new m06(ld6Var, elapsedRealtime));
        }
        vd6 vd6Var = ui6Var.v;
        ui6.l(vd6Var);
        ui6 ui6Var3 = (ui6) vd6Var.o;
        ui6Var3.y.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        xb6 xb6Var3 = ui6Var3.u;
        ui6.m(xb6Var3);
        xb6Var3.b0(new pd6(vd6Var, elapsedRealtime2, (byte) 1));
    }

    public void f(s36 s36Var) {
        ui6 ui6Var = (ui6) ((mr6) this.p).o;
        vd6 vd6Var = ui6Var.v;
        ui6.l(vd6Var);
        ui6 ui6Var2 = (ui6) vd6Var.o;
        ui6Var2.y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xb6 xb6Var = ui6Var2.u;
        ui6.m(xb6Var);
        xb6Var.b0(new pd6(vd6Var, elapsedRealtime, (byte) 0));
        ld6 ld6Var = ui6Var.z;
        ui6.l(ld6Var);
        Object obj = ld6Var.z;
        synchronized (obj) {
            try {
                ld6Var.y = true;
                if (!Objects.equals(s36Var, ld6Var.u)) {
                    synchronized (obj) {
                        ld6Var.u = s36Var;
                        ld6Var.v = false;
                        ui6 ui6Var3 = (ui6) ld6Var.o;
                        if (ui6Var3.r.f0()) {
                            ld6Var.w = null;
                            xb6 xb6Var2 = ui6Var3.u;
                            ui6.m(xb6Var2);
                            xb6Var2.b0(new yc6(ld6Var, (byte) 1));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ui6 ui6Var4 = (ui6) ld6Var.o;
        if (!ui6Var4.r.f0()) {
            ld6Var.q = ld6Var.w;
            xb6 xb6Var3 = ui6Var4.u;
            ui6.m(xb6Var3);
            xb6Var3.b0(new yc6(ld6Var, (byte) 0));
            return;
        }
        ld6Var.V(s36Var.p, ld6Var.X(s36Var), false);
        e36 e36Var = ((ui6) ld6Var.o).B;
        ui6.j(e36Var);
        ui6 ui6Var5 = (ui6) e36Var.o;
        ui6Var5.y.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        xb6 xb6Var4 = ui6Var5.u;
        ui6.m(xb6Var4);
        xb6Var4.b0(new m06(e36Var, elapsedRealtime2));
    }

    public void g(s36 s36Var, Bundle bundle) {
        nc6 nc6Var;
        ld6 ld6Var = ((ui6) ((mr6) this.p).o).z;
        ui6.l(ld6Var);
        if (!((ui6) ld6Var.o).r.f0() || bundle == null || (nc6Var = (nc6) ld6Var.t.get(Integer.valueOf(s36Var.o))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", nc6Var.c);
        bundle2.putString("name", nc6Var.a);
        bundle2.putString("referrer_name", nc6Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new x36(this, bundle, s36.b(activity)));
                break;
            default:
                c(s36.b(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new k76(this, s36.b(activity), (byte) 4));
                break;
            default:
                d(s36.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new k76(this, s36.b(activity), (byte) 2));
                break;
            default:
                e(s36.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new k76(this, s36.b(activity), (byte) 1));
                break;
            default:
                f(s36.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.o) {
            case u42.s /* 0 */:
                s36 b = s36.b(activity);
                l16 l16Var = new l16();
                ((a86) this.p).a(new x36(this, b, l16Var));
                Bundle b2 = l16Var.b(50L);
                if (b2 != null) {
                    bundle.putAll(b2);
                    break;
                }
                break;
            default:
                g(s36.b(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new k76(this, s36.b(activity), (byte) 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((a86) this.p).a(new k76(this, s36.b(activity), (byte) 3));
                break;
        }
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }
}
