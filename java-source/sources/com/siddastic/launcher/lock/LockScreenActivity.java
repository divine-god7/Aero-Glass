package com.siddastic.launcher.lock;

import android.R;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import defpackage.ab0;
import defpackage.bg1;
import defpackage.c5;
import defpackage.dm2;
import defpackage.e74;
import defpackage.et2;
import defpackage.f74;
import defpackage.f85;
import defpackage.fv0;
import defpackage.gc5;
import defpackage.gf5;
import defpackage.gk2;
import defpackage.gr4;
import defpackage.gx2;
import defpackage.gz2;
import defpackage.hu2;
import defpackage.hz2;
import defpackage.iz2;
import defpackage.j47;
import defpackage.je;
import defpackage.jf5;
import defpackage.jw6;
import defpackage.k8;
import defpackage.kf5;
import defpackage.kn4;
import defpackage.kp0;
import defpackage.l14;
import defpackage.la0;
import defpackage.la5;
import defpackage.lw2;
import defpackage.m04;
import defpackage.m40;
import defpackage.ma0;
import defpackage.n63;
import defpackage.ne0;
import defpackage.nv1;
import defpackage.o35;
import defpackage.od4;
import defpackage.pc;
import defpackage.q72;
import defpackage.qh1;
import defpackage.qm3;
import defpackage.qw2;
import defpackage.r8;
import defpackage.rw2;
import defpackage.se1;
import defpackage.sg3;
import defpackage.sw2;
import defpackage.t57;
import defpackage.tm3;
import defpackage.tn4;
import defpackage.u42;
import defpackage.uw2;
import defpackage.ux5;
import defpackage.wu2;
import defpackage.ww2;
import defpackage.x10;
import defpackage.x33;
import defpackage.x92;
import defpackage.xb3;
import defpackage.xk;
import defpackage.xu2;
import defpackage.y4;
import defpackage.yu6;
import defpackage.z2;
import defpackage.z7;
import defpackage.zf1;
import defpackage.zn;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class LockScreenActivity extends la0 implements qh1 {
    public static final /* synthetic */ int z0 = 0;
    public volatile z2 J;
    public final Object K = new Object();
    public boolean L = false;
    public final q72 M;
    public la5 N;
    public gk2 O;
    public fv0 P;
    public xb3 Q;
    public x33 R;
    public gc5 S;
    public k8 T;
    public k8 U;
    public zn V;
    public sg3 W;
    public l14 X;
    public gx2 Y;
    public y4 Z;
    public x10 a0;
    public f74 b0;
    public et2 c0;
    public final qm3 d0;
    public boolean e0;
    public final qm3 f0;
    public final tm3 g0;
    public final tm3 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final Handler l0;
    public final m40 m0;
    public final tm3 n0;
    public final od4 o0;
    public boolean p0;
    public final od4 q0;
    public boolean r0;
    public final tm3 s0;
    public final HashMap t0;
    public String u0;
    public final r8 v0;
    public final z7 w0;
    public final sw2 x0;
    public final gr4 y0;

    public LockScreenActivity() {
        j(new nv1(this, (byte) 1));
        this.M = new q72((bg1) new rw2(this, (byte) 6));
        this.d0 = new qm3(0);
        this.f0 = new qm3(0);
        Boolean bool = Boolean.FALSE;
        this.g0 = ux5.x(bool);
        this.h0 = ux5.x(bool);
        Handler handler = new Handler(Looper.getMainLooper());
        this.l0 = handler;
        je jeVar = new je(0, this, LockScreenActivity.class, "mayTimeOut", "mayTimeOut()Z", 0, (byte) 25);
        qw2 qw2Var = new qw2(this, (byte) 14);
        m40 m40Var = new m40();
        m40Var.p = handler;
        m40Var.q = jeVar;
        m40Var.o = qw2Var;
        m40Var.r = new pc(m40Var, (byte) 5);
        this.m0 = m40Var;
        this.n0 = ux5.x(bool);
        this.o0 = new od4();
        this.p0 = true;
        this.q0 = new od4();
        this.s0 = ux5.x(bool);
        this.t0 = new HashMap();
        this.v0 = new r8(this, (byte) 2);
        this.w0 = new z7(this, (byte) 3);
        this.x0 = new sw2(this, (byte) 2);
        this.y0 = new gr4(new qw2(this, (byte) 15));
    }

    public final void A(zf1 zf1Var) {
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class);
        if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
            z(hu2.r);
            zf1Var.a();
            u(true);
        } else {
            this.e0 = true;
            m40 m40Var = this.m0;
            ((Handler) m40Var.p).removeCallbacks((pc) m40Var.r);
            keyguardManager.requestDismissKeyguard(this, new ww2(this, zf1Var));
        }
    }

    public final void B() {
        if (s()) {
            this.h0.setValue(Boolean.FALSE);
            Window window = getWindow();
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
        this.m0.f();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        xk.a(this);
    }

    @Override // defpackage.qh1
    public final Object d() {
        return o().d();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 0 && s()) {
            this.i0 = true;
            B();
        }
        if (!this.i0) {
            this.m0.f();
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return true;
        }
        this.i0 = false;
        return true;
    }

    @Override // defpackage.la0, defpackage.yu1
    public final f85 e() {
        return u42.v(this, super.e());
    }

    public final boolean n() {
        PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
        boolean z = false;
        if (powerManager != null && !powerManager.isInteractive()) {
            z = true;
        }
        return !z;
    }

    public final z2 o() {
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

    @Override // defpackage.la0, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        this.M.q(configuration);
    }

    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 0;
        yu6.a(this, false);
        w(bundle);
        Configuration configuration = getResources().getConfiguration();
        configuration.getClass();
        this.M.q(configuration);
        v("created");
        setShowWhenLocked(this.p0);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, R.anim.fade_out);
        }
        Boolean valueOf = Boolean.valueOf(getIntent().getBooleanExtra("com.siddastic.launcher.lock.CUSTOMIZE", false));
        tm3 tm3Var = this.n0;
        tm3Var.setValue(valueOf);
        Boolean bool = (Boolean) tm3Var.getValue();
        bool.booleanValue();
        this.g0.setValue(bool);
        Window window = getWindow();
        m04 m04Var = new m04(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        tn4 kf5Var = i >= 35 ? new kf5(window, m04Var) : i >= 30 ? new jf5(window, m04Var) : new gf5(window, m04Var);
        kf5Var.i();
        kf5Var.c(2);
        ne0 ne0Var = null;
        o35.V(this, this.w0, new IntentFilter("android.intent.action.USER_PRESENT"), null, 2);
        CameraManager cameraManager = (CameraManager) getSystemService(CameraManager.class);
        if (cameraManager != null) {
            cameraManager.registerTorchCallback(this.v0, (Handler) null);
        }
        kp0.M(n63.w(this), null, new uw2(this, ne0Var, b), 3);
        ma0.a(this, new ab0(-1961795208, true, new dm2(this, (KeyguardManager) getSystemService(KeyguardManager.class), (byte) 3)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        v("destroyed");
        m40 m40Var = this.m0;
        ((Handler) m40Var.p).removeCallbacks((pc) m40Var.r);
        this.l0.removeCallbacks(this.x0);
        unregisterReceiver(this.w0);
        CameraManager cameraManager = (CameraManager) getSystemService(CameraManager.class);
        if (cameraManager != null) {
            cameraManager.unregisterTorchCallback(this.v0);
        }
        x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        return jw6.a(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        return jw6.a(i, keyEvent) || super.onKeyUp(i, keyEvent);
    }

    @Override // defpackage.la0, android.app.Activity
    public final void onNewIntent(Intent intent) {
        KeyguardManager keyguardManager;
        intent.getClass();
        super.onNewIntent(intent);
        if (!this.p0) {
            this.p0 = true;
            setShowWhenLocked(true);
        }
        v("brought to the front");
        boolean booleanExtra = intent.getBooleanExtra("com.siddastic.launcher.lock.CUSTOMIZE", false);
        tm3 tm3Var = this.n0;
        if (booleanExtra) {
            tm3Var.setValue(Boolean.TRUE);
            y(true);
        } else if (((Boolean) tm3Var.getValue()).booleanValue() && (keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class)) != null && keyguardManager.isKeyguardLocked()) {
            tm3Var.setValue(Boolean.FALSE);
            y(false);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        v("paused");
        this.j0 = false;
        m40 m40Var = this.m0;
        ((Handler) m40Var.p).removeCallbacks((pc) m40Var.r);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        v("resumed");
        this.j0 = true;
        q().y = false;
        this.m0.f();
        od4 od4Var = this.q0;
        boolean n = n();
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class);
        boolean z = keyguardManager != null && keyguardManager.isKeyguardLocked();
        od4Var.getClass();
        od4Var.a = n && z;
        if (!r()) {
            od4 od4Var2 = this.o0;
            if (!n()) {
                od4Var2.getClass();
            } else if (!od4Var2.a) {
                od4Var2.a = true;
                z(hu2.p);
                y4 y4Var = this.Z;
                if (y4Var == null) {
                    x92.g0("analytics");
                    throw null;
                }
                y4Var.a(t57.z(e74.C, null, null, 6));
            }
        }
        gx2 q = q();
        Context context = q.a;
        iz2 iz2Var = q.r;
        if (iz2Var.b) {
            PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
            boolean z2 = powerManager != null && powerManager.isInteractive();
            KeyguardManager keyguardManager2 = (KeyguardManager) context.getSystemService(KeyguardManager.class);
            boolean z3 = keyguardManager2 != null && keyguardManager2.isKeyguardLocked();
            if (iz2Var.b && z2) {
                iz2Var.b = false;
                iz2Var.a.k((z3 || !iz2Var.d) ? lw2.p : lw2.r);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        byte b = 0;
        this.r0 = false;
        gx2 q = q();
        q.k.incrementAndGet();
        q.r.c = true;
        v("started");
        xu2.a(this, true);
        et2 et2Var = this.c0;
        if (et2Var == null) {
            x92.g0("listenerWatch");
            throw null;
        }
        et2Var.b();
        getWindow().getDecorView().getViewTreeObserver().registerFrameCommitCallback(new sw2(this, b));
    }

    @Override // android.app.Activity
    public final void onStop() {
        Display display;
        KeyguardManager keyguardManager;
        v("stopped");
        if (this.e0 && (keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class)) != null && keyguardManager.isKeyguardLocked()) {
            this.e0 = false;
            qm3 qm3Var = this.f0;
            qm3Var.i(qm3Var.h() + 1);
            z(hu2.t);
            v("unlock left as it went out of sight, back at rest");
        }
        q().k.updateAndGet(new wu2((byte) 1));
        this.q0.a = false;
        B();
        boolean n = n();
        od4 od4Var = this.o0;
        if (n) {
            od4Var.getClass();
        } else {
            od4Var.a = false;
        }
        if (this.p0) {
            DisplayManager displayManager = (DisplayManager) getSystemService(DisplayManager.class);
            Integer valueOf = (displayManager == null || (display = displayManager.getDisplay(0)) == null) ? null : Integer.valueOf(display.getState());
            if (!n && (valueOf == null || valueOf.intValue() != 1)) {
                this.p0 = false;
                setShowWhenLocked(false);
                v("put behind Android's lock");
            }
        }
        KeyguardManager keyguardManager2 = (KeyguardManager) getSystemService(KeyguardManager.class);
        boolean z = keyguardManager2 != null && keyguardManager2.isKeyguardLocked();
        if (n && !z && !this.r0 && !isFinishing()) {
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z) {
        super.onTopResumedActivityChanged(z);
        v(z ? "on top" : "not on top");
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        if (s()) {
            B();
        } else {
            this.m0.f();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        v(z ? "focused" : "unfocused");
        this.k0 = !z;
        sw2 sw2Var = this.x0;
        Handler handler = this.l0;
        m40 m40Var = this.m0;
        if (!z) {
            ((Handler) m40Var.p).removeCallbacks((pc) m40Var.r);
            handler.removeCallbacks(sw2Var);
        } else {
            m40Var.f();
            if (this.e0) {
                handler.postDelayed(sw2Var, 500L);
            }
        }
    }

    public final void p() {
        y(false);
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class);
        if (((Boolean) this.n0.getValue()).booleanValue() || keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
            finish();
        } else {
            this.m0.f();
        }
    }

    public final gx2 q() {
        gx2 gx2Var = this.Y;
        if (gx2Var != null) {
            return gx2Var;
        }
        x92.g0("controller");
        throw null;
    }

    public final boolean r() {
        return ((Boolean) this.g0.getValue()).booleanValue();
    }

    public final boolean s() {
        return ((Boolean) this.h0.getValue()).booleanValue();
    }

    public final x33 t() {
        x33 x33Var = this.R;
        if (x33Var != null) {
            return x33Var;
        }
        x92.g0("playback");
        throw null;
    }

    public final void u(boolean z) {
        if (isFinishing()) {
            return;
        }
        gx2 q = q();
        kn4 kn4Var = q.m;
        kn4Var.k(null, Integer.valueOf(((Number) kn4Var.getValue()).intValue() + 1));
        hz2 hz2Var = q.f;
        if (hz2Var != null) {
            hz2Var.a(gz2.p);
        }
        int i = z ? R.anim.fade_out : 0;
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, i);
            finish();
        } else {
            finish();
            overridePendingTransition(0, i);
        }
    }

    public final void v(String str) {
        x10 x10Var = this.a0;
        if (x10Var == null) {
            x92.g0("bugReports");
            throw null;
        }
        if (x10Var.c()) {
            x10 x10Var2 = this.a0;
            if (x10Var2 == null) {
                x92.g0("bugReports");
                throw null;
            }
            x10Var2.d("Lock screen " + str + ", " + j47.a(this), null);
        }
    }

    public final void w(Bundle bundle) {
        super.onCreate(bundle);
        o().b();
    }

    public final void x() {
        super.onDestroy();
        se1 se1Var = o().s;
        if (se1Var != null) {
            se1Var.p = null;
        }
    }

    public final void y(boolean z) {
        this.g0.setValue(Boolean.valueOf(z));
    }

    public final void z(hu2 hu2Var) {
        y4 y4Var = this.Z;
        if (y4Var == null) {
            x92.g0("analytics");
            throw null;
        }
        hu2Var.getClass();
        Map singletonMap = Collections.singletonMap("action", hu2Var.o);
        singletonMap.getClass();
        y4Var.a(new c5("lock_screen_action", singletonMap));
    }
}
