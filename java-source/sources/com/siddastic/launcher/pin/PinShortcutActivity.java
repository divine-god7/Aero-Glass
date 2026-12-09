package com.siddastic.launcher.pin;

import android.content.Context;
import android.os.Bundle;
import defpackage.f85;
import defpackage.ki0;
import defpackage.la0;
import defpackage.nv1;
import defpackage.qh1;
import defpackage.se1;
import defpackage.u42;
import defpackage.xk;
import defpackage.y02;
import defpackage.z2;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class PinShortcutActivity extends la0 implements qh1 {
    public static final /* synthetic */ int O = 0;
    public volatile z2 J;
    public final Object K = new Object();
    public boolean L = false;
    public ki0 M;
    public y02 N;

    public PinShortcutActivity() {
        j(new nv1(this, (byte) 2));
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    @Override // defpackage.la0, defpackage.ka0, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r10) {
        /*
            r9 = this;
            r9.o(r10)
            ki0 r10 = r9.M
            java.lang.String r0 = "requests"
            r1 = 0
            if (r10 == 0) goto Lbc
            android.content.Intent r2 = r9.getIntent()
            r2.getClass()
            android.content.pm.LauncherApps$PinItemRequest r2 = r10.x(r2)
            if (r2 == 0) goto L54
            android.content.pm.ShortcutInfo r2 = r2.getShortcutInfo()
            if (r2 == 0) goto L54
            yq3 r3 = new yq3
            xg4 r4 = new xg4
            java.lang.String r5 = r2.getPackage()
            r5.getClass()
            java.lang.String r6 = r2.getId()
            r6.getClass()
            java.lang.Object r10 = r10.r
            android.os.UserManager r10 = (android.os.UserManager) r10
            android.os.UserHandle r7 = r2.getUserHandle()
            long r7 = r10.getSerialNumberForUser(r7)
            r4.<init>(r7, r5, r6)
            java.lang.CharSequence r10 = r2.getShortLabel()
            if (r10 != 0) goto L4c
            java.lang.CharSequence r10 = r2.getLongLabel()
            if (r10 != 0) goto L4c
            java.lang.String r10 = ""
        L4c:
            java.lang.String r10 = r10.toString()
            r3.<init>(r4, r10)
            goto L55
        L54:
            r3 = r1
        L55:
            if (r3 != 0) goto L5b
            r9.finish()
            return
        L5b:
            n80 r10 = defpackage.rk.a
            android.content.res.Resources r10 = r9.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            float r10 = r10.density
            r2 = 1113587712(0x42600000, float:56.0)
            float r2 = r2 * r10
            int r10 = (int) r2
            ki0 r2 = r9.M
            if (r2 == 0) goto Lb8
            android.content.Intent r0 = r9.getIntent()
            r0.getClass()
            android.content.res.Resources r4 = r9.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.densityDpi
            android.content.pm.LauncherApps$PinItemRequest r0 = r2.x(r0)
            if (r0 == 0) goto L95
            android.content.pm.ShortcutInfo r0 = r0.getShortcutInfo()
            if (r0 == 0) goto L95
            java.lang.Object r2 = r2.q
            android.content.pm.LauncherApps r2 = (android.content.pm.LauncherApps) r2
            android.graphics.drawable.Drawable r0 = r2.getShortcutIconDrawable(r0, r4)     // Catch: java.lang.Throwable -> L95
            goto L96
        L95:
            r0 = r1
        L96:
            if (r0 == 0) goto La5
            android.graphics.Paint r2 = defpackage.f42.a
            r2 = 12
            android.graphics.Bitmap r10 = defpackage.f42.c(r0, r10, r1, r2)
            z8 r1 = new z8
            r1.<init>(r10)
        La5:
            pq3 r10 = new pq3
            r0 = 0
            r10.<init>(r3, r1, r9, r0)
            ab0 r0 = new ab0
            r1 = 702167982(0x29da3bae, float:9.6914976E-14)
            r2 = 1
            r0.<init>(r1, r2, r10)
            defpackage.ma0.a(r9, r0)
            return
        Lb8:
            defpackage.x92.g0(r0)
            throw r1
        Lbc:
            defpackage.x92.g0(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.pin.PinShortcutActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        se1 se1Var = n().s;
        if (se1Var != null) {
            se1Var.p = null;
        }
    }
}
