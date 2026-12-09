package com.siddastic.launcher.lock;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.h47;
import defpackage.k24;
import defpackage.l46;
import defpackage.t45;
import defpackage.wu2;
import defpackage.x92;
import defpackage.xu2;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class LockKeeperService extends Service {
    public static final int o;
    public static volatile WeakReference p;

    static {
        o = Build.VERSION.SDK_INT >= 34 ? 1073741824 : 0;
    }

    public final boolean a() {
        Object k24Var;
        try {
            l46.b(this, 4292, h47.b(this), o);
            k24Var = t45.a;
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        return !(k24Var instanceof k24);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean a = a();
        Boolean bool = xu2.a;
        xu2.b.updateAndGet(new wu2((byte) 0));
        if (!x92.j(xu2.a, Boolean.FALSE) && a) {
            return 1;
        }
        stopSelf(i2);
        return 1;
    }
}
