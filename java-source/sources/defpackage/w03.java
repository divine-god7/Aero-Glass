package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class w03 extends u03 implements d33 {
    public final cb3 I;
    public LinkedHashMap K;
    public j33 M;
    public final d83 N;
    public long J = 0;
    public final x03 L = new x03(this);

    public w03(cb3 cb3Var) {
        this.I = cb3Var;
        d83 d83Var = gc3.a;
        this.N = new d83();
    }

    @Override // defpackage.u03
    public final u03 J0() {
        cb3 cb3Var = this.I.J;
        if (cb3Var != null) {
            return cb3Var.i1();
        }
        return null;
    }

    @Override // defpackage.u03
    public final ok2 K0() {
        return this.L;
    }

    @Override // defpackage.u03
    public final boolean M0() {
        return this.M != null;
    }

    @Override // defpackage.u03
    public final gl2 N0() {
        return this.I.I;
    }

    @Override // defpackage.u03
    public final j33 R0() {
        j33 j33Var = this.M;
        if (j33Var != null) {
            return j33Var;
        }
        throw ru3.d("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.u03
    public final u03 S0() {
        cb3 cb3Var = this.I.K;
        if (cb3Var != null) {
            return cb3Var.i1();
        }
        return null;
    }

    @Override // defpackage.u03
    public final long T0() {
        return this.J;
    }

    @Override // defpackage.u03
    public final void X0() {
        u0(this.J, 0.0f, null);
    }

    public final int Z0(i4 i4Var) {
        d83 d83Var = this.N;
        int d = d83Var.d(i4Var);
        if (d >= 0) {
            return d83Var.c[d];
        }
        return Integer.MIN_VALUE;
    }

    public final cb3 a1() {
        return this.I;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.I.b();
    }

    public final x03 b1() {
        return this.L;
    }

    public void c1() {
        R0().b();
    }

    public final void d1(long j) {
        if (!t82.a(this.J, j)) {
            this.J = j;
            cb3 cb3Var = this.I;
            a13 a13Var = cb3Var.I.U.q;
            if (a13Var != null) {
                a13Var.G0();
            }
            u03.V0(cb3Var);
        }
        if (this.C) {
            return;
        }
        G0(R0());
    }

    public final void e1(long j) {
        d1(t82.c(j, this.s));
    }

    public final long f1(w03 w03Var, boolean z) {
        long j = 0;
        while (!this.equals(w03Var)) {
            if (!this.z || !z) {
                j = t82.c(j, this.J);
            }
            cb3 cb3Var = this.I.K;
            cb3Var.getClass();
            this = cb3Var.i1();
            this.getClass();
        }
        return j;
    }

    public final void g1(j33 j33Var) {
        LinkedHashMap linkedHashMap;
        if (j33Var != null) {
            w0((j33Var.d() & 4294967295L) | (j33Var.g() << 32));
        } else {
            w0(0L);
        }
        if (!x92.j(this.M, j33Var) && j33Var != null && ((((linkedHashMap = this.K) != null && !linkedHashMap.isEmpty()) || !j33Var.a().isEmpty()) && !x92.j(j33Var.a(), this.K))) {
            a13 a13Var = this.I.I.U.q;
            a13Var.getClass();
            a13Var.F.g();
            LinkedHashMap linkedHashMap2 = this.K;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.K = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(j33Var.a());
        }
        this.M = j33Var;
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.I.I.N;
    }

    @Override // defpackage.ar3, defpackage.d33
    public final Object k() {
        return this.I.k();
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.I.n();
    }

    @Override // defpackage.ar3
    public final void u0(long j, float f, bg1 bg1Var) {
        d1(j);
        if (this.B) {
            return;
        }
        c1();
    }

    @Override // defpackage.u03, defpackage.q92
    public final boolean v() {
        return true;
    }
}
