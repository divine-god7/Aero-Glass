package defpackage;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zd6 extends u56 {
    public final void S() {
        G();
        ui6 ui6Var = (ui6) this.o;
        zg6 zg6Var = ui6Var.s;
        ui6.k(zg6Var);
        ui6Var.y.getClass();
        if (zg6Var.a0(System.currentTimeMillis())) {
            zg6 zg6Var2 = ui6Var.s;
            ui6.k(zg6Var2);
            zg6Var2.z.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.B.a("Detected application was in foreground");
                U(System.currentTimeMillis(), SystemClock.elapsedRealtime());
            }
        }
    }

    public final void T(long j, long j2) {
        G();
        ui6 ui6Var = (ui6) this.o;
        vd6 vd6Var = ui6Var.v;
        ui6.l(vd6Var);
        vd6Var.V();
        zg6 zg6Var = ui6Var.s;
        ui6.k(zg6Var);
        if (zg6Var.a0(j)) {
            ui6.k(zg6Var);
            zg6Var.z.a(true);
            ui6Var.q().W();
        }
        ui6.k(zg6Var);
        zg6Var.C.b(j);
        kg6 kg6Var = zg6Var.z;
        if (!kg6Var.c) {
            kg6Var.c = true;
            zg6 zg6Var2 = kg6Var.e;
            kg6Var.d = zg6Var2.W().getBoolean(kg6Var.a, kg6Var.b);
        }
        if (kg6Var.d) {
            U(j, j2);
        }
    }

    public final void U(long j, long j2) {
        G();
        ui6 ui6Var = (ui6) this.o;
        if (ui6Var.g()) {
            zg6 zg6Var = ui6Var.s;
            ui6.k(zg6Var);
            zg6Var.C.b(j);
            ui6Var.y.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.b(Long.valueOf(elapsedRealtime), "Session started, time");
            long j3 = j / 1000;
            Long valueOf = Long.valueOf(j3);
            mr6 mr6Var = ui6Var.A;
            ui6.l(mr6Var);
            mr6Var.g0(j, valueOf, "auto", "_sid");
            ui6.k(zg6Var);
            zg6Var.D.b(j3);
            zg6Var.z.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j3);
            ui6.l(mr6Var);
            mr6Var.d0(j, j2, bundle, "auto", "_s");
            String b = zg6Var.H.b();
            if (TextUtils.isEmpty(b)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", b);
            ui6.l(mr6Var);
            mr6Var.d0(j, j2, bundle2, "auto", "_ssr");
        }
    }
}
