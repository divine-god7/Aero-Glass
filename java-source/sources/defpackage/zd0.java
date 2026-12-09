package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zd0 extends f53 implements lc0, n33 {
    public li3 C;
    public final x84 D;
    public boolean E;
    public s00 F;
    public final m84 G;
    public boolean I;
    public boolean K;
    public final j00 H = new j00((byte) 0);
    public long J = -1;

    public zd0(li3 li3Var, x84 x84Var, boolean z, s00 s00Var, m84 m84Var) {
        this.C = li3Var;
        this.D = x84Var;
        this.E = z;
        this.F = s00Var;
        this.G = m84Var;
    }

    public static boolean g1(zd0 zd0Var, vy3 vy3Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = zd0Var.f1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long i1 = zd0Var.i1(vy3Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (i1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (i1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.n33
    public final void c(long j) {
        int p;
        long f1 = f1();
        this.J = j;
        int ordinal = this.C.ordinal();
        if (ordinal == 0) {
            p = x92.p((int) (j & 4294967295L), (int) (f1 & 4294967295L));
        } else {
            if (ordinal != 1) {
                kp.r();
                return;
            }
            p = x92.p((int) (j >> 32), (int) (f1 >> 32));
        }
        if (p >= 0) {
            return;
        }
        long j2 = !this.E ? this.C == li3.o ? (((int) (f1 & 4294967295L)) - ((int) (j & 4294967295L))) & 4294967295L : (((int) (f1 >> 32)) - ((int) (j >> 32))) << 32 : 0L;
        vy3 vy3Var = (vy3) this.G.a();
        if (vy3Var == null || this.K || this.I || !g1(this, vy3Var, f1, 0L, 2) || g1(this, vy3Var, 0L, j2, 1)) {
            return;
        }
        this.I = true;
        h1(j2);
    }

    public final float e1(s00 s00Var, long j) {
        float f;
        vy3 vy3Var;
        int compare;
        long j2 = this.J;
        z83 z83Var = this.H.a;
        int i = z83Var.q - 1;
        Object[] objArr = z83Var.o;
        if (i < objArr.length) {
            vy3Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                vy3 vy3Var2 = (vy3) ((wd0) objArr[i]).a.a();
                if (vy3Var2 != null) {
                    long e = vy3Var2.e();
                    long j0 = x92.j0(f1());
                    f = 0.0f;
                    int ordinal = this.C.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(Float.intBitsToFloat((int) (e & 4294967295L)), Float.intBitsToFloat((int) (j0 & 4294967295L)));
                    } else {
                        if (ordinal != 1) {
                            kp.r();
                            return 0.0f;
                        }
                        compare = Float.compare(Float.intBitsToFloat((int) (e >> 32)), Float.intBitsToFloat((int) (j0 >> 32)));
                    }
                    if (compare <= 0) {
                        vy3Var = vy3Var2;
                    } else if (vy3Var == null) {
                        vy3Var = vy3Var2;
                    }
                }
                i--;
            }
        } else {
            f = 0.0f;
            vy3Var = null;
        }
        if (vy3Var == null) {
            vy3 vy3Var3 = this.I ? (vy3) this.G.a() : null;
            if (vy3Var3 == null) {
                return f;
            }
            vy3Var = vy3Var3;
        }
        long j02 = x92.j0(j2);
        int ordinal2 = this.C.ordinal();
        if (ordinal2 == 0) {
            float f2 = vy3Var.b;
            return s00Var.a(f2 - ((int) (j & 4294967295L)), vy3Var.d - f2, Float.intBitsToFloat((int) (j02 & 4294967295L)));
        }
        if (ordinal2 == 1) {
            float f3 = vy3Var.a;
            return s00Var.a(f3 - ((int) (j >> 32)), vy3Var.c - f3, Float.intBitsToFloat((int) (j02 >> 32)));
        }
        kp.r();
        return f;
    }

    public final long f1() {
        long j = this.J;
        if (b92.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void h1(long j) {
        s00 s00Var = this.F;
        if (s00Var == null) {
            s00Var = (s00) x92.s(this, u00.a);
        }
        s00 s00Var2 = s00Var;
        if (this.K) {
            k72.c("launchAnimation called when previous animation was running");
        }
        s00 s00Var3 = this.F;
        if (s00Var3 == null) {
            s00Var3 = (s00) x92.s(this, u00.a);
        }
        s00Var3.getClass();
        s00.a.getClass();
        kp0.M(S0(), null, new yd0(this, new m55(r00.b), s00Var2, j, null), 1);
    }

    public final long i1(vy3 vy3Var, long j, long j2) {
        long j0 = x92.j0(j);
        int ordinal = this.C.ordinal();
        if (ordinal == 0) {
            s00 s00Var = this.F;
            if (s00Var == null) {
                s00Var = (s00) x92.s(this, u00.a);
            }
            float f = vy3Var.b;
            float a = s00Var.a(f - ((int) (j2 & 4294967295L)), vy3Var.d - f, Float.intBitsToFloat((int) (j0 & 4294967295L)));
            return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(a) & 4294967295L);
        }
        if (ordinal != 1) {
            kp.r();
            return 0L;
        }
        s00 s00Var2 = this.F;
        if (s00Var2 == null) {
            s00Var2 = (s00) x92.s(this, u00.a);
        }
        float f2 = vy3Var.a;
        return (Float.floatToRawIntBits(s00Var2.a(f2 - ((int) (j2 >> 32)), vy3Var.c - f2, Float.intBitsToFloat((int) (j0 >> 32)))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
    }
}
