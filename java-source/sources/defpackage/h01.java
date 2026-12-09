package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface h01 extends tu0 {
    static void E(h01 h01Var, ha haVar, long j, float f, ux5 ux5Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            ux5Var = b81.k;
        }
        h01Var.h0(haVar, j, f2, ux5Var);
    }

    static void G(h01 h01Var, w00 w00Var, long j, long j2, float f, ux5 ux5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        h01Var.b0(w00Var, j3, (i2 & 4) != 0 ? Q0(h01Var.d(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? b81.k : ux5Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void H0(h01 h01Var, long j, long j2, long j3, float f, int i, ia iaVar, int i2) {
        h01Var.C(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : iaVar);
    }

    static void J(h01 h01Var, long j, long j2, long j3, long j4, ux5 ux5Var, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        h01Var.H(j, j5, (i & 4) != 0 ? Q0(h01Var.d(), j5) : j3, j4, (i & 16) != 0 ? b81.k : ux5Var);
    }

    static void P0(h01 h01Var, w00 w00Var, long j, long j2, float f, float f2, int i) {
        int i2 = (i & 16) != 0 ? 0 : 1;
        if ((i & 64) != 0) {
            f2 = 1.0f;
        }
        h01Var.E0(w00Var, j, j2, f, i2, f2);
    }

    static void Q(h01 h01Var, long j, long j2, long j3, float f, to4 to4Var, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        h01Var.C0(j, j4, (i2 & 4) != 0 ? Q0(h01Var.d(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? b81.k : to4Var, (i2 & 64) != 0 ? 3 : i);
    }

    static long Q0(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    static void W(h01 h01Var, z8 z8Var, float f, jy jyVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 16) != 0) {
            jyVar = null;
        }
        h01Var.D0(z8Var, f, jyVar);
    }

    static void a0(h01 h01Var, long j, float f, long j2, float f2, ux5 ux5Var, int i) {
        if ((i & 2) != 0) {
            f = rh4.b(h01Var.d()) / 2.0f;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            j2 = h01Var.o0();
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        h01Var.k0(j, f3, j3, f2, (i & 16) != 0 ? b81.k : ux5Var);
    }

    static void i0(h01 h01Var, long j, long j2, long j3, float f, to4 to4Var, int i) {
        h01Var.m(j, j2, j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? b81.k : to4Var);
    }

    static void p0(il2 il2Var, tt1 tt1Var, bg1 bg1Var) {
        long d = il2Var.o.d();
        tt1Var.e(il2Var, il2Var.getLayoutDirection(), (((int) Float.intBitsToFloat((int) (d >> 32))) << 32) | (((int) Float.intBitsToFloat((int) (d & 4294967295L))) & 4294967295L), new o4(il2Var, il2Var.p, bg1Var, (byte) 1));
    }

    static void s(h01 h01Var, z8 z8Var, long j, long j2, long j3, long j4, float f, d80 d80Var, int i, int i2) {
        long j5 = (i2 & 2) != 0 ? 0L : j;
        long width = (i2 & 4) != 0 ? (z8Var.a.getWidth() << 32) | (z8Var.a.getHeight() & 4294967295L) : j2;
        h01Var.f(z8Var, j5, width, (i2 & 8) == 0 ? j3 : 0L, (i2 & 16) != 0 ? width : j4, (i2 & 32) != 0 ? 1.0f : f, (i2 & 128) != 0 ? null : d80Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void s0(h01 h01Var, w00 w00Var, float f, long j, float f2, int i) {
        if ((i & 2) != 0) {
            f = rh4.b(h01Var.d()) / 2.0f;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            j = h01Var.o0();
        }
        long j2 = j;
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        h01Var.R(w00Var, f3, j2, f2);
    }

    static void u(h01 h01Var, long j, float f, float f2, boolean z, long j2, long j3, ux5 ux5Var, int i) {
        long j4 = (i & 16) != 0 ? 0L : j2;
        h01Var.m0(j, f, f2, z, j4, (i & 32) != 0 ? Q0(h01Var.d(), j4) : j3, (i & 128) != 0 ? b81.k : ux5Var);
    }

    static void w(h01 h01Var, ha haVar, w00 w00Var, float f, to4 to4Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        ux5 ux5Var = to4Var;
        if ((i & 8) != 0) {
            ux5Var = b81.k;
        }
        h01Var.f0(haVar, w00Var, f2, ux5Var, (i & 32) != 0 ? 3 : 0);
    }

    static void y(h01 h01Var, w00 w00Var, long j, long j2, long j3, ux5 ux5Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        h01Var.c0(w00Var, j4, (i & 4) != 0 ? Q0(h01Var.d(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? b81.k : ux5Var);
    }

    void B(rx3 rx3Var, long j, long j2, ux5 ux5Var);

    void C(long j, long j2, long j3, float f, int i, ia iaVar);

    void C0(long j, long j2, long j3, float f, ux5 ux5Var, int i);

    void D0(z8 z8Var, float f, d80 d80Var);

    void E0(w00 w00Var, long j, long j2, float f, int i, float f2);

    void H(long j, long j2, long j3, long j4, ux5 ux5Var);

    void I0(bs2 bs2Var, long j, long j2, ux5 ux5Var);

    sk L();

    void R(w00 w00Var, float f, long j, float f2);

    void b0(w00 w00Var, long j, long j2, float f, ux5 ux5Var, int i);

    void c0(w00 w00Var, long j, long j2, long j3, float f, ux5 ux5Var);

    default long d() {
        return L().t();
    }

    void f(z8 z8Var, long j, long j2, long j3, long j4, float f, d80 d80Var, int i);

    void f0(ha haVar, w00 w00Var, float f, ux5 ux5Var, int i);

    pk2 getLayoutDirection();

    void h0(ha haVar, long j, float f, ux5 ux5Var);

    void k0(long j, float f, long j2, float f2, ux5 ux5Var);

    void m(long j, long j2, long j3, float f, ux5 ux5Var);

    void m0(long j, float f, float f2, boolean z, long j2, long j3, ux5 ux5Var);

    default long o0() {
        return d7.v(L().t());
    }
}
