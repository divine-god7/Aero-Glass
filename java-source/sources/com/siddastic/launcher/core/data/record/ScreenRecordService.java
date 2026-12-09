package com.siddastic.launcher.core.data.record;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.c23;
import defpackage.ec4;
import defpackage.h74;
import defpackage.jb;
import defpackage.mn0;
import defpackage.on0;
import defpackage.qh1;
import defpackage.sy3;
import defpackage.x92;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ScreenRecordService extends Service implements qh1 {
    public static final /* synthetic */ int t = 0;
    public volatile ec4 o;
    public final Object p = new Object();
    public boolean q = false;
    public jb r;
    public c23 s;

    public final jb a() {
        jb jbVar = this.r;
        if (jbVar != null) {
            return jbVar;
        }
        x92.g0("recording");
        throw null;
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
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.q) {
            this.q = true;
            on0 on0Var = ((mn0) ((h74) d())).a;
            this.r = (jb) on0Var.N.get();
            this.s = new c23(on0Var.a.a, (byte) 19);
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        a().a(sy3.r);
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x016d  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siddastic.launcher.core.data.record.ScreenRecordService.onStartCommand(android.content.Intent, int, int):int");
    }
}
