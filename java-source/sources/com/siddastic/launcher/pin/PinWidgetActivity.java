package com.siddastic.launcher.pin;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.os.Bundle;
import android.os.UserManager;
import android.util.AndroidRuntimeException;
import defpackage.ab0;
import defpackage.co6;
import defpackage.d3;
import defpackage.f44;
import defpackage.f85;
import defpackage.g24;
import defpackage.gc5;
import defpackage.gy1;
import defpackage.ic5;
import defpackage.ki0;
import defpackage.kp0;
import defpackage.la0;
import defpackage.ma0;
import defpackage.me2;
import defpackage.n63;
import defpackage.ne0;
import defpackage.nv1;
import defpackage.o3;
import defpackage.q12;
import defpackage.qd5;
import defpackage.qh1;
import defpackage.rd5;
import defpackage.sd5;
import defpackage.se1;
import defpackage.sq3;
import defpackage.td5;
import defpackage.u42;
import defpackage.ud5;
import defpackage.x92;
import defpackage.xk;
import defpackage.y02;
import defpackage.yc;
import defpackage.yd5;
import defpackage.z2;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class PinWidgetActivity extends la0 implements qh1 {
    public static final /* synthetic */ int T = 0;
    public volatile z2 J;
    public final Object K = new Object();
    public boolean L = false;
    public ki0 M;
    public y02 N;
    public gc5 O;
    public yd5 P;
    public q12 Q;
    public f44 R;
    public final o3 S;

    public PinWidgetActivity() {
        j(new nv1(this, (byte) 3));
        this.S = m(new yc(this, (byte) 8), new d3((byte) 5));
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

    public final void o(ud5 ud5Var) {
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        boolean z = ud5Var instanceof qd5;
        rd5 rd5Var = rd5.a;
        ne0 ne0Var = null;
        if (z) {
            try {
                this.S.X(((qd5) ud5Var).a);
                me2Var = me2Var2;
            } catch (ActivityNotFoundException unused) {
                me2Var = me2.p;
            } catch (AndroidRuntimeException | SecurityException unused2) {
            }
            if (me2Var != me2Var2) {
                f44 f44Var = this.R;
                if (f44Var == null) {
                    x92.g0("adder");
                    throw null;
                }
                f44Var.cancel();
                o(rd5Var);
                return;
            }
            return;
        }
        if (!(ud5Var instanceof td5)) {
            if (ud5Var instanceof sd5) {
                kp0.M(n63.w(this), null, new gy1((Object) this, (Object) ud5Var, ne0Var, (byte) 22), 3);
                return;
            } else if (ud5Var.equals(rd5Var)) {
                finish();
                return;
            } else {
                g24.c();
                return;
            }
        }
        gc5 gc5Var = this.O;
        if (gc5Var == null) {
            x92.g0("widgets");
            throw null;
        }
        if (gc5Var.m(this, ((td5) ud5Var).a, 4281)) {
            return;
        }
        f44 f44Var2 = this.R;
        if (f44Var2 == null) {
            x92.g0("adder");
            throw null;
        }
        f44Var2.cancel();
        o(rd5Var);
    }

    @Override // defpackage.la0, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ud5 ud5Var;
        if (i != 4281) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        f44 f44Var = this.R;
        if (f44Var == null) {
            x92.g0("adder");
            throw null;
        }
        if (i2 == -1) {
            ud5Var = f44Var.z();
        } else {
            f44Var.cancel();
            ud5Var = rd5.a;
        }
        o(ud5Var);
    }

    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AppWidgetProviderInfo appWidgetProviderInfo;
        p(bundle);
        gc5 gc5Var = this.O;
        ic5 ic5Var = null;
        if (gc5Var == null) {
            x92.g0("widgets");
            throw null;
        }
        f44 f44Var = new f44((Object) gc5Var, (byte) 21);
        f44Var.C(bundle);
        this.R = f44Var;
        ki0 ki0Var = this.M;
        if (ki0Var == null) {
            x92.g0("requests");
            throw null;
        }
        Intent intent = getIntent();
        intent.getClass();
        Context context = (Context) ki0Var.p;
        LauncherApps.PinItemRequest pinItemRequest = ((LauncherApps) ki0Var.q).getPinItemRequest(intent);
        if (pinItemRequest == null || !pinItemRequest.isValid() || pinItemRequest.getRequestType() != 2) {
            pinItemRequest = null;
        }
        if (pinItemRequest != null && (appWidgetProviderInfo = pinItemRequest.getAppWidgetProviderInfo(context)) != null) {
            ic5Var = co6.h(appWidgetProviderInfo, context, ((UserManager) ki0Var.r).getSerialNumberForUser(appWidgetProviderInfo.getProfile()));
        }
        if (ic5Var == null) {
            finish();
        } else {
            ma0.a(this, new ab0(903033266, true, new sq3(this, ic5Var, (int) (280.0f * getResources().getDisplayMetrics().density), (byte) 0)));
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        se1 se1Var = n().s;
        if (se1Var != null) {
            se1Var.p = null;
        }
    }

    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        f44 f44Var = this.R;
        if (f44Var != null) {
            f44Var.E(bundle);
        } else {
            x92.g0("adder");
            throw null;
        }
    }

    public final void p(Bundle bundle) {
        super.onCreate(bundle);
        n().b();
    }
}
