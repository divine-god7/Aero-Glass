package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ld6 extends e86 {
    public volatile nc6 q;
    public volatile nc6 r;
    public nc6 s;
    public final ConcurrentHashMap t;
    public s36 u;
    public volatile boolean v;
    public volatile nc6 w;
    public nc6 x;
    public boolean y;
    public final Object z;

    public ld6(ui6 ui6Var) {
        super(ui6Var);
        this.z = new Object();
        this.t = new ConcurrentHashMap();
    }

    @Override // defpackage.e86
    public final boolean U() {
        return false;
    }

    public final void V(String str, nc6 nc6Var, boolean z) {
        nc6 nc6Var2;
        nc6 nc6Var3 = this.q == null ? this.r : this.q;
        if (nc6Var.b == null) {
            nc6Var2 = new nc6(nc6Var.a, str != null ? a0(str) : null, nc6Var.c, nc6Var.e, nc6Var.f, nc6Var.g);
        } else {
            nc6Var2 = nc6Var;
        }
        this.r = this.q;
        this.q = nc6Var2;
        ui6 ui6Var = (ui6) this.o;
        ui6Var.y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.b0(new uc6(this, nc6Var2, nc6Var3, elapsedRealtime, z));
    }

    public final void W(nc6 nc6Var, boolean z, long j) {
        ui6 ui6Var = (ui6) this.o;
        e36 e36Var = ui6Var.B;
        ui6.j(e36Var);
        ui6Var.y.getClass();
        e36Var.U(SystemClock.elapsedRealtime());
        boolean z2 = nc6Var != null && nc6Var.d;
        vd6 vd6Var = ui6Var.v;
        ui6.l(vd6Var);
        if (!vd6Var.t.S(z2, z, j) || nc6Var == null) {
            return;
        }
        nc6Var.d = false;
    }

    public final nc6 X(s36 s36Var) {
        o35.t(s36Var);
        Integer valueOf = Integer.valueOf(s36Var.o);
        ConcurrentHashMap concurrentHashMap = this.t;
        nc6 nc6Var = (nc6) concurrentHashMap.get(valueOf);
        if (nc6Var == null) {
            String str = s36Var.p;
            String a0 = str == null ? "Activity" : a0(str);
            vy6 vy6Var = ((ui6) this.o).w;
            ui6.k(vy6Var);
            nc6Var = new nc6(null, a0, vy6Var.U0(), false, 0L, 0L);
            concurrentHashMap.put(valueOf, nc6Var);
        }
        return this.w != null ? this.w : nc6Var;
    }

    public final nc6 Y(boolean z) {
        S();
        G();
        nc6 nc6Var = this.s;
        return !z ? nc6Var : nc6Var != null ? nc6Var : this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(defpackage.nc6 r20, defpackage.nc6 r21, long r22, boolean r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld6.Z(nc6, nc6, long, boolean, android.os.Bundle):void");
    }

    public final String a0(String str) {
        String[] split = str.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : "";
        ui6 ui6Var = (ui6) this.o;
        int length2 = str2.length();
        ui6Var.r.getClass();
        if (length2 <= 500) {
            return str2;
        }
        ui6Var.r.getClass();
        return str2.substring(0, 500);
    }

    public final void b0(s36 s36Var, Bundle bundle) {
        Bundle bundle2;
        if (!((ui6) this.o).r.f0() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.t.put(Integer.valueOf(s36Var.o), new nc6(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id"), false, 0L, 0L));
    }
}
