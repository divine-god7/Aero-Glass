package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import defpackage.aw5;
import defpackage.c26;
import defpackage.c96;
import defpackage.dw0;
import defpackage.e36;
import defpackage.en6;
import defpackage.ey5;
import defpackage.ge5;
import defpackage.gf6;
import defpackage.in6;
import defpackage.jc3;
import defpackage.k26;
import defpackage.k32;
import defpackage.k36;
import defpackage.kp;
import defpackage.ld6;
import defpackage.le6;
import defpackage.lx5;
import defpackage.m30;
import defpackage.mn6;
import defpackage.mo6;
import defpackage.mr6;
import defpackage.n36;
import defpackage.nc6;
import defpackage.o35;
import defpackage.qo6;
import defpackage.r16;
import defpackage.rx5;
import defpackage.s26;
import defpackage.s36;
import defpackage.sm6;
import defpackage.sn6;
import defpackage.uh6;
import defpackage.ui6;
import defpackage.vy6;
import defpackage.x37;
import defpackage.x76;
import defpackage.xb6;
import defpackage.xc6;
import defpackage.xp;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AppMeasurementDynamiteService extends r16 {
    public ui6 d;
    public final xp e;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.d = null;
        this.e = new xp(0);
    }

    public final void b() {
        if (this.d != null) {
            return;
        }
        kp.w("Attempting to perform action before initialize.");
    }

    @Override // defpackage.u16
    public void beginAdUnitExposure(String str, long j) {
        b();
        e36 e36Var = this.d.B;
        ui6.j(e36Var);
        e36Var.S(str, j);
    }

    public final void c(String str, c26 c26Var) {
        b();
        vy6 vy6Var = this.d.w;
        ui6.k(vy6Var);
        vy6Var.H0(str, c26Var);
    }

    @Override // defpackage.u16
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.j0(str, str2, bundle);
    }

    @Override // defpackage.u16
    public void clearMeasurementEnabled(long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.S();
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        Object obj = null;
        xb6Var.b0(new m30(mr6Var, obj, false, (byte) 16));
    }

    @Override // defpackage.u16
    public void endAdUnitExposure(String str, long j) {
        b();
        e36 e36Var = this.d.B;
        ui6.j(e36Var);
        e36Var.T(str, j);
    }

    @Override // defpackage.u16
    public void generateEventId(c26 c26Var) {
        b();
        vy6 vy6Var = this.d.w;
        ui6.k(vy6Var);
        long U0 = vy6Var.U0();
        b();
        vy6 vy6Var2 = this.d.w;
        ui6.k(vy6Var2);
        vy6Var2.I0(c26Var, U0);
    }

    @Override // defpackage.u16
    public void getAppInstanceId(c26 c26Var) {
        b();
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        xb6Var.b0(new uh6(this, c26Var, (byte) 0));
    }

    @Override // defpackage.u16
    public void getCachedAppInstanceId(c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        c((String) mr6Var.u.get(), c26Var);
    }

    @Override // defpackage.u16
    public void getConditionalUserProperties(String str, String str2, c26 c26Var) {
        b();
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        xb6Var.b0(new ge5((byte) 5, this, c26Var, str, str2, false));
    }

    @Override // defpackage.u16
    public void getCurrentScreenClass(c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        ld6 ld6Var = ((ui6) mr6Var.o).z;
        ui6.l(ld6Var);
        nc6 nc6Var = ld6Var.q;
        c(nc6Var != null ? nc6Var.b : null, c26Var);
    }

    @Override // defpackage.u16
    public void getCurrentScreenName(c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        ld6 ld6Var = ((ui6) mr6Var.o).z;
        ui6.l(ld6Var);
        nc6 nc6Var = ld6Var.q;
        c(nc6Var != null ? nc6Var.a : null, c26Var);
    }

    @Override // defpackage.u16
    public void getGmpAppId(c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        c(mr6Var.k0(), c26Var);
    }

    @Override // defpackage.u16
    public void getMaxUserProperties(String str, c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        o35.q(str);
        aw5 aw5Var = ((ui6) mr6Var.o).r;
        b();
        vy6 vy6Var = this.d.w;
        ui6.k(vy6Var);
        vy6Var.J0(c26Var, 25);
    }

    @Override // defpackage.u16
    public void getSessionId(c26 c26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new m30(mr6Var, c26Var));
    }

    @Override // defpackage.u16
    public void getTestFlag(c26 c26Var, int i) {
        b();
        if (i == 0) {
            vy6 vy6Var = this.d.w;
            ui6.k(vy6Var);
            mr6 mr6Var = this.d.A;
            ui6.l(mr6Var);
            AtomicReference atomicReference = new AtomicReference();
            xb6 xb6Var = ((ui6) mr6Var.o).u;
            ui6.m(xb6Var);
            vy6Var.H0((String) xb6Var.c0(atomicReference, 15000L, "String test flag value", new mo6(mr6Var, atomicReference, (byte) 1)), c26Var);
            return;
        }
        if (i == 1) {
            vy6 vy6Var2 = this.d.w;
            ui6.k(vy6Var2);
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            xb6 xb6Var2 = ((ui6) mr6Var2.o).u;
            ui6.m(xb6Var2);
            vy6Var2.I0(c26Var, ((Long) xb6Var2.c0(atomicReference2, 15000L, "long test flag value", new mo6(mr6Var2, atomicReference2, (byte) 2))).longValue());
            return;
        }
        if (i == 2) {
            vy6 vy6Var3 = this.d.w;
            ui6.k(vy6Var3);
            mr6 mr6Var3 = this.d.A;
            ui6.l(mr6Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            xb6 xb6Var3 = ((ui6) mr6Var3.o).u;
            ui6.m(xb6Var3);
            double doubleValue = ((Double) xb6Var3.c0(atomicReference3, 15000L, "double test flag value", new mo6(mr6Var3, atomicReference3, (byte) 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                c26Var.r(bundle);
                return;
            } catch (RemoteException e) {
                gf6 gf6Var = ((ui6) vy6Var3.o).t;
                ui6.m(gf6Var);
                gf6Var.w.b(e, "Error returning double value to wrapper");
                return;
            }
        }
        if (i == 3) {
            vy6 vy6Var4 = this.d.w;
            ui6.k(vy6Var4);
            mr6 mr6Var4 = this.d.A;
            ui6.l(mr6Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            xb6 xb6Var4 = ((ui6) mr6Var4.o).u;
            ui6.m(xb6Var4);
            vy6Var4.J0(c26Var, ((Integer) xb6Var4.c0(atomicReference4, 15000L, "int test flag value", new mo6(mr6Var4, atomicReference4, (byte) 3))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        vy6 vy6Var5 = this.d.w;
        ui6.k(vy6Var5);
        mr6 mr6Var5 = this.d.A;
        ui6.l(mr6Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        xb6 xb6Var5 = ((ui6) mr6Var5.o).u;
        ui6.m(xb6Var5);
        vy6Var5.L0(c26Var, ((Boolean) xb6Var5.c0(atomicReference5, 15000L, "boolean test flag value", new mo6(mr6Var5, atomicReference5, (byte) 0))).booleanValue());
    }

    @Override // defpackage.u16
    public void getUserProperties(String str, String str2, boolean z, c26 c26Var) {
        b();
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        xb6Var.b0(new sn6(this, c26Var, str, str2, z));
    }

    @Override // defpackage.u16
    public void initForTests(Map map) {
        b();
    }

    @Override // defpackage.u16
    @Deprecated
    public void initialize(k32 k32Var, n36 n36Var, long j) {
        ui6 ui6Var = this.d;
        if (ui6Var != null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.a("Attempting to initialize multiple times");
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) jc3.L(k32Var);
        o35.t(context);
        ui6 c = ui6.c(context, n36Var, Long.valueOf(j), null);
        this.d = c;
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        xb6 xb6Var = c.u;
        ui6.m(xb6Var);
        xb6Var.b0(new le6(this, c, elapsedRealtime2));
    }

    @Override // defpackage.u16
    public void initializeWithElapsedTime(k32 k32Var, n36 n36Var, long j, long j2) {
        ui6 ui6Var = this.d;
        if (ui6Var != null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.a("Attempting to initialize multiple times");
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) jc3.L(k32Var);
        o35.t(context);
        ui6 c = ui6.c(context, n36Var, Long.valueOf(j), Long.valueOf(j2));
        this.d = c;
        if (c.r.b0(null, xc6.l1) && c.r.b0(null, xc6.S0)) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            xb6 xb6Var = c.u;
            ui6.m(xb6Var);
            xb6Var.b0(new le6(c, elapsedRealtime2));
        }
    }

    @Override // defpackage.u16
    public void isDataCollectionEnabled(c26 c26Var) {
        b();
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        xb6Var.b0(new uh6(this, c26Var, (byte) 1));
    }

    @Override // defpackage.u16
    @Deprecated
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        b();
        ui6 ui6Var = this.d;
        try {
            if (ui6Var.r.b0(null, xc6.h1)) {
                xb6 xb6Var = ui6Var.u;
                ui6.m(xb6Var);
                xb6Var.b0(new dw0((Object) ui6Var, (byte) 15));
            }
        } catch (IllegalStateException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Failed to record legacy logEvent diagnostic");
        }
        mr6 mr6Var = ui6Var.A;
        ui6.l(mr6Var);
        mr6Var.a0(str, str2, bundle, z, z2, j, 0L);
    }

    @Override // defpackage.u16
    public void logEventAndBundle(String str, String str2, Bundle bundle, c26 c26Var, long j) {
        b();
        o35.q(str2);
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", "auto");
        ey5 ey5Var = new ey5(str2, new rx5(bundle2), "auto", j, 0L);
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        xb6Var.b0(new ge5((byte) 1, this, c26Var, ey5Var, str, false));
    }

    @Override // defpackage.u16
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.a0(str, str2, bundle, z, z2, j, j2);
    }

    @Override // defpackage.u16
    public void logHealthData(int i, String str, k32 k32Var, k32 k32Var2, k32 k32Var3) {
        b();
        Object L = k32Var == null ? null : jc3.L(k32Var);
        Object L2 = k32Var2 == null ? null : jc3.L(k32Var2);
        Object L3 = k32Var3 != null ? jc3.L(k32Var3) : null;
        gf6 gf6Var = this.d.t;
        ui6.m(gf6Var);
        gf6Var.W(i, true, false, str, L, L2, L3);
    }

    @Override // defpackage.u16
    public void onActivityCreated(k32 k32Var, Bundle bundle, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityCreatedByScionActivityInfo(s36.b(activity), bundle, j);
    }

    @Override // defpackage.u16
    public void onActivityCreatedByScionActivityInfo(s36 s36Var, Bundle bundle, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        x76 x76Var = mr6Var.q;
        if (x76Var != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
            x76Var.c(s36Var, bundle);
        }
    }

    @Override // defpackage.u16
    public void onActivityDestroyed(k32 k32Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityDestroyedByScionActivityInfo(s36.b(activity), j);
    }

    @Override // defpackage.u16
    public void onActivityDestroyedByScionActivityInfo(s36 s36Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        x76 x76Var = mr6Var.q;
        if (x76Var != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
            x76Var.d(s36Var);
        }
    }

    @Override // defpackage.u16
    public void onActivityPaused(k32 k32Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityPausedByScionActivityInfo(s36.b(activity), j);
    }

    @Override // defpackage.u16
    public void onActivityPausedByScionActivityInfo(s36 s36Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        x76 x76Var = mr6Var.q;
        if (x76Var != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
            x76Var.e(s36Var);
        }
    }

    @Override // defpackage.u16
    public void onActivityResumed(k32 k32Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityResumedByScionActivityInfo(s36.b(activity), j);
    }

    @Override // defpackage.u16
    public void onActivityResumedByScionActivityInfo(s36 s36Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        x76 x76Var = mr6Var.q;
        if (x76Var != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
            x76Var.f(s36Var);
        }
    }

    @Override // defpackage.u16
    public void onActivitySaveInstanceState(k32 k32Var, c26 c26Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivitySaveInstanceStateByScionActivityInfo(s36.b(activity), c26Var, j);
    }

    @Override // defpackage.u16
    public void onActivitySaveInstanceStateByScionActivityInfo(s36 s36Var, c26 c26Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        x76 x76Var = mr6Var.q;
        Bundle bundle = new Bundle();
        if (x76Var != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
            x76Var.g(s36Var, bundle);
        }
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = this.d.t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // defpackage.u16
    public void onActivityStarted(k32 k32Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityStartedByScionActivityInfo(s36.b(activity), j);
    }

    @Override // defpackage.u16
    public void onActivityStartedByScionActivityInfo(s36 s36Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        if (mr6Var.q != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
        }
    }

    @Override // defpackage.u16
    public void onActivityStopped(k32 k32Var, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        onActivityStoppedByScionActivityInfo(s36.b(activity), j);
    }

    @Override // defpackage.u16
    public void onActivityStoppedByScionActivityInfo(s36 s36Var, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        if (mr6Var.q != null) {
            mr6 mr6Var2 = this.d.A;
            ui6.l(mr6Var2);
            mr6Var2.u0();
        }
    }

    @Override // defpackage.u16
    public void performAction(Bundle bundle, c26 c26Var, long j) {
        b();
        c26Var.r(null);
    }

    @Override // defpackage.u16
    public void registerOnMeasurementEventListener(s26 s26Var) {
        Object obj;
        b();
        xp xpVar = this.e;
        synchronized (xpVar) {
            try {
                obj = (sm6) xpVar.get(Integer.valueOf(s26Var.e()));
                if (obj == null) {
                    obj = new x37(this, s26Var);
                    xpVar.put(Integer.valueOf(s26Var.e()), obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.S();
        if (mr6Var.s.add(obj)) {
            return;
        }
        gf6 gf6Var = ((ui6) mr6Var.o).t;
        ui6.m(gf6Var);
        gf6Var.w.a("OnEventListener already registered");
    }

    @Override // defpackage.u16
    @Deprecated
    public void resetAnalyticsData(long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.u.set(null);
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new mn6(mr6Var, j, (byte) 1));
    }

    @Override // defpackage.u16
    public void resetAnalyticsDataWithElapsedTime(long j, long j2) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.u.set(null);
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new mn6(mr6Var, j, (byte) 1));
    }

    @Override // defpackage.u16
    public void retrieveAndUploadBatches(k26 k26Var) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.Y(new m30((Object) this, (Object) k26Var, (byte) 29));
    }

    @Override // defpackage.u16
    public void setConditionalUserProperty(Bundle bundle, long j) {
        b();
        ui6 ui6Var = this.d;
        if (bundle == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Conditional user property must not be null");
        } else {
            mr6 mr6Var = ui6Var.A;
            ui6.l(mr6Var);
            mr6Var.i0(bundle, j);
        }
    }

    @Override // defpackage.u16
    public void setConsentThirdParty(Bundle bundle, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        ui6 ui6Var = (ui6) mr6Var.o;
        if (ui6Var.r.b0(null, xc6.j1)) {
            c96 c96Var = c96.c;
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!c96.d.contains(it.next())) {
                    xb6 xb6Var = ui6Var.u;
                    ui6.m(xb6Var);
                    xb6Var.b0(new in6(mr6Var, (byte) 4));
                    break;
                }
            }
        }
        mr6Var.v0(bundle, -20, j);
    }

    @Override // defpackage.u16
    public void setCurrentScreen(k32 k32Var, String str, String str2, long j) {
        b();
        Activity activity = (Activity) jc3.L(k32Var);
        o35.t(activity);
        setCurrentScreenByScionActivityInfo(s36.b(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        if (r4 > 500) goto L31;
     */
    @Override // defpackage.u16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(defpackage.s36 r13, java.lang.String r14, java.lang.String r15, long r16) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(s36, java.lang.String, java.lang.String, long):void");
    }

    @Override // defpackage.u16
    public void setDataCollectionEnabled(boolean z) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.S();
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new en6(mr6Var, z));
    }

    @Override // defpackage.u16
    public void setDefaultEventParameters(Bundle bundle) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new qo6(mr6Var, bundle2, (byte) 2));
    }

    @Override // defpackage.u16
    public void setEventInterceptor(s26 s26Var) {
        b();
        lx5 lx5Var = new lx5(this, s26Var, false, (byte) 8);
        xb6 xb6Var = this.d.u;
        ui6.m(xb6Var);
        boolean Y = xb6Var.Y();
        ui6 ui6Var = this.d;
        if (!Y) {
            xb6 xb6Var2 = ui6Var.u;
            ui6.m(xb6Var2);
            xb6Var2.b0(new m30(this, lx5Var, r1, (byte) 19));
            return;
        }
        mr6 mr6Var = ui6Var.A;
        ui6.l(mr6Var);
        mr6Var.G();
        mr6Var.S();
        lx5 lx5Var2 = mr6Var.r;
        if (lx5Var != lx5Var2) {
            o35.z("EventInterceptor already set.", lx5Var2 == null);
        }
        mr6Var.r = lx5Var;
    }

    @Override // defpackage.u16
    public void setInstanceIdProvider(k36 k36Var) {
        b();
    }

    @Override // defpackage.u16
    public void setMeasurementEnabled(boolean z, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        Boolean valueOf = Boolean.valueOf(z);
        mr6Var.S();
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new m30(mr6Var, valueOf, false, (byte) 16));
    }

    @Override // defpackage.u16
    public void setMinimumSessionDuration(long j) {
        b();
    }

    @Override // defpackage.u16
    public void setSessionTimeoutDuration(long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        xb6 xb6Var = ((ui6) mr6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new mn6(mr6Var, j, (byte) 0));
    }

    @Override // defpackage.u16
    public void setSgtmDebugInfo(Intent intent) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        ui6 ui6Var = (ui6) mr6Var.o;
        if (data == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.z.a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        aw5 aw5Var = ui6Var.r;
        gf6 gf6Var2 = ui6Var.t;
        if (aw5Var.b0(null, xc6.G0)) {
            data = Uri.parse(data.toString());
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            ui6.m(gf6Var2);
            gf6Var2.z.a("[sgtm] Preview Mode was not enabled.");
            aw5Var.q = null;
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            ui6.m(gf6Var2);
            gf6Var2.z.b(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
            aw5Var.q = queryParameter2;
        }
    }

    @Override // defpackage.u16
    public void setUserId(String str, long j) {
        b();
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        ui6 ui6Var = (ui6) mr6Var.o;
        if (str == null || !TextUtils.isEmpty(str)) {
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new m30((Object) mr6Var, (Object) str, (byte) 21));
            mr6Var.f0(null, "_id", str, true, j);
            return;
        }
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.w.a("User ID must be non-empty or null");
        if (ui6Var.r.b0(null, xc6.i1)) {
            xb6 xb6Var2 = ui6Var.u;
            ui6.m(xb6Var2);
            xb6Var2.b0(new in6(mr6Var, (byte) 1));
        }
    }

    @Override // defpackage.u16
    public void setUserProperty(String str, String str2, k32 k32Var, boolean z, long j) {
        b();
        Object L = jc3.L(k32Var);
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.f0(str, str2, L, z, j);
    }

    @Override // defpackage.u16
    public void unregisterOnMeasurementEventListener(s26 s26Var) {
        Object obj;
        b();
        xp xpVar = this.e;
        synchronized (xpVar) {
            obj = (sm6) xpVar.remove(Integer.valueOf(s26Var.e()));
        }
        if (obj == null) {
            obj = new x37(this, s26Var);
        }
        mr6 mr6Var = this.d.A;
        ui6.l(mr6Var);
        mr6Var.S();
        if (mr6Var.s.remove(obj)) {
            return;
        }
        gf6 gf6Var = ((ui6) mr6Var.o).t;
        ui6.m(gf6Var);
        gf6Var.w.a("OnEventListener had not been registered");
    }

    @Override // defpackage.u16
    public void setConsent(Bundle bundle, long j) {
    }
}
