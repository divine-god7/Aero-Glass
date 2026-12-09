package com.siddastic.launcher.overlay;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import defpackage.aj3;
import defpackage.c5;
import defpackage.ec4;
import defpackage.jj3;
import defpackage.mn0;
import defpackage.qh1;
import defpackage.x92;
import defpackage.y4;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class OverlaysTile extends TileService implements qh1 {
    public volatile ec4 o;
    public final Object p = new Object();
    public boolean q = false;
    public y4 r;

    public final void a(boolean z) {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        qsTile.setState(z ? 2 : 1);
        qsTile.setSubtitle(getString(z ? 2131756241 : 2131756240));
        qsTile.updateTile();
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

    @Override // android.service.quicksettings.TileService, android.app.Service
    public final IBinder onBind(Intent intent) {
        try {
            return super.onBind(intent);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof RemoteException) {
                return null;
            }
            throw e;
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        aj3 aj3Var = OverlayService.R;
        if (!aj3.b()) {
            if (Build.VERSION.SDK_INT < 34) {
                return;
            }
            Intent addFlags = new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456);
            addFlags.getClass();
            try {
                startActivityAndCollapse(PendingIntent.getActivity(this, 0, addFlags, 67108864));
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        y4 y4Var = this.r;
        if (y4Var == null) {
            x92.g0("analytics");
            throw null;
        }
        Map singletonMap = Collections.singletonMap("source", "tile");
        singletonMap.getClass();
        y4Var.a(new c5("overlays_pause", singletonMap));
        a(false);
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.q) {
            this.q = true;
            this.r = (y4) ((mn0) ((jj3) d())).a.D.get();
        }
        super.onCreate();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        aj3 aj3Var = OverlayService.R;
        a(OverlayService.S != null);
    }
}
