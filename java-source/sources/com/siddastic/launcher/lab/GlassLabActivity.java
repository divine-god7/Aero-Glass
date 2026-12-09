package com.siddastic.launcher.lab;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.Window;
import com.siddastic.launcher.lab.GlassLabActivity;
import defpackage.ab0;
import defpackage.ej;
import defpackage.f85;
import defpackage.gk2;
import defpackage.la0;
import defpackage.la5;
import defpackage.ma0;
import defpackage.ne0;
import defpackage.nv1;
import defpackage.p31;
import defpackage.pd;
import defpackage.qh1;
import defpackage.se1;
import defpackage.sj1;
import defpackage.tj1;
import defpackage.u42;
import defpackage.w70;
import defpackage.x92;
import defpackage.xf2;
import defpackage.xk;
import defpackage.yu6;
import defpackage.z2;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class GlassLabActivity extends la0 implements qh1 {
    public static final List S = w70.R(1, 2, 3, 4, 5, 6, 7);
    public volatile z2 J;
    public final Object K = new Object();
    public boolean L = false;
    public la5 M;
    public gk2 N;
    public final pd O;
    public HandlerThread P;
    public final tj1 Q;
    public long R;

    /* JADX WARN: Type inference failed for: r0v4, types: [tj1] */
    public GlassLabActivity() {
        j(new nv1(this, (byte) 0));
        this.O = new pd();
        this.Q = new Window.OnFrameMetricsAvailableListener() { // from class: tj1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                GlassLabActivity glassLabActivity = GlassLabActivity.this;
                Iterator it = GlassLabActivity.S.iterator();
                long j = 0;
                while (it.hasNext()) {
                    j += frameMetrics.getMetric(((Number) it.next()).intValue());
                }
                long metric = Build.VERSION.SDK_INT >= 31 ? frameMetrics.getMetric(13) : glassLabActivity.R;
                pd pdVar = glassLabActivity.O;
                boolean z = frameMetrics.getMetric(8) > 2 * metric;
                long metric2 = frameMetrics.getMetric(10);
                synchronized (pdVar) {
                    long[] jArr = (long[]) pdVar.c;
                    int i2 = pdVar.b;
                    jArr[i2] = j;
                    ((boolean[]) pdVar.d)[i2] = z;
                    ((long[]) pdVar.e)[i2] = metric2;
                    pdVar.b = (i2 + 1) % 240;
                    int i3 = pdVar.a;
                    if (i3 < 240) {
                        pdVar.a = i3 + 1;
                    }
                }
            }
        };
        this.R = 16666667L;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        xk.a(this);
    }

    @Override // defpackage.qh1
    public final Object d() {
        return n().d();
    }

    @Override // defpackage.la0, defpackage.yu1
    public final f85 e() {
        return u42.v(this, super.e());
    }

    public final z2 n() {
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

    public final void o(Bundle bundle) {
        super.onCreate(bundle);
        n().b();
    }

    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 0;
        yu6.a(this, false);
        o(bundle);
        gk2 gk2Var = this.N;
        ne0 ne0Var = null;
        if (gk2Var == null) {
            x92.g0("settings");
            throw null;
        }
        xf2 xf2Var = (xf2) gk2Var.c.o.getValue();
        if (xf2Var == null) {
            xf2Var = (xf2) u42.N(p31.o, new ej((Object) this, ne0Var, (byte) 5));
        }
        ma0.a(this, new ab0(-743753362, true, new sj1(this, xf2Var, b)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        se1 se1Var = n().s;
        if (se1Var != null) {
            se1Var.p = null;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        getWindow().removeOnFrameMetricsAvailableListener(this.Q);
        HandlerThread handlerThread = this.P;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.P = null;
        super.onPause();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r3 = this;
            super.onResume()
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.view.Display r0 = r0.getDisplay()
            if (r0 == 0) goto L27
            float r0 = r0.getRefreshRate()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 == 0) goto L27
            float r0 = r1.floatValue()
            goto L29
        L27:
            r0 = 1114636288(0x42700000, float:60.0)
        L29:
            r1 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r1 = r1 / r0
            long r0 = (long) r1
            r3.R = r0
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "glass-lab-frames"
            r0.<init>(r1)
            r0.start()
            r3.P = r0
            pd r1 = r3.O
            monitor-enter(r1)
            r2 = 0
            r1.a = r2     // Catch: java.lang.Throwable -> L58
            r1.b = r2     // Catch: java.lang.Throwable -> L58
            monitor-exit(r1)
            android.view.Window r1 = r3.getWindow()
            tj1 r3 = r3.Q
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r0 = r0.getLooper()
            r2.<init>(r0)
            r1.addOnFrameMetricsAvailableListener(r3, r2)
            return
        L58:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.lab.GlassLabActivity.onResume():void");
    }
}
