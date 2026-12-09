package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s41 extends t92 implements mk2 {
    public a25 D;
    public v15 E;
    public v15 F;
    public v15 G;
    public t41 H;
    public u51 I;
    public dg4 J;
    public zf1 K;
    public f41 L;
    public long M;
    public h4 N;
    public final r41 O;
    public final r41 P;

    public s41(a25 a25Var, v15 v15Var, v15 v15Var2, v15 v15Var3, t41 t41Var, u51 u51Var, dg4 dg4Var, zf1 zf1Var, f41 f41Var) {
        super((byte) 1);
        this.D = a25Var;
        this.E = v15Var;
        this.F = v15Var2;
        this.G = v15Var3;
        this.H = t41Var;
        this.I = u51Var;
        this.J = dg4Var;
        this.K = zf1Var;
        this.L = f41Var;
        this.M = -9223372034707292160L;
        pd0.b(0, 0, 0, 0, 15);
        this.O = new r41(this, (byte) 0);
        this.P = new r41(this, (byte) 1);
    }

    @Override // defpackage.f53
    public final void W0() {
        this.M = -9223372034707292160L;
    }

    @Override // defpackage.t92, defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        char c;
        u15 u15Var;
        u15 u15Var2;
        o15 o15Var;
        u15 u15Var3;
        long j2;
        ar3 ar3Var;
        u15 u15Var4;
        t82 t82Var;
        ig igVar;
        hg hgVar;
        float f;
        Float f2;
        if (this.D.c() == this.D.d.getValue()) {
            this.N = null;
        } else if (this.N == null) {
            h4 g1 = g1();
            if (g1 == null) {
                g1 = g70.p;
            }
            this.N = g1;
        }
        boolean v = k33Var.v();
        t31 t31Var = t31.o;
        if (v) {
            ar3 e = d33Var.e(j);
            long j3 = (e.o << 32) | (e.p & 4294967295L);
            this.M = j3;
            return k33Var.z0((int) (j3 >> 32), (int) (j3 & 4294967295L), t31Var, new uf(e, (byte) 1));
        }
        if (!((Boolean) this.K.a()).booleanValue()) {
            ar3 e2 = d33Var.e(j);
            return k33Var.z0(e2.o, e2.p, t31Var, new uf(e2, (byte) 2));
        }
        f41 f41Var = this.L;
        v15 v15Var = f41Var.a;
        dg4 dg4Var = f41Var.b;
        v15 v15Var2 = f41Var.c;
        a25 a25Var = f41Var.d;
        t41 t41Var = f41Var.e;
        u51 u51Var = f41Var.f;
        v15 v15Var3 = f41Var.g;
        if (v15Var != null) {
            h41 h41Var = new h41(t41Var, u51Var, (byte) 0);
            if (dg4Var.e()) {
                c = ' ';
                f2 = Float.valueOf(dg4Var.f);
            } else {
                c = ' ';
                f2 = null;
            }
            u15Var = v15Var.a(h41Var, f2, null, new i41(t41Var, u51Var, dg4Var, (byte) 0));
        } else {
            c = ' ';
            u15Var = null;
        }
        if (v15Var2 != null) {
            h41 h41Var2 = new h41(t41Var, u51Var, (byte) 1);
            Float valueOf = dg4Var.e() ? Float.valueOf(dg4Var.g) : null;
            if (dg4Var.e()) {
                b75 b75Var = dg4Var.j;
                if (b75Var != null) {
                    float b = b75Var.b();
                    Float valueOf2 = Float.valueOf(b);
                    if (Float.isNaN(b)) {
                        valueOf2 = null;
                    }
                    if (valueOf2 != null) {
                        f = valueOf2.floatValue();
                        hgVar = new hg(f);
                    }
                }
                f = 0.0f;
                hgVar = new hg(f);
            } else {
                hgVar = null;
            }
            u15Var2 = v15Var2.a(h41Var2, valueOf, hgVar, new i41(t41Var, u51Var, dg4Var, (byte) 1));
        } else {
            u15Var2 = null;
        }
        if (a25Var.c() == d41.o) {
            s64 s64Var = t41Var.a.d;
            if (s64Var != null) {
                o15Var = new o15(s64Var.b);
            } else {
                s64 s64Var2 = u51Var.a.d;
                if (s64Var2 != null) {
                    o15Var = new o15(s64Var2.b);
                }
                o15Var = null;
            }
        } else {
            s64 s64Var3 = u51Var.a.d;
            if (s64Var3 != null) {
                o15Var = new o15(s64Var3.b);
            } else {
                s64 s64Var4 = t41Var.a.d;
                if (s64Var4 != null) {
                    o15Var = new o15(s64Var4.b);
                }
                o15Var = null;
            }
        }
        if (v15Var3 != null) {
            u15Var3 = v15Var3.a(ue.v, dg4Var.e() ? new o15(dg4Var.h) : null, null, new j41(o15Var, t41Var, u51Var, dg4Var));
        } else {
            u15Var3 = null;
        }
        j41 j41Var = new j41(dg4Var, u15Var, u15Var2, u15Var3);
        ar3 e3 = d33Var.e(j);
        long j4 = (e3.o << c) | (e3.p & 4294967295L);
        long j5 = !b92.a(this.M, -9223372034707292160L) ? this.M : j4;
        v15 v15Var4 = this.E;
        u15 a = v15Var4 != null ? v15Var4.a(this.O, null, null, new q41(this, j5, (byte) 0)) : null;
        long d = pd0.d(j, a != null ? ((b92) a.getValue()).a : j4);
        v15 v15Var5 = this.F;
        long j6 = v15Var5 != null ? ((t82) v15Var5.a(ue.y, null, null, new q41(this, j5, (byte) 2)).getValue()).a : 0L;
        v15 v15Var6 = this.G;
        if (v15Var6 != null) {
            dg4 dg4Var2 = this.J;
            if (dg4Var2.e()) {
                ar3Var = e3;
                t82Var = new t82(dg4Var2.i);
            } else {
                ar3Var = e3;
                t82Var = null;
            }
            if (this.J.e()) {
                float d2 = z65.d(0L);
                Float valueOf3 = Float.valueOf(d2);
                if (Float.isNaN(d2)) {
                    valueOf3 = null;
                }
                float floatValue = valueOf3 != null ? valueOf3.floatValue() : 0.0f;
                float e4 = z65.e(0L);
                Float valueOf4 = Float.valueOf(e4);
                if (Float.isNaN(e4)) {
                    valueOf4 = null;
                }
                j2 = d;
                igVar = new ig(floatValue, valueOf4 != null ? valueOf4.floatValue() : 0.0f);
            } else {
                j2 = d;
                igVar = null;
            }
            u15Var4 = v15Var6.a(this.P, t82Var, igVar, new q41(this, j5, (byte) 1));
        } else {
            j2 = d;
            ar3Var = e3;
            u15Var4 = null;
        }
        return k33Var.z0((int) (j2 >> c), (int) (j2 & 4294967295L), t31Var, new p41(this, u15Var4, j4, j5, j2, ar3Var, j6, j41Var));
    }

    public final h4 g1() {
        hy hyVar = g70.x;
        if (this.D.f().c(d41.o, d41.p)) {
            if (this.H.a.c != null) {
                return hyVar;
            }
            if (this.I.a.c != null) {
                return hyVar;
            }
            return null;
        }
        if (this.I.a.c != null) {
            return hyVar;
        }
        if (this.H.a.c != null) {
            return hyVar;
        }
        return null;
    }

    @Override // defpackage.mk2
    public final void q(ok2 ok2Var) {
    }
}
