package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fq extends f53 implements xk2 {
    public float C;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.C) : d33Var.j0(i);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        long f1 = f1(true, j);
        byte b = 0;
        if (b92.a(f1, 0L)) {
            f1 = e1(true, j);
            if (b92.a(f1, 0L)) {
                f1 = h1(true, j);
                if (b92.a(f1, 0L)) {
                    f1 = g1(true, j);
                    if (b92.a(f1, 0L)) {
                        f1 = f1(false, j);
                        if (b92.a(f1, 0L)) {
                            f1 = e1(false, j);
                            if (b92.a(f1, 0L)) {
                                f1 = h1(false, j);
                                if (b92.a(f1, 0L)) {
                                    f1 = g1(false, j);
                                    if (b92.a(f1, 0L)) {
                                        f1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!b92.a(f1, 0L)) {
            int i = (int) (f1 >> 32);
            int i2 = (int) (4294967295L & f1);
            if (!((i >= 0) & (i2 >= 0))) {
                j72.a("width and height must be >= 0");
            }
            j = pd0.h(i, i, i2, i2);
        }
        ar3 e = d33Var.e(j);
        return k33Var.z0(e.o, e.p, t31.o, new eq(e, b));
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.C) : d33Var.V(i);
    }

    public final long e1(boolean z, long j) {
        int round;
        int g = od0.g(j);
        if (g == Integer.MAX_VALUE || (round = Math.round(g * this.C)) <= 0) {
            return 0L;
        }
        if (!z || sv0.c(round, g, j)) {
            return (round << 32) | (g & 4294967295L);
        }
        return 0L;
    }

    public final long f1(boolean z, long j) {
        int round;
        int h = od0.h(j);
        if (h == Integer.MAX_VALUE || (round = Math.round(h / this.C)) <= 0) {
            return 0L;
        }
        if (!z || sv0.c(h, round, j)) {
            return (h << 32) | (round & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.C) : d33Var.g0(i);
    }

    public final long g1(boolean z, long j) {
        int i = od0.i(j);
        int round = Math.round(i * this.C);
        if (round <= 0) {
            return 0L;
        }
        if (!z || sv0.c(round, i, j)) {
            return (round << 32) | (i & 4294967295L);
        }
        return 0L;
    }

    public final long h1(boolean z, long j) {
        int j2 = od0.j(j);
        int round = Math.round(j2 / this.C);
        if (round <= 0) {
            return 0L;
        }
        if (!z || sv0.c(j2, round, j)) {
            return (j2 << 32) | (round & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.C) : d33Var.g(i);
    }
}
