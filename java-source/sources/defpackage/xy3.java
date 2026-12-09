package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xy3 {
    public final r82 a;
    public final n6 b;
    public final v73 c;
    public final by4 d;
    public final h83 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public x5 i;
    public long j;
    public final e9 k;
    public final p83 l;

    public xy3(s73 s73Var, n6 n6Var) {
        this.a = s73Var;
        this.b = n6Var;
        v73 v73Var = new v73();
        v73Var.b = new long[192];
        v73Var.c = new long[192];
        this.c = v73Var;
        this.d = new by4();
        this.e = new h83();
        this.j = -1L;
        this.k = new e9(this, (byte) 22);
        this.l = new p83();
    }

    public static boolean c(cb3 cb3Var) {
        uj3 uj3Var = cb3Var.h0;
        return (uj3Var == null || w70.N(((vt1) uj3Var).b())) ? false : true;
    }

    public static long f(gl2 gl2Var) {
        wa3 wa3Var = gl2Var.T;
        cb3 cb3Var = wa3Var.d;
        long j = 0;
        for (cb3 cb3Var2 = wa3Var.c; cb3Var2 != null && cb3Var2 != cb3Var; cb3Var2 = cb3Var2.K) {
            if (c(cb3Var2)) {
                return 9223372034707292159L;
            }
            j = t82.c(j, cb3Var2.T);
        }
        return j;
    }

    public static void i(gl2 gl2Var) {
        if (!gl2Var.q || c(gl2Var.T.d)) {
            return;
        }
        gl2Var.q = false;
        if (gl2Var.s) {
            gl2Var.r = f(gl2Var);
            gl2Var.s = false;
        }
        if (t82.a(gl2Var.r, 9223372034707292159L)) {
            return;
        }
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            i((gl2) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy3.a():void");
    }

    public final long b(gl2 gl2Var) {
        if (gl2Var.u == -4) {
            return 9223372034707292159L;
        }
        return (((int) r4) & 4294967295L) | (((int) (((long[]) this.c.b)[d(gl2Var)] >> 32)) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(defpackage.gl2 r8) {
        /*
            r7 = this;
            int r0 = r8.u
            r1 = -4
            if (r0 != r1) goto L7
        L5:
            r0 = r1
            goto L3b
        L7:
            int r2 = r8.p
            v73 r7 = r7.c
            java.lang.Object r3 = r7.b
            long[] r3 = (long[]) r3
            r4 = 33554431(0x1ffffff, float:9.403954E-38)
            if (r0 < 0) goto L25
            int r5 = r7.a
            int r5 = r5 + (-2)
            if (r0 >= r5) goto L25
            int r5 = r0 + 2
            r5 = r3[r5]
            int r5 = (int) r5
            r5 = r5 & r4
            r6 = r2 & r4
            if (r5 != r6) goto L25
            goto L3b
        L25:
            r0 = r2 & r4
            int r7 = r7.a
            r2 = 0
        L2a:
            int r5 = r7 + (-2)
            if (r2 >= r5) goto L5
            int r5 = r2 + 2
            r5 = r3[r5]
            int r5 = (int) r5
            r5 = r5 & r4
            if (r5 != r0) goto L38
            r0 = r2
            goto L3b
        L38:
            int r2 = r2 + 3
            goto L2a
        L3b:
            if (r0 == r1) goto L3e
            goto L56
        L3e:
            int r7 = r8.p
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LayoutNode "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = " not found in RectList"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            defpackage.h72.a(r7)
        L56:
            r8.u = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy3.d(gl2):int");
    }

    public final void e(gl2 gl2Var) {
        gl2Var.q = true;
        wa3 wa3Var = gl2Var.T;
        cb3 cb3Var = wa3Var.d;
        h33 h33Var = gl2Var.U.p;
        int q0 = h33Var.q0();
        float n0 = h33Var.n0();
        p83 p83Var = this.l;
        p83Var.a = 0.0f;
        p83Var.b = 0.0f;
        p83Var.c = q0;
        p83Var.d = n0;
        while (true) {
            if (cb3Var == null) {
                break;
            }
            gl2 gl2Var2 = cb3Var.I;
            if (cb3Var == gl2Var2.T.d && !gl2Var2.q) {
                if (!t82.a(b(gl2Var2), 9223372034707292159L)) {
                    p83Var.c((Float.floatToRawIntBits((int) (r9 >> 32)) << 32) | (Float.floatToRawIntBits((int) (r9 & 4294967295L)) & 4294967295L));
                    break;
                }
            }
            uj3 uj3Var = cb3Var.h0;
            if (uj3Var != null) {
                float[] b = ((vt1) uj3Var).b();
                if (!w70.N(b)) {
                    c33.c(b, p83Var);
                }
            }
            long j = cb3Var.T;
            p83Var.c((4294967295L & Float.floatToRawIntBits((int) (j & 4294967295L))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
            cb3Var = cb3Var.K;
        }
        int i = (int) p83Var.a;
        int i2 = (int) p83Var.b;
        int i3 = (int) p83Var.c;
        int i4 = (int) p83Var.d;
        int i5 = gl2Var.p;
        int i6 = gl2Var.u;
        v73 v73Var = this.c;
        if (i6 != -4) {
            int d = d(gl2Var);
            long[] jArr = (long[]) v73Var.b;
            jArr[d] = (i << 32) | (i2 & 4294967295L);
            jArr[d + 1] = (4294967295L & i4) | (i3 << 32);
            int i7 = d + 2;
            long j2 = jArr[i7];
            jArr[i7] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            gl2 u = gl2Var.u();
            gl2Var.u = v73Var.e(i5, i, i2, i3, i4, u != null ? u.p : -1, u != null ? d(u) : -4, wa3Var.c(1024), wa3Var.c(16), this.d.a.a(i5));
        }
        gl2Var.t = false;
        this.f = true;
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i8 = z.q;
        for (int i9 = 0; i9 < i8; i9++) {
            gl2 gl2Var3 = (gl2) objArr[i9];
            if (gl2Var3.J()) {
                e(gl2Var3);
            }
        }
    }

    public final void g(gl2 gl2Var) {
        long j;
        boolean J = gl2Var.J();
        wa3 wa3Var = gl2Var.T;
        if (J && gl2Var.t) {
            gl2 u = gl2Var.u();
            if (u == null || u.q) {
                j = u == null ? 0L : 9223372034707292159L;
            } else {
                if (u.s) {
                    u.s = false;
                    u.r = f(u);
                }
                j = u.r;
            }
            cb3 cb3Var = wa3Var.d;
            if (t82.a(j, 9223372034707292159L) || c(cb3Var)) {
                e(gl2Var);
            } else if (gl2Var.q) {
                e(gl2Var);
                i(gl2Var);
            } else {
                long c = t82.c(j, cb3Var.T);
                h33 h33Var = gl2Var.U.p;
                int q0 = h33Var.q0();
                int n0 = h33Var.n0();
                int i = gl2Var.u;
                v73 v73Var = this.c;
                if (i != -4) {
                    int d = d(gl2Var);
                    if (u != null) {
                        int d2 = d(u);
                        int i2 = (int) (c >> 32);
                        int i3 = (int) (c & 4294967295L);
                        long[] jArr = (long[]) v73Var.b;
                        long j2 = jArr[d2];
                        int i4 = ((int) (j2 >> 32)) + i2;
                        int i5 = ((int) j2) + i3;
                        int i6 = n0 + i5;
                        long j3 = jArr[d];
                        int i7 = i4 - ((int) (j3 >> 32));
                        int i8 = i5 - ((int) j3);
                        int i9 = d + 2;
                        long j4 = jArr[i9];
                        jArr[d] = (i5 & 4294967295L) | (i4 << 32);
                        jArr[d + 1] = ((q0 + i4) << 32) | (i6 & 4294967295L);
                        jArr[i9] = (((j4 >> 63) & 1) << 60) | j4;
                        if (i7 != 0 || i8 != 0) {
                            v73Var.f(j4, d, i7, i8);
                        }
                    } else {
                        int d3 = d(gl2Var);
                        int i10 = (int) (c >> 32);
                        int i11 = (int) (c & 4294967295L);
                        long[] jArr2 = (long[]) v73Var.b;
                        long j5 = jArr2[d3];
                        jArr2[d3] = (i10 << 32) | (i11 & 4294967295L);
                        jArr2[d3 + 1] = ((n0 + i11) & 4294967295L) | ((q0 + i10) << 32);
                        int i12 = d3 + 2;
                        long j6 = jArr2[i12];
                        jArr2[i12] = (((j6 >> 63) & 1) << 60) | j6;
                        int i13 = i10 - ((int) (j5 >> 32));
                        int i14 = i11 - ((int) j5);
                        if (i13 != 0 || i14 != 0) {
                            v73Var.f(j6, d3, i13, i14);
                        }
                    }
                } else {
                    int i15 = gl2Var.p;
                    boolean c2 = wa3Var.c(1024);
                    boolean c3 = wa3Var.c(16);
                    boolean a = this.d.a.a(i15);
                    if (u != null) {
                        int i16 = u.p;
                        int d4 = d(u);
                        int i17 = (int) (c >> 32);
                        int i18 = (int) (c & 4294967295L);
                        int i19 = i15 & 33554431;
                        long[] jArr3 = (long[]) v73Var.b;
                        if ((((int) jArr3[d4 + 2]) & 33554431) != (33554431 & i16)) {
                            h72.a("Inserted child " + i19 + " without valid parent index or parent " + i16 + " not found");
                        }
                        long j7 = jArr3[d4];
                        int i20 = ((int) (j7 >> 32)) + i17;
                        int i21 = ((int) j7) + i18;
                        gl2Var.u = v73Var.e(i19, i20, i21, i20 + q0, i21 + n0, i16, d4, c2, c3, a);
                    } else {
                        int i22 = (int) (c >> 32);
                        int i23 = (int) (c & 4294967295L);
                        gl2Var.u = v73Var.e(i15, i22, i23, i22 + q0, i23 + n0, -1, -4, c2, c3, a);
                    }
                }
            }
            gl2Var.t = false;
            this.f = true;
            j();
        }
    }

    public final void h(gl2 gl2Var) {
        if (gl2Var.u != -4) {
            int d = d(gl2Var);
            long[] jArr = (long[]) this.c.b;
            jArr[d] = -1;
            jArr[d + 1] = -1;
            jArr[d + 2] = wy3.a;
            gl2Var.u = -4;
            gl2Var.t = true;
            this.f = true;
            this.h = true;
        }
    }

    public final void j() {
        x5 x5Var = this.i;
        boolean z = x5Var != null;
        long j = this.d.c;
        if (j >= 0 || !z) {
            if (this.j == j && z) {
                return;
            }
            n6 n6Var = this.b;
            if (x5Var != null) {
                n6Var.removeCallbacks(x5Var);
            }
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(j, 16 + currentTimeMillis);
            this.j = max;
            x5 x5Var2 = new x5(this.k, (byte) 1);
            n6Var.postDelayed(x5Var2, max - currentTimeMillis);
            this.i = x5Var2;
        }
    }
}
