package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e36 extends u56 {
    public final xp p;
    public final xp q;
    public long r;

    public e36(ui6 ui6Var) {
        super(ui6Var);
        this.q = new xp(0);
        this.p = new xp(0);
    }

    public final void S(String str, long j) {
        ui6 ui6Var = (ui6) this.o;
        if (str == null || str.length() == 0) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Ad unit id must be a non-empty string");
        } else {
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new nn5(this, str, j, (byte) 0));
        }
    }

    public final void T(String str, long j) {
        ui6 ui6Var = (ui6) this.o;
        if (str == null || str.length() == 0) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Ad unit id must be a non-empty string");
        } else {
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new nn5(this, str, j, (byte) 1));
        }
    }

    public final void U(long j) {
        ld6 ld6Var = ((ui6) this.o).z;
        ui6.l(ld6Var);
        nc6 Y = ld6Var.Y(false);
        xp xpVar = this.p;
        Iterator it = ((up) xpVar.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            W(str, j - ((Long) xpVar.get(str)).longValue(), Y);
        }
        if (!xpVar.isEmpty()) {
            V(j - this.r, Y);
        }
        X(j);
    }

    public final void V(long j, nc6 nc6Var) {
        ui6 ui6Var = (ui6) this.o;
        if (nc6Var == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.B.b(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            vy6.T0(nc6Var, bundle, true);
            mr6 mr6Var = ui6Var.A;
            ui6.l(mr6Var);
            mr6Var.c0("am", "_xa", bundle);
        }
    }

    public final void W(String str, long j, nc6 nc6Var) {
        ui6 ui6Var = (ui6) this.o;
        if (nc6Var == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.B.b(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            vy6.T0(nc6Var, bundle, true);
            mr6 mr6Var = ui6Var.A;
            ui6.l(mr6Var);
            mr6Var.c0("am", "_xu", bundle);
        }
    }

    public final void X(long j) {
        xp xpVar = this.p;
        Iterator it = ((up) xpVar.keySet()).iterator();
        while (it.hasNext()) {
            xpVar.put((String) it.next(), Long.valueOf(j));
        }
        if (xpVar.isEmpty()) {
            return;
        }
        this.r = j;
    }
}
