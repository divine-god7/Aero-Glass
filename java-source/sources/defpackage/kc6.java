package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kc6 extends u56 {
    public long p;
    public long q;
    public final qa6 r;

    public kc6(ui6 ui6Var) {
        super(ui6Var);
        this.r = new qa6(this, (ui6) this.o, (byte) 1);
        ((ui6) this.o).y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.p = elapsedRealtime;
        this.q = elapsedRealtime;
    }

    public final boolean S(boolean z, boolean z2, long j) {
        G();
        ui6 ui6Var = (ui6) this.o;
        boolean g = ui6Var.g();
        gf6 gf6Var = ui6Var.t;
        if (g) {
            zg6 zg6Var = ui6Var.s;
            ui6.k(zg6Var);
            pg6 pg6Var = zg6Var.C;
            ui6Var.y.getClass();
            pg6Var.b(System.currentTimeMillis());
        }
        long j2 = j - this.p;
        if (!z && j2 < 1000) {
            ui6.m(gf6Var);
            gf6Var.B.b(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.q;
            this.q = j;
        }
        ui6.m(gf6Var);
        gf6Var.B.b(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !ui6Var.r.f0();
        ld6 ld6Var = ui6Var.z;
        ui6.l(ld6Var);
        vy6.T0(ld6Var.Y(z3), bundle, true);
        if (!z2) {
            mr6 mr6Var = ui6Var.A;
            ui6.l(mr6Var);
            mr6Var.c0("auto", "_e", bundle);
        }
        this.p = j;
        qa6 qa6Var = this.r;
        qa6Var.d();
        qa6Var.b(((Long) xc6.v0.a(null)).longValue());
        return true;
    }
}
