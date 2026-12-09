package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mn5 extends l06 {
    public final ui6 a;
    public final mr6 b;

    public mn5(ui6 ui6Var) {
        o35.t(ui6Var);
        this.a = ui6Var;
        mr6 mr6Var = ui6Var.A;
        ui6.l(mr6Var);
        this.b = mr6Var;
    }

    @Override // defpackage.pr6
    public final void c(String str, String str2, Bundle bundle) {
        mr6 mr6Var = this.b;
        ui6 ui6Var = (ui6) mr6Var.o;
        ui6Var.y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        ui6Var.y.getClass();
        mr6Var.a0(str, str2, bundle, true, true, currentTimeMillis, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.pr6
    public final long d() {
        vy6 vy6Var = this.a.w;
        ui6.k(vy6Var);
        return vy6Var.U0();
    }

    @Override // defpackage.pr6
    public final void e(String str, String str2, Bundle bundle) {
        mr6 mr6Var = this.a.A;
        ui6.l(mr6Var);
        mr6Var.j0(str, str2, bundle);
    }

    @Override // defpackage.pr6
    public final String f() {
        ld6 ld6Var = ((ui6) this.b.o).z;
        ui6.l(ld6Var);
        nc6 nc6Var = ld6Var.q;
        if (nc6Var != null) {
            return nc6Var.a;
        }
        return null;
    }

    @Override // defpackage.pr6
    public final String g() {
        ld6 ld6Var = ((ui6) this.b.o).z;
        ui6.l(ld6Var);
        nc6 nc6Var = ld6Var.q;
        if (nc6Var != null) {
            return nc6Var.b;
        }
        return null;
    }

    @Override // defpackage.pr6
    public final List h(String str, String str2) {
        mr6 mr6Var = this.b;
        ui6 ui6Var = (ui6) mr6Var.o;
        xb6 xb6Var = ui6Var.u;
        gf6 gf6Var = ui6Var.t;
        ui6.m(xb6Var);
        if (xb6Var.Y()) {
            ui6.m(gf6Var);
            gf6Var.t.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (av6.u()) {
            ui6.m(gf6Var);
            gf6Var.t.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        xb6 xb6Var2 = ui6Var.u;
        ui6.m(xb6Var2);
        xb6Var2.c0(atomicReference, 5000L, "get conditional user properties", new ge5(mr6Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return vy6.O0(list);
        }
        ui6.m(gf6Var);
        gf6Var.t.b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // defpackage.pr6
    public final void i(Bundle bundle) {
        mr6 mr6Var = this.b;
        ((ui6) mr6Var.o).y.getClass();
        mr6Var.i0(bundle, System.currentTimeMillis());
    }

    @Override // defpackage.pr6
    public final int j(String str) {
        mr6 mr6Var = this.b;
        mr6Var.getClass();
        o35.q(str);
        aw5 aw5Var = ((ui6) mr6Var.o).r;
        return 25;
    }

    @Override // defpackage.pr6
    public final String k() {
        return (String) this.b.u.get();
    }

    @Override // defpackage.pr6
    public final void l(String str) {
        ui6 ui6Var = this.a;
        e36 e36Var = ui6Var.B;
        ui6.j(e36Var);
        ui6Var.y.getClass();
        e36Var.T(str, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.pr6
    public final String m() {
        return this.b.k0();
    }

    @Override // defpackage.pr6
    public final Map n(String str, String str2, boolean z) {
        mr6 mr6Var = this.b;
        ui6 ui6Var = (ui6) mr6Var.o;
        xb6 xb6Var = ui6Var.u;
        gf6 gf6Var = ui6Var.t;
        ui6.m(xb6Var);
        if (xb6Var.Y()) {
            ui6.m(gf6Var);
            gf6Var.t.a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (av6.u()) {
            ui6.m(gf6Var);
            gf6Var.t.a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        xb6 xb6Var2 = ui6Var.u;
        ui6.m(xb6Var2);
        xb6Var2.c0(atomicReference, 5000L, "get user properties", new sn6(mr6Var, atomicReference, str, str2, z));
        List<ky6> list = (List) atomicReference.get();
        if (list == null) {
            ui6.m(gf6Var);
            gf6Var.t.b(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        xp xpVar = new xp(list.size());
        for (ky6 ky6Var : list) {
            Object b = ky6Var.b();
            if (b != null) {
                xpVar.put(ky6Var.p, b);
            }
        }
        return xpVar;
    }

    @Override // defpackage.pr6
    public final void o(String str) {
        ui6 ui6Var = this.a;
        e36 e36Var = ui6Var.B;
        ui6.j(e36Var);
        ui6Var.y.getClass();
        e36Var.S(str, SystemClock.elapsedRealtime());
    }
}
