package com.siddastic.launcher.core.data.notifications;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.os.UserManager;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import defpackage.aq4;
import defpackage.bq0;
import defpackage.c;
import defpackage.ec4;
import defpackage.ez2;
import defpackage.fz2;
import defpackage.hu6;
import defpackage.je;
import defpackage.kn4;
import defpackage.l34;
import defpackage.lq0;
import defpackage.me0;
import defpackage.mn0;
import defpackage.n63;
import defpackage.n70;
import defpackage.qh1;
import defpackage.ql0;
import defpackage.s31;
import defpackage.t31;
import defpackage.th0;
import defpackage.uk0;
import defpackage.vw0;
import defpackage.vx0;
import defpackage.w;
import defpackage.x10;
import defpackage.x92;
import defpackage.xb3;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class DotsListenerService extends NotificationListenerService implements qh1 {
    public static final /* synthetic */ int z = 0;
    public volatile ec4 o;
    public xb3 r;
    public x10 s;
    public final th0 u;
    public n70 v;
    public final l34 w;
    public volatile ez2 x;
    public final uk0 y;
    public final Object p = new Object();
    public boolean q = false;
    public final me0 t = n63.c(aq4.a());

    public DotsListenerService() {
        lq0 lq0Var = vw0.a;
        this.u = bq0.q.I(1);
        this.w = new l34((byte) 0);
        this.y = new uk0(this);
    }

    public final xb3 a() {
        xb3 xb3Var = this.r;
        if (xb3Var != null) {
            return xb3Var;
        }
        x92.g0("dots");
        throw null;
    }

    public final x10 b() {
        x10 x10Var = this.s;
        if (x10Var != null) {
            return x10Var;
        }
        x92.g0("reports");
        throw null;
    }

    public final void c() {
        a().g = null;
        a().h = null;
        n70 n70Var = this.v;
        if (n70Var != null) {
            n70Var.a();
        }
        this.v = null;
        getContentResolver().unregisterContentObserver(this.y);
    }

    @Override // defpackage.qh1
    public final Object d() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = new ec4(this);
                    }
                } finally {
                }
            }
        }
        return this.o.d();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.q) {
            this.q = true;
            ((mn0) ((vx0) d())).a(this);
        }
        super.onCreate();
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        c();
        n63.l(this.t, null);
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        if (b().c()) {
            b().d("Notification listener connected", null);
        }
        n70 n70Var = this.v;
        if (n70Var != null) {
            n70Var.a();
        }
        this.w.a();
        this.x = null;
        ContentResolver contentResolver = getContentResolver();
        uk0 uk0Var = this.y;
        contentResolver.unregisterContentObserver(uk0Var);
        Iterator it = fz2.a().iterator();
        while (it.hasNext()) {
            try {
                getContentResolver().registerContentObserver(Settings.Secure.getUriFor((String) it.next()), false, uk0Var);
            } catch (SecurityException unused) {
            }
        }
        n70 n70Var2 = new n70(this.t, this.u, new c((Object) this, (Object) new HashMap(), getSystemService(UserManager.class), (byte) 14), new ql0(this));
        this.v = n70Var2;
        a().g = new je(n70Var2);
        a().h = hu6.a(this.t, this.u, new w((Object) this, (byte) 21));
        n70Var2.b();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        if (b().c()) {
            b().d("Notification listener disconnected", null);
        }
        c();
        xb3 a = a();
        a.a.k(null, t31.o);
        kn4 kn4Var = a.b;
        s31 s31Var = s31.o;
        kn4Var.k(null, s31Var);
        a.d.k(null, s31Var);
        a.e.j(null);
        synchronized (a.i) {
            a.i.clear();
        }
        a.c.k(null, Boolean.FALSE);
        try {
            NotificationListenerService.requestRebind(new ComponentName(this, (Class<?>) DotsListenerService.class));
        } catch (RuntimeException unused) {
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        n70 n70Var = this.v;
        if (n70Var != null) {
            n70Var.b();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
        n70 n70Var = this.v;
        if (n70Var != null) {
            n70Var.b();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        n70 n70Var = this.v;
        if (n70Var != null) {
            n70Var.b();
        }
    }
}
