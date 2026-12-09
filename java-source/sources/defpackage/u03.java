package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class u03 extends ar3 implements a63, xj3, k33 {
    public static final tf2 G = new tf2((byte) 1);
    public static final tf2 H = new tf2((byte) 2);
    public q83 A;
    public boolean B;
    public boolean C;
    public final v03 D = new v03(this, 0);
    public y44 E;
    public q83 F;
    public s03 t;
    public bg1 u;
    public pg1 v;
    public bg1 w;
    public cr3 x;
    public q83 y;
    public boolean z;

    public static void V0(cb3 cb3Var) {
        hl2 hl2Var;
        cb3 cb3Var2 = cb3Var.J;
        gl2 gl2Var = cb3Var.I;
        if (!x92.j(cb3Var2 != null ? cb3Var2.I : null, gl2Var)) {
            gl2Var.U.p.L.g();
            return;
        }
        n4 q = gl2Var.U.p.q();
        if (q == null || (hl2Var = ((h33) q).L) == null) {
            return;
        }
        hl2Var.g();
    }

    public abstract int A0(i4 i4Var);

    public boolean F() {
        return N0().I();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(final cr3 cr3Var, final long j, final long j2) {
        char c;
        long j3;
        long j4;
        long j5;
        gl2 gl2Var;
        int i;
        char c2;
        long j6;
        u03 S0;
        yj3 snapshotObserver;
        q83 q83Var = this.F;
        y44 y44Var = this.E;
        if (y44Var == null) {
            y44Var = new y44();
            this.E = y44Var;
        }
        y44 y44Var2 = y44Var;
        wj3 wj3Var = N0().B;
        if (wj3Var != null && (snapshotObserver = ((n6) wj3Var).getSnapshotObserver()) != null) {
            snapshotObserver.a.d(cr3Var, G, new zf1() { // from class: r03
                @Override // defpackage.zf1
                public final Object a() {
                    u03 u03Var = u03.this;
                    u03Var.U0().o = false;
                    u03Var.U0().p = j;
                    u03Var.U0().q = j2;
                    bg1 e = cr3Var.o.e();
                    if (e != null) {
                        e.k(u03Var.U0());
                    }
                    return t45.a;
                }
            });
        }
        boolean v = v();
        r83 r83Var = y44Var2.e;
        r83 r83Var2 = y44Var2.f;
        int i2 = y44Var2.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = y44Var2.d[i3];
            if (b == 3) {
                e22 e22Var = y44Var2.b[i3];
                e22Var.getClass();
                r83Var2.k(e22Var);
            } else if (b != 0 && q83Var != null) {
                e22 e22Var2 = y44Var2.b[i3];
                e22Var2.getClass();
                r83 r83Var3 = (r83) q83Var.k(e22Var2);
                if (r83Var3 != null) {
                    r83Var.j(r83Var3);
                }
            }
        }
        int i4 = y44Var2.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = y44Var2.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                e22[] e22VarArr = y44Var2.b;
                e22VarArr[i6 - i5] = e22VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = y44Var2.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            y44Var2.b[i8] = null;
        }
        y44Var2.a -= i5;
        u03 S02 = S0();
        Object[] objArr = r83Var2.b;
        long[] jArr = r83Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            e22 e22Var3 = (e22) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            u03 u03Var = S02 == null ? this : S02;
                            i = i9;
                            u03 u03Var2 = u03Var;
                            while (true) {
                                y44 y44Var3 = u03Var2.E;
                                if ((y44Var3 == null || aq.x0(y44Var3.b, e22Var3) < 0) && (S0 = u03Var2.S0()) != null) {
                                    u03Var2 = S0;
                                }
                            }
                            q83 q83Var2 = u03Var2.F;
                            r83 r83Var4 = q83Var2 != null ? (r83) q83Var2.k(e22Var3) : null;
                            if (r83Var4 != null) {
                                u03Var.W0(r83Var4);
                            }
                        } else {
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                    }
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                i9 = 8;
            }
        } else {
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        r83Var2.b();
        Object[] objArr2 = r83Var.b;
        long[] jArr2 = r83Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (gl2Var = (gl2) ((mb5) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (v) {
                                gl2Var.T(false);
                            } else {
                                gl2Var.V(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        r83Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0141 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G0(defpackage.j33 r28) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u03.G0(j33):void");
    }

    public abstract u03 J0();

    public abstract ok2 K0();

    public abstract boolean M0();

    public abstract gl2 N0();

    public abstract j33 R0();

    public abstract u03 S0();

    public abstract long T0();

    public final s03 U0() {
        s03 s03Var = this.t;
        if (s03Var != null) {
            return s03Var;
        }
        s03 s03Var2 = new s03(this);
        this.t = s03Var2;
        return s03Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(r83 r83Var) {
        gl2 gl2Var;
        Object[] objArr = r83Var.b;
        long[] jArr = r83Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (gl2Var = (gl2) ((mb5) objArr[(i << 3) + i3]).get()) != null) {
                        if (v()) {
                            gl2Var.T(false);
                        } else {
                            gl2Var.V(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract void X0();

    public final void Y0() {
        y44 y44Var = this.E;
        if (y44Var != null) {
            int i = y44Var.a;
            for (int i2 = 0; i2 < i; i2++) {
                y44Var.b[i2] = null;
                y44Var.c[i2] = Float.NaN;
                y44Var.d[i2] = 0;
            }
            y44Var.a = 0;
        }
        q83 q83Var = this.F;
        if (q83Var == null) {
            return;
        }
        Object[] objArr = q83Var.c;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            W0((r83) objArr[(i3 << 3) + i5]);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        q83Var.a();
    }

    @Override // defpackage.k33
    public final j33 Z(int i, int i2, Map map, bg1 bg1Var, bg1 bg1Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            h72.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new t03(i, i2, map, bg1Var, bg1Var2, this);
    }

    @Override // defpackage.ar3
    public final int l0(i4 i4Var) {
        int A0;
        if (!M0() || (A0 = A0(i4Var)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = i4Var instanceof j75;
        long j = this.s;
        return A0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    @Override // defpackage.a63
    public final void o(boolean z) {
        u03 S0 = S0();
        gl2 N0 = S0 != null ? S0.N0() : null;
        if (x92.j(N0, N0())) {
            this.z = z;
            return;
        }
        if ((N0 != null ? N0.U.d : null) != cl2.q) {
            if ((N0 != null ? N0.U.d : null) != cl2.r) {
                return;
            }
        }
        this.z = z;
    }

    @Override // defpackage.q92
    public boolean v() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y0(defpackage.gl2 r32, defpackage.e22 r33) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u03.y0(gl2, e22):void");
    }
}
