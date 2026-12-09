package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x03 implements ok2 {
    public final w03 o;

    public x03(w03 w03Var) {
        this.o = w03Var;
    }

    @Override // defpackage.ok2
    public final void I(float[] fArr) {
        this.o.a1().I(fArr);
    }

    @Override // defpackage.ok2
    public final long K(ok2 ok2Var, long j) {
        boolean z = ok2Var instanceof x03;
        w03 w03Var = this.o;
        if (!z) {
            w03 a = v47.a(w03Var);
            long K = K(a.b1(), j);
            float T0 = (int) (a.T0() & 4294967295L);
            long e = qc3.e(K, (Float.floatToRawIntBits(T0) & 4294967295L) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
            cb3 a1 = a.a1();
            if (!a1.k1().B) {
                h72.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            a1.u1();
            cb3 cb3Var = a1.K;
            if (cb3Var == null) {
                cb3Var = a.a1();
                cb3Var.getClass();
            }
            return qc3.f(e, cb3Var.K(ok2Var, 0L));
        }
        w03 w03Var2 = ((x03) ok2Var).o;
        w03Var2.a1().u1();
        w03 i1 = w03Var.a1().g1(w03Var2.a1()).i1();
        if (i1 != null) {
            long b = t82.b(t82.c(w03Var2.f1(i1, false), u42.M(j)), w03Var.f1(i1, false));
            return (Float.floatToRawIntBits((int) (b >> 32)) << 32) | (Float.floatToRawIntBits((int) (b & 4294967295L)) & 4294967295L);
        }
        w03 a2 = v47.a(w03Var2);
        long c = t82.c(t82.c(w03Var2.f1(a2, false), a2.T0()), u42.M(j));
        w03 a3 = v47.a(w03Var);
        long b2 = t82.b(c, t82.c(w03Var.f1(a3, false), a3.T0()));
        long floatToRawIntBits = Float.floatToRawIntBits((int) (b2 >> 32));
        long floatToRawIntBits2 = Float.floatToRawIntBits((int) (b2 & 4294967295L)) & 4294967295L;
        cb3 cb3Var2 = a3.a1().K;
        cb3Var2.getClass();
        cb3 cb3Var3 = a2.a1().K;
        cb3Var3.getClass();
        return cb3Var2.K(cb3Var3, floatToRawIntBits2 | (floatToRawIntBits << 32));
    }

    @Override // defpackage.ok2
    public final void M(ok2 ok2Var, float[] fArr) {
        this.o.a1().M(ok2Var, fArr);
    }

    @Override // defpackage.ok2
    public final vy3 N(ok2 ok2Var, boolean z) {
        return this.o.a1().N(ok2Var, z);
    }

    @Override // defpackage.ok2
    public final long S() {
        w03 w03Var = this.o;
        return (w03Var.o << 32) | (w03Var.p & 4294967295L);
    }

    @Override // defpackage.ok2
    public final long U(long j) {
        return this.o.a1().U(qc3.f(j, a()));
    }

    public final long a() {
        w03 w03Var = this.o;
        w03 a = v47.a(w03Var);
        return qc3.e(K(a.K0(), 0L), w03Var.a1().K(a.a1(), 0L));
    }

    @Override // defpackage.ok2
    public final long c(long j) {
        return this.o.a1().c(qc3.f(j, a()));
    }

    @Override // defpackage.ok2
    public final boolean e0() {
        return this.o.a1().k1().B;
    }

    @Override // defpackage.ok2
    public final long h(long j) {
        return qc3.f(this.o.a1().h(j), a());
    }

    @Override // defpackage.ok2
    public final long j(long j) {
        return this.o.a1().j(qc3.f(j, a()));
    }

    @Override // defpackage.ok2
    public final ok2 l() {
        w03 i1;
        if (!e0()) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        cb3 cb3Var = this.o.a1().I.T.d.K;
        if (cb3Var == null || (i1 = cb3Var.i1()) == null) {
            return null;
        }
        return i1.K0();
    }

    @Override // defpackage.ok2
    public final long t(ok2 ok2Var, long j) {
        return K(ok2Var, j);
    }

    @Override // defpackage.ok2
    public final long x(long j) {
        return qc3.f(this.o.a1().x(j), a());
    }
}
