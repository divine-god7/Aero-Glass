package com.siddastic.launcher.core.data.widgets;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import defpackage.hd5;
import defpackage.on0;
import defpackage.qh1;
import defpackage.ux5;
import defpackage.y02;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class WidgetRestoreReceiver extends BroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();
    public y02 c;

    public final void a(Context context, Intent intent) {
        if (this.a) {
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.a) {
                    ComponentCallbacks2 s = ux5.s(context.getApplicationContext());
                    boolean z = s instanceof qh1;
                    Class<?> cls = s.getClass();
                    if (!z) {
                        throw new IllegalArgumentException("Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: " + cls);
                    }
                    this.c = (y02) ((on0) ((hd5) ((qh1) s).d())).p.get();
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0071 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0072  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r8, android.content.Intent r9) {
        /*
            r7 = this;
            r7.a(r8, r9)
            r8.getClass()
            r9.getClass()
            java.lang.String r8 = r9.getAction()
            java.lang.String r0 = "android.appwidget.action.APPWIDGET_HOST_RESTORED"
            boolean r8 = defpackage.x92.j(r8, r0)
            if (r8 != 0) goto L16
            goto L71
        L16:
            java.lang.String r8 = r9.getAction()
            boolean r8 = defpackage.x92.j(r8, r0)
            r4 = 0
            if (r8 != 0) goto L23
        L21:
            r2 = r4
            goto L6f
        L23:
            java.lang.String r8 = "hostId"
            r0 = -1
            int r8 = r9.getIntExtra(r8, r0)
            r0 = 19527(0x4c47, float:2.7363E-41)
            if (r8 == r0) goto L2f
            goto L21
        L2f:
            java.lang.String r8 = "appWidgetOldIds"
            int[] r8 = r9.getIntArrayExtra(r8)
            if (r8 != 0) goto L38
            goto L21
        L38:
            java.lang.String r0 = "appWidgetIds"
            int[] r9 = r9.getIntArrayExtra(r0)
            if (r9 != 0) goto L41
            goto L21
        L41:
            int r0 = r8.length
            int r1 = r9.length
            int r0 = java.lang.Math.min(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L4d:
            if (r2 >= r0) goto L66
            r3 = r8[r2]
            r5 = r9[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            dm3 r6 = new dm3
            r6.<init>(r3, r5)
            r1.add(r6)
            int r2 = r2 + 1
            goto L4d
        L66:
            java.util.Map r0 = defpackage.v23.b0(r1)
            int r8 = r8.length
            int r9 = r9.length
            if (r8 != r9) goto L21
            r2 = r0
        L6f:
            if (r2 != 0) goto L72
        L71:
            return
        L72:
            android.content.BroadcastReceiver$PendingResult r3 = r7.goAsync()
            zp4 r8 = defpackage.aq4.a()
            lq0 r9 = defpackage.vw0.a
            rh0 r8 = defpackage.w70.Z(r8, r9)
            me0 r8 = defpackage.n63.c(r8)
            oj4 r0 = new oj4
            r5 = 9
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = 3
            defpackage.kp0.M(r8, r4, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.core.data.widgets.WidgetRestoreReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
