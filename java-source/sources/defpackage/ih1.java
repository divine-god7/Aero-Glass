package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ih1 {
    public int A;
    public int B;
    public boolean C;
    public final hh1 D;
    public final ArrayList E;
    public boolean F;
    public bi4 G;
    public ci4 H;
    public fi4 I;
    public boolean J;
    public to3 K;
    public s40 L;
    public final ac0 M;
    public dh1 N;
    public q91 O;
    public ch4 P;
    public final ic0 Q;
    public final rh0 R;
    public boolean S;
    public long T;
    public jh1 U;
    public final h45 a;
    public final fc0 b;
    public final ci4 c;
    public final t83 d;
    public final s40 e;
    public final s40 f;
    public final m04 g;
    public final kc0 h;
    public mh1 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public q73 p;
    public boolean q;
    public boolean r;
    public s73 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final c92 n = new c92();
    public final ArrayList s = new ArrayList();
    public final c92 t = new c92();
    public to3 u = to3.r;
    public final c92 x = new c92();
    public int z = -1;

    public ih1(h45 h45Var, fc0 fc0Var, ci4 ci4Var, t83 t83Var, s40 s40Var, s40 s40Var2, m04 m04Var, kc0 kc0Var) {
        this.a = h45Var;
        this.b = fc0Var;
        this.c = ci4Var;
        this.d = t83Var;
        this.e = s40Var;
        this.f = s40Var2;
        this.g = m04Var;
        this.h = kc0Var;
        this.C = fc0Var.g() || fc0Var.e();
        this.D = new hh1(this, (byte) 0);
        this.E = new ArrayList();
        bi4 h = ci4Var.h();
        h.c();
        this.G = h;
        ci4 ci4Var2 = new ci4();
        if (fc0Var.g()) {
            ci4Var2.d();
        }
        if (fc0Var.e()) {
            ci4Var2.y = new s73();
        }
        this.H = ci4Var2;
        fi4 i = ci4Var2.i();
        i.e(true);
        this.I = i;
        this.M = new ac0(this, s40Var);
        bi4 h2 = this.H.h();
        try {
            dh1 a = h2.a(0);
            h2.c();
            this.N = a;
            this.O = new q91();
            this.Q = new ic0(this);
            rh0 k = fc0Var.k();
            rh0 C = C();
            this.R = k.l(C == null ? p31.o : C);
        } catch (Throwable th) {
            h2.c();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.k63 R(int r13, defpackage.ih1 r14) {
        /*
            bi4 r0 = r14.G
            int r0 = r0.i(r13)
            bi4 r1 = r14.G
            int[] r2 = r1.b
            java.lang.Object r1 = r1.p(r2, r13)
            r2 = 126665345(0x78cc281, float:2.1179178E-34)
            r3 = 0
            if (r0 != r2) goto L94
            boolean r0 = r1 instanceof defpackage.i63
            if (r0 == 0) goto L94
            bi4 r0 = r14.G
            boolean r0 = r0.d(r13)
            if (r0 == 0) goto L30
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            S(r13, r14, r0)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L30
            r12 = r0
            goto L31
        L30:
            r12 = r3
        L31:
            bi4 r0 = r14.G
            int[] r1 = r0.b
            java.lang.Object r0 = r0.p(r1, r13)
            r0.getClass()
            r5 = r0
            i63 r5 = (defpackage.i63) r5
            bi4 r0 = r14.G
            r1 = 0
            java.lang.Object r6 = r0.h(r13, r1)
            bi4 r0 = r14.G
            dh1 r9 = r0.a(r13)
            bi4 r0 = r14.G
            int[] r0 = r0.b
            int r1 = r13 * 5
            int r1 = r1 + 3
            r0 = r0[r1]
            int r0 = r0 + r13
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r1 = r14.s
            int r2 = defpackage.x92.u(r13, r1)
            if (r2 >= 0) goto L67
            int r2 = r2 + 1
            int r2 = -r2
        L67:
            int r3 = r1.size()
            if (r2 >= r3) goto L86
            java.lang.Object r3 = r1.get(r2)
            ia2 r3 = (defpackage.ia2) r3
            int r4 = r3.b
            if (r4 >= r0) goto L86
            ey3 r4 = r3.a
            java.lang.Object r3 = r3.c
            dm3 r7 = new dm3
            r7.<init>(r4, r3)
            r10.add(r7)
            int r2 = r2 + 1
            goto L67
        L86:
            k63 r4 = new k63
            kc0 r7 = r14.h
            ci4 r8 = r14.c
            to3 r11 = r14.m(r13)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        L94:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.R(int, ih1):k63");
    }

    public static final void S(int i, ih1 ih1Var, ArrayList arrayList) {
        int i2 = ih1Var.G.b[(i * 5) + 3] + i;
        int i3 = i + 1;
        while (i3 < i2) {
            if (ih1Var.G.j(i3)) {
                k63 R = R(i3, ih1Var);
                if (R != null) {
                    arrayList.add(R);
                }
            } else if (ih1Var.G.d(i3)) {
                S(i3, ih1Var, arrayList);
            }
            i3 += ih1Var.G.b[(i3 * 5) + 3];
        }
    }

    public static final int T(ih1 ih1Var, int i, int i2, boolean z, int i3) {
        int i4;
        long[] jArr;
        Object[] objArr;
        int i5;
        long[] jArr2;
        Object[] objArr2;
        int i6;
        int i7;
        bi4 bi4Var = ih1Var.G;
        int i8 = 0;
        if (bi4Var.j(i2)) {
            int i9 = bi4Var.i(i2);
            Object p = bi4Var.p(bi4Var.b, i2);
            if (i9 == 126665345 && (p instanceof i63)) {
                k63 R = R(i2, ih1Var);
                if (R != null) {
                    ih1Var.b.c(R);
                    ih1Var.M.e();
                    ac0 ac0Var = ih1Var.M;
                    kc0 kc0Var = ih1Var.h;
                    fc0 fc0Var = ih1Var.b;
                    ei3 ei3Var = ac0Var.b.t;
                    ei3Var.m0(oh3.c);
                    x92.e0(ei3Var, kc0Var, fc0Var, R);
                }
                if (!z || i2 == i) {
                    return bi4Var.o(i2);
                }
                ac0 ac0Var2 = ih1Var.M;
                ac0Var2.c();
                ac0Var2.b();
                ih1 ih1Var2 = ac0Var2.a;
                int o = ih1Var2.G.l(i2) ? 1 : ih1Var2.G.o(i2);
                if (o > 0) {
                    ac0Var2.f(i3, o);
                }
                return 0;
            }
            if (i9 == 206 && x92.j(p, cc0.e)) {
                Object h = bi4Var.h(i2, 0);
                nh1 nh1Var = h instanceof nh1 ? (nh1) h : null;
                Object obj = nh1Var != null ? nh1Var.a : null;
                fh1 fh1Var = obj instanceof fh1 ? (fh1) obj : null;
                if (fh1Var != null) {
                    r83 r83Var = fh1Var.o.e;
                    Object[] objArr3 = r83Var.b;
                    long[] jArr3 = r83Var.a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j = jArr3[i10];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8;
                                int i12 = 8 - ((~(i10 - length)) >>> 31);
                                int i13 = i8;
                                while (i13 < i12) {
                                    if ((255 & j) < 128) {
                                        ih1 ih1Var3 = (ih1) objArr3[(i10 << 3) + i13];
                                        ci4 ci4Var = ih1Var3.c;
                                        if (ci4Var.p <= 0 || (ci4Var.o[1] & 67108864) == 0) {
                                            jArr2 = jArr3;
                                            objArr2 = objArr3;
                                            i6 = i8;
                                            i7 = i11;
                                        } else {
                                            kc0 kc0Var2 = ih1Var3.h;
                                            synchronized (kc0Var2.r) {
                                                kc0Var2.s();
                                                i7 = i11;
                                                q83 q83Var = kc0Var2.B;
                                                kc0Var2.B = u42.m();
                                                try {
                                                    kc0Var2.J.j0(q83Var);
                                                } finally {
                                                }
                                            }
                                            s40 s40Var = new s40();
                                            ih1Var3.L = s40Var;
                                            bi4 h2 = ih1Var3.c.h();
                                            try {
                                                ih1Var3.G = h2;
                                                ac0 ac0Var3 = ih1Var3.M;
                                                s40 s40Var2 = ac0Var3.b;
                                                try {
                                                    ac0Var3.b = s40Var;
                                                    ih1Var3.Q(0);
                                                    ac0 ac0Var4 = ih1Var3.M;
                                                    ac0Var4.b();
                                                    jArr2 = jArr3;
                                                    if (ac0Var4.c) {
                                                        objArr2 = objArr3;
                                                        ac0Var4.b.t.m0(vh3.c);
                                                        if (ac0Var4.c) {
                                                            ac0Var4.d(false);
                                                            ac0Var4.d(false);
                                                            ac0Var4.b.t.m0(eh3.c);
                                                            i6 = 0;
                                                            ac0Var4.c = false;
                                                        }
                                                    } else {
                                                        objArr2 = objArr3;
                                                    }
                                                    i6 = 0;
                                                } finally {
                                                }
                                            } finally {
                                                h2.c();
                                            }
                                        }
                                        ih1Var.b.u(ih1Var3.h);
                                    } else {
                                        jArr2 = jArr3;
                                        objArr2 = objArr3;
                                        i6 = i8;
                                        i7 = i11;
                                    }
                                    j >>= i7;
                                    i13++;
                                    i11 = i7;
                                    objArr3 = objArr2;
                                    i8 = i6;
                                    jArr3 = jArr2;
                                }
                                jArr = jArr3;
                                objArr = objArr3;
                                i5 = i8;
                                if (i12 != i11) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                                objArr = objArr3;
                                i5 = i8;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                            objArr3 = objArr;
                            i8 = i5;
                            jArr3 = jArr;
                        }
                    }
                }
                return bi4Var.o(i2);
            }
            i4 = 1;
            if (!bi4Var.l(i2)) {
                return bi4Var.o(i2);
            }
        } else {
            i4 = 1;
            if (bi4Var.d(i2)) {
                int i14 = bi4Var.b[(i2 * 5) + 3] + i2;
                int i15 = 0;
                for (int i16 = i2 + 1; i16 < i14; i16 += bi4Var.b[(i16 * 5) + 3]) {
                    boolean l = bi4Var.l(i16);
                    if (l) {
                        ih1Var.M.c();
                        ac0 ac0Var5 = ih1Var.M;
                        Object n = bi4Var.n(i16);
                        ac0Var5.c();
                        ac0Var5.h.add(n);
                    }
                    i15 += T(ih1Var, i, i16, l || z, l ? 0 : i3 + i15);
                    if (l) {
                        ih1Var.M.c();
                        ih1Var.M.a();
                    }
                }
                if (!bi4Var.l(i2)) {
                    return i15;
                }
            } else if (!bi4Var.l(i2)) {
                return bi4Var.o(i2);
            }
        }
        return i4;
    }

    public final ey3 A() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (ey3) arrayList.get(arrayList.size() - 1);
    }

    public final boolean B() {
        if (!E() || this.w) {
            return true;
        }
        ey3 A = A();
        return (A == null || (A.b & 4) == 0) ? false : true;
    }

    public final ic0 C() {
        if (this.b.l()) {
            return this.Q;
        }
        return null;
    }

    public final boolean D() {
        return this.S;
    }

    public final boolean E() {
        ey3 A;
        return (this.S || this.y || this.w || (A = A()) == null || (A.b & 8) != 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0139 A[Catch: all -> 0x00b1, TryCatch #5 {all -> 0x00b1, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0057, B:10:0x006a, B:18:0x00a6, B:19:0x021e, B:23:0x00b7, B:24:0x00ba, B:29:0x005c, B:31:0x0062, B:32:0x0067, B:33:0x00bb, B:35:0x00c1, B:37:0x00cf, B:39:0x00dc, B:41:0x00e0, B:42:0x00e5, B:45:0x00ef, B:47:0x00f9, B:50:0x0118, B:54:0x0130, B:56:0x0139, B:58:0x0144, B:59:0x0155, B:62:0x016d, B:88:0x021b, B:118:0x0264, B:119:0x0267, B:120:0x015a, B:125:0x0269, B:126:0x026c, B:127:0x0114, B:128:0x0107, B:129:0x00ea, B:134:0x026d, B:53:0x0129, B:64:0x0199, B:87:0x0215, B:90:0x025d, B:91:0x0263), top: B:2:0x000a, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209 A[Catch: all -> 0x0232, TRY_LEAVE, TryCatch #6 {all -> 0x0232, blocks: (B:84:0x01fc, B:86:0x0209, B:94:0x0256, B:95:0x0258), top: B:83:0x01fc }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(java.util.ArrayList r25) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.F(java.util.ArrayList):void");
    }

    public final void G(i63 i63Var, to3 to3Var, Object obj, boolean z) {
        b0(126665345, i63Var);
        H();
        n0(obj);
        long j = this.T;
        byte b = 19;
        try {
            this.T = 126665345L;
            if (this.S) {
                fi4.y(this.I);
            }
            boolean z2 = (this.S || x92.j(this.G.f(), to3Var)) ? false : true;
            if (z2) {
                N(to3Var);
            }
            Y(202, 0, cc0.c, to3Var);
            this.K = null;
            if (!this.S || z) {
                boolean z3 = this.w;
                this.w = z2;
                or4.E(this, new ab0(-59194059, true, new kk3(i63Var, obj, b)));
                this.w = z3;
            } else {
                this.J = true;
                fi4 fi4Var = this.I;
                this.b.m(new k63(i63Var, obj, this.h, this.H, fi4Var.b(fi4Var.F(fi4Var.b, fi4Var.v)), s31.o, l(), null));
            }
        } catch (Throwable th) {
            try {
                as6.a(th, new la(this, b));
                throw th;
            } finally {
                q(false);
                this.K = null;
                this.T = j;
                q(false);
            }
        }
    }

    public final Object H() {
        boolean z = this.S;
        g70 g70Var = yb0.a;
        if (!z) {
            Object m = this.G.m();
            if (!this.y || (m instanceof s24)) {
                return m;
            }
        } else if (this.r) {
            cc0.a("A call to createNode(), emitNode() or useNode() expected");
            return g70Var;
        }
        return g70Var;
    }

    public final List I() {
        fc0 fc0Var = this.b;
        ec0 i = fc0Var.i();
        kc0 kc0Var = i != null ? (kc0) i : null;
        if (kc0Var != null) {
            ci4 ci4Var = kc0Var.t;
            Integer d = yr6.d(ei4.a(ci4Var), fc0Var);
            if (d != null) {
                bi4 h = ei4.a(ci4Var).h();
                try {
                    ArrayList f = yr6.f(h, d.intValue(), 0);
                    h.c();
                    return v70.F0(f, kc0Var.J.I());
                } catch (Throwable th) {
                    h.c();
                    throw th;
                }
            }
        }
        return s31.o;
    }

    public final int J(int i) {
        int q = this.G.q(i) + 1;
        int i2 = 0;
        while (q < i) {
            if (!this.G.k(q)) {
                i2++;
            }
            q += this.G.b[(q * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r10 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(defpackage.kc0 r9, defpackage.kc0 r10, java.lang.Integer r11, java.util.List r12, defpackage.zf1 r13) {
        /*
            r8 = this;
            boolean r0 = r8.F
            int r1 = r8.k
            r2 = 1
            r8.F = r2     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r8.k = r2     // Catch: java.lang.Throwable -> L27
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L27
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L27
            r4 = r2
        L12:
            r5 = 0
            if (r4 >= r3) goto L2f
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L27
            dm3 r6 = (defpackage.dm3) r6     // Catch: java.lang.Throwable -> L27
            java.lang.Object r7 = r6.o     // Catch: java.lang.Throwable -> L27
            ey3 r7 = (defpackage.ey3) r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r6.p     // Catch: java.lang.Throwable -> L27
            if (r6 == 0) goto L29
            r8.i0(r7, r6)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r9 = move-exception
            goto L65
        L29:
            r8.i0(r7, r5)     // Catch: java.lang.Throwable -> L27
        L2c:
            int r4 = r4 + 1
            goto L12
        L2f:
            if (r9 == 0) goto L5c
            if (r11 == 0) goto L38
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L27
            goto L39
        L38:
            r11 = -1
        L39:
            if (r10 == 0) goto L56
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L27
            if (r12 != 0) goto L56
            if (r11 < 0) goto L56
            r9.F = r10     // Catch: java.lang.Throwable -> L27
            r9.G = r11     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L50
            r9.F = r5     // Catch: java.lang.Throwable -> L27
            r9.G = r2     // Catch: java.lang.Throwable -> L27
            goto L5a
        L50:
            r10 = move-exception
            r9.F = r5     // Catch: java.lang.Throwable -> L27
            r9.G = r2     // Catch: java.lang.Throwable -> L27
            throw r10     // Catch: java.lang.Throwable -> L27
        L56:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L27
        L5a:
            if (r10 != 0) goto L60
        L5c:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L27
        L60:
            r8.F = r0
            r8.k = r1
            return r10
        L65:
            r8.F = r0
            r8.k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.K(kc0, kc0, java.lang.Integer, java.util.List, zf1):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        if (r4.b < r6) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x033e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L() {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.L():void");
    }

    public final void M() {
        Q(this.G.g);
        ac0 ac0Var = this.M;
        ac0Var.d(false);
        ac0Var.e();
        ac0Var.b.t.m0(rh3.c);
        int i = ac0Var.f;
        bi4 bi4Var = ac0Var.a.G;
        ac0Var.f = bi4Var.b[(bi4Var.g * 5) + 3] + i;
    }

    public final void N(to3 to3Var) {
        s73 s73Var = this.v;
        if (s73Var == null) {
            s73Var = new s73();
            this.v = s73Var;
        }
        s73Var.i(this.G.g, to3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O(int r7, int r8, int r9) {
        /*
            r6 = this;
            bi4 r0 = r6.G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.q(r7)
            int r2 = r0.q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.q(r9)
            int r1 = r0.q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.l(r7)
            if (r1 == 0) goto L7a
            ac0 r1 = r6.M
            r1.a()
        L7a:
            int r7 = r0.q(r7)
            goto L6b
        L7f:
            r6.p(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.O(int, int, int):void");
    }

    public final Object P() {
        boolean z = this.S;
        g70 g70Var = yb0.a;
        if (!z) {
            Object m = this.G.m();
            if (!this.y || (m instanceof s24)) {
                return m instanceof nh1 ? ((nh1) m).a : m;
            }
        } else if (this.r) {
            cc0.a("A call to createNode(), emitNode() or useNode() expected");
            return g70Var;
        }
        return g70Var;
    }

    public final void Q(int i) {
        boolean l = this.G.l(i);
        ac0 ac0Var = this.M;
        if (l) {
            ac0Var.c();
            Object n = this.G.n(i);
            ac0Var.c();
            ac0Var.h.add(n);
        }
        T(this, i, i, l, 0);
        ac0Var.c();
        if (l) {
            ac0Var.a();
        }
    }

    public final boolean U(int i, boolean z) {
        ey3 A;
        if ((i & 1) == 0 && (this.S || this.y)) {
            ch4 ch4Var = this.P;
            if (ch4Var != null && (A = A()) != null && ch4Var.a()) {
                int i2 = A.b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                A.b = i3;
                A.b = (this.y ? i2 | 129 : i3 & (-129)) | 256;
                ei3 ei3Var = this.M.b.t;
                ei3Var.m0(qh3.c);
                x92.c0(ei3Var, 0, A);
                this.b.t(A);
                return false;
            }
        } else if (!z && E()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.V():void");
    }

    public final void W() {
        bi4 bi4Var = this.G;
        int i = bi4Var.i;
        this.l = i >= 0 ? bi4Var.b[(i * 5) + 1] & 67108863 : 0;
        bi4Var.t();
    }

    public final void X() {
        if (this.l != 0) {
            cc0.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        ey3 A = A();
        if (A != null) {
            int i = A.b;
            if ((i & 128) == 0) {
                A.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            W();
        } else {
            L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(int r26, int r27, java.lang.Object r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.Y(int, int, java.lang.Object, java.lang.Object):void");
    }

    public final void Z() {
        Y(-127, 0, null, null);
    }

    public final void a() {
        i();
        this.i.clear();
        this.n.a = 0;
        this.t.a = 0;
        this.x.a = 0;
        this.v = null;
        q91 q91Var = this.O;
        q91Var.h.j0();
        q91Var.g.j0();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        bi4 bi4Var = this.G;
        if (!bi4Var.f) {
            bi4Var.c();
        }
        if (this.I.w) {
            return;
        }
        x();
    }

    public final void a0(int i, cg3 cg3Var) {
        Y(i, 0, cg3Var, null);
    }

    public final void b(pg1 pg1Var, Object obj) {
        if (this.S) {
            ei3 ei3Var = this.O.g;
            ei3Var.m0(zh3.c);
            x92.c0(ei3Var, 0, obj);
            o35.l(2, pg1Var);
            x92.c0(ei3Var, 1, pg1Var);
            return;
        }
        ac0 ac0Var = this.M;
        ac0Var.b();
        ei3 ei3Var2 = ac0Var.b.t;
        ei3Var2.m0(zh3.c);
        o35.l(2, pg1Var);
        x92.d0(ei3Var2, 0, obj, 1, pg1Var);
    }

    public final void b0(int i, Object obj) {
        Y(i, 0, obj, null);
    }

    public final boolean c(float f) {
        Object H = H();
        if ((H instanceof Float) && f == ((Number) H).floatValue()) {
            return false;
        }
        n0(Float.valueOf(f));
        return true;
    }

    public final void c0(Object obj, boolean z) {
        if (z) {
            bi4 bi4Var = this.G;
            if (bi4Var.k <= 0) {
                if ((bi4Var.b[(bi4Var.g * 5) + 1] & 1073741824) == 0) {
                    cu3.a("Expected a node group");
                }
                bi4Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            ac0 ac0Var = this.M;
            ac0Var.getClass();
            ac0Var.d(false);
            ei3 ei3Var = ac0Var.b.t;
            ei3Var.m0(yh3.c);
            x92.c0(ei3Var, 0, obj);
        }
        this.G.u();
    }

    public final boolean d(int i) {
        Object H = H();
        if ((H instanceof Integer) && i == ((Number) H).intValue()) {
            return false;
        }
        n0(Integer.valueOf(i));
        return true;
    }

    public final void d0(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            Y(i, 0, null, null);
            return;
        }
        if (this.r) {
            cc0.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ i, 3) ^ this.m;
        this.m++;
        bi4 bi4Var = this.G;
        boolean z = this.S;
        g70 g70Var = yb0.a;
        if (z) {
            bi4Var.k++;
            this.I.R(i, g70Var, g70Var, false);
            w(false, null);
            return;
        }
        if (bi4Var.g() == i && ((i3 = bi4Var.g) >= bi4Var.h || (bi4Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            bi4Var.u();
            w(false, null);
            return;
        }
        if (bi4Var.k <= 0 && (i2 = bi4Var.g) != bi4Var.h) {
            int i4 = this.k;
            M();
            this.M.f(i4, bi4Var.s());
            x92.S(this.s, i2, bi4Var.g);
        }
        bi4Var.k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            fi4 i5 = this.H.i();
            this.I = i5;
            i5.N();
            this.J = false;
            this.K = null;
        }
        fi4 fi4Var = this.I;
        fi4Var.d();
        int i6 = fi4Var.t;
        fi4Var.R(i, g70Var, g70Var, false);
        this.N = fi4Var.b(i6);
        w(false, null);
    }

    public final boolean e(long j) {
        Object H = H();
        if ((H instanceof Long) && j == ((Number) H).longValue()) {
            return false;
        }
        n0(Long.valueOf(j));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ih1 e0(int r7) {
        /*
            r6 = this;
            r6.d0(r7)
            boolean r7 = r6.S
            m04 r0 = r6.g
            java.util.ArrayList r1 = r6.E
            kc0 r2 = r6.h
            if (r7 == 0) goto L26
            ey3 r7 = new ey3
            r7.<init>(r2)
            r1.add(r7)
            r6.n0(r7)
            int r1 = r6.B
            r7.e = r1
            int r1 = r7.b
            r1 = r1 & (-17)
            r7.b = r1
            r0.i()
            return r6
        L26:
            bi4 r7 = r6.G
            int r7 = r7.i
            java.util.ArrayList r3 = r6.s
            int r7 = defpackage.x92.u(r7, r3)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            ia2 r7 = (defpackage.ia2) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            bi4 r3 = r6.G
            java.lang.Object r3 = r3.m()
            g70 r4 = defpackage.yb0.a
            boolean r4 = defpackage.x92.j(r3, r4)
            if (r4 == 0) goto L51
            ey3 r3 = new ey3
            r3.<init>(r2)
            r6.n0(r3)
            goto L56
        L51:
            r3.getClass()
            ey3 r3 = (defpackage.ey3) r3
        L56:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L6e
            int r7 = r3.b
            r5 = r7 & 64
            if (r5 == 0) goto L62
            r5 = r4
            goto L63
        L62:
            r5 = r2
        L63:
            if (r5 == 0) goto L69
            r7 = r7 & (-65)
            r3.b = r7
        L69:
            if (r5 == 0) goto L6c
            goto L6e
        L6c:
            r7 = r2
            goto L6f
        L6e:
            r7 = r4
        L6f:
            int r5 = r3.b
            if (r7 == 0) goto L76
            r7 = r5 | 8
            goto L78
        L76:
            r7 = r5 & (-9)
        L78:
            r3.b = r7
            r1.add(r3)
            int r7 = r6.B
            r3.e = r7
            int r7 = r3.b
            r7 = r7 & (-17)
            r3.b = r7
            r0.i()
            int r7 = r3.b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lba
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.175E-43)
            r3.b = r7
            ac0 r7 = r6.M
            s40 r7 = r7.b
            ei3 r7 = r7.t
            wh3 r0 = defpackage.wh3.c
            r7.m0(r0)
            defpackage.x92.c0(r7, r2, r3)
            boolean r7 = r6.y
            if (r7 != 0) goto Lba
            int r7 = r3.b
            r0 = r7 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto Lba
            r6.y = r4
            bi4 r0 = r6.G
            int r0 = r0.i
            r6.z = r0
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.b = r7
        Lba:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.e0(int):ih1");
    }

    public final boolean f(Object obj) {
        if (x92.j(H(), obj)) {
            return false;
        }
        n0(obj);
        return true;
    }

    public final void f0(Object obj) {
        if (!this.S && this.G.g() == 207 && !x92.j(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.g;
            this.y = true;
        }
        Y(207, 0, null, obj);
    }

    public final boolean g(boolean z) {
        Object H = H();
        if ((H instanceof Boolean) && z == ((Boolean) H).booleanValue()) {
            return false;
        }
        n0(Boolean.valueOf(z));
        return true;
    }

    public final void g0() {
        Y(125, 2, null, null);
        this.r = true;
    }

    public final boolean h(Object obj) {
        if (H() == obj) {
            return false;
        }
        n0(obj);
        return true;
    }

    public final void h0() {
        this.m = 0;
        this.G = this.c.h();
        Y(100, 0, null, null);
        fc0 fc0Var = this.b;
        fc0Var.w();
        to3 j = fc0Var.j();
        this.x.e(this.w ? 1 : 0);
        this.w = f(j);
        this.K = null;
        if (!this.q) {
            this.q = fc0Var.f();
        }
        boolean z = this.C;
        if (!z) {
            z = fc0Var.g();
            this.C = z;
        }
        if (z) {
            t11 a = jc0.a();
            a.getClass();
            j = j.h(a, new un4(C()));
        }
        this.u = j;
        Set set = (Set) n63.N(j, f82.a);
        if (set != null) {
            set.add(y());
            fc0Var.r(set);
        }
        Y(Long.hashCode(fc0Var.h()), 0, null, null);
    }

    public final void i() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.T = 0L;
        this.r = false;
        ac0 ac0Var = this.M;
        ac0Var.c = false;
        ac0Var.d.a = 0;
        ac0Var.f = 0;
        ac0Var.e = true;
        ac0Var.g = 0;
        ac0Var.h.clear();
        ac0Var.i = -1;
        ac0Var.j = -1;
        ac0Var.k = -1;
        ac0Var.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final boolean i0(ey3 ey3Var, Object obj) {
        dh1 dh1Var = ey3Var.c;
        if (dh1Var == null) {
            return false;
        }
        int b = this.G.a.b(x92.k(dh1Var));
        if (!this.F || b < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int u = x92.u(b, arrayList);
        if (u < 0) {
            int i = -(u + 1);
            if (!(obj instanceof ov0)) {
                obj = null;
            }
            arrayList.add(i, new ia2(ey3Var, b, obj));
            return true;
        }
        ia2 ia2Var = (ia2) arrayList.get(u);
        if (!(obj instanceof ov0)) {
            ia2Var.c = null;
            return true;
        }
        Object obj2 = ia2Var.c;
        if (obj2 == null) {
            ia2Var.c = obj;
            return true;
        }
        if (obj2 instanceof r83) {
            ((r83) obj2).a(obj);
            return true;
        }
        r83 r83Var = v64.a;
        r83 r83Var2 = new r83(2);
        r83Var2.k(obj2);
        r83Var2.k(obj);
        ia2Var.c = r83Var2;
        return true;
    }

    public final Object j(ww3 ww3Var) {
        return n63.N(l(), ww3Var);
    }

    public final void j0(q83 q83Var) {
        ArrayList arrayList = this.s;
        for (int G = w70.G(arrayList); -1 < G; G--) {
            ia2 ia2Var = (ia2) arrayList.get(G);
            dh1 dh1Var = ia2Var.a.c;
            dh1 k = dh1Var != null ? x92.k(dh1Var) : null;
            if (k == null || !k.a()) {
                arrayList.remove(G);
            } else {
                int i = ia2Var.b;
                int i2 = k.a;
                if (i != i2) {
                    ia2Var.b = i2;
                }
            }
        }
        Object[] objArr = q83Var.b;
        Object[] objArr2 = q83Var.c;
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
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            ey3 ey3Var = (ey3) obj;
                            dh1 dh1Var2 = ey3Var.c;
                            if (dh1Var2 != null) {
                                int i7 = x92.k(dh1Var2).a;
                                if (obj2 == g70.I) {
                                    obj2 = null;
                                }
                                arrayList.add(new ia2(ey3Var, i7, obj2));
                            }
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
        z70.j0(arrayList, x92.h);
    }

    public final void k(zf1 zf1Var) {
        if (!this.r) {
            cc0.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            cc0.a("createNode() can only be called when inserting");
        }
        c92 c92Var = this.n;
        int i = ((int[]) c92Var.b)[c92Var.a - 1];
        fi4 fi4Var = this.I;
        dh1 b = fi4Var.b(fi4Var.v);
        this.l++;
        q91 q91Var = this.O;
        ei3 ei3Var = q91Var.g;
        ei3Var.m0(jh3.d);
        x92.c0(ei3Var, 0, zf1Var);
        ei3Var.i[ei3Var.j - ei3Var.g[ei3Var.h - 1].a] = i;
        x92.c0(ei3Var, 1, b);
        ei3 ei3Var2 = q91Var.h;
        ei3Var2.m0(jh3.e);
        ei3Var2.i[ei3Var2.j - ei3Var2.g[ei3Var2.h - 1].a] = i;
        x92.c0(ei3Var2, 0, b);
    }

    public final void k0(int i, int i2) {
        if (o0(i) != i2) {
            if (i < 0) {
                q73 q73Var = this.p;
                if (q73Var == null) {
                    q73Var = new q73();
                    this.p = q73Var;
                }
                q73Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.G.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final to3 l() {
        to3 to3Var = this.K;
        return to3Var != null ? to3Var : m(this.G.i);
    }

    public final void l0(int i, int i2) {
        int o0 = o0(i);
        if (o0 != i2) {
            int i3 = i2 - o0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int o02 = o0(i) + i3;
                k0(i, o02);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        mh1 mh1Var = (mh1) arrayList.get(i4);
                        if (mh1Var != null && mh1Var.a(i, o02)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                bi4 bi4Var = this.G;
                if (i < 0) {
                    i = bi4Var.i;
                } else if (bi4Var.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final to3 m(int i) {
        to3 to3Var;
        boolean z = this.S;
        cg3 cg3Var = cc0.c;
        if (z && this.J) {
            int i2 = this.I.v;
            while (i2 > 0) {
                if (this.I.r(i2) == 202 && x92.j(this.I.s(i2), cg3Var)) {
                    Object p = this.I.p(i2);
                    p.getClass();
                    to3 to3Var2 = (to3) p;
                    this.K = to3Var2;
                    return to3Var2;
                }
                fi4 fi4Var = this.I;
                i2 = fi4Var.F(fi4Var.b, i2);
            }
        }
        if (this.G.c > 0) {
            while (i > 0) {
                if (this.G.i(i) == 202) {
                    bi4 bi4Var = this.G;
                    if (x92.j(bi4Var.p(bi4Var.b, i), cg3Var)) {
                        s73 s73Var = this.v;
                        if (s73Var == null || (to3Var = (to3) s73Var.b(i)) == null) {
                            bi4 bi4Var2 = this.G;
                            Object b = bi4Var2.b(bi4Var2.b, i);
                            b.getClass();
                            to3Var = (to3) b;
                        }
                        this.K = to3Var;
                        return to3Var;
                    }
                }
                i = this.G.q(i);
            }
        }
        to3 to3Var3 = this.u;
        this.K = to3Var3;
        return to3Var3;
    }

    public final void m0(Object obj) {
        if (obj instanceof xz3) {
            nh1 nh1Var = new nh1((xz3) obj, this.m - 1);
            if (this.S) {
                ei3 ei3Var = this.M.b.t;
                ei3Var.m0(ph3.c);
                x92.c0(ei3Var, 0, nh1Var);
            }
            this.d.add(obj);
            obj = nh1Var;
        }
        n0(obj);
    }

    public final qb0 n() {
        if (!this.b.l()) {
            return null;
        }
        ws2 x = w70.x();
        x.addAll(yr6.c(this.I));
        x.addAll(yr6.a(this.G));
        x.addAll(I());
        return new qb0(w70.q(x), this.C);
    }

    public final void n0(Object obj) {
        if (this.S) {
            this.I.T(obj);
            return;
        }
        bi4 bi4Var = this.G;
        boolean z = bi4Var.n;
        ac0 ac0Var = this.M;
        if (!z) {
            dh1 a = bi4Var.a(bi4Var.i);
            ei3 ei3Var = ac0Var.b.t;
            ei3Var.m0(wg3.c);
            x92.d0(ei3Var, 0, a, 1, obj);
            return;
        }
        int d = (bi4Var.l - ei4.d(bi4Var.b, bi4Var.i)) - 1;
        if (ac0Var.a.G.i - ac0Var.f >= 0) {
            ac0Var.d(true);
            ei3 ei3Var2 = ac0Var.b.t;
            ei3Var2.m0(jh3.g);
            x92.c0(ei3Var2, 0, obj);
            ei3Var2.i[ei3Var2.j - ei3Var2.g[ei3Var2.h - 1].a] = d;
            return;
        }
        bi4 bi4Var2 = this.G;
        dh1 a2 = bi4Var2.a(bi4Var2.i);
        ei3 ei3Var3 = ac0Var.b.t;
        ei3Var3.m0(jh3.f);
        x92.d0(ei3Var3, 0, obj, 1, a2);
        ei3Var3.i[ei3Var3.j - ei3Var3.g[ei3Var3.h - 1].a] = d;
    }

    public final void o(q83 q83Var, pg1 pg1Var) {
        ArrayList arrayList = this.s;
        if (this.F) {
            cc0.a("Reentrant composition is not supported");
        }
        this.g.i();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(ej4.h().g());
            this.v = null;
            j0(q83Var);
            this.k = 0;
            this.F = true;
            try {
                h0();
                Object H = H();
                if (H != pg1Var && pg1Var != null) {
                    n0(pg1Var);
                }
                hh1 hh1Var = this.D;
                z83 a = mj4.a();
                try {
                    a.b(hh1Var);
                    cg3 cg3Var = cc0.a;
                    if (pg1Var != null) {
                        a0(200, cg3Var);
                        or4.E(this, pg1Var);
                        q(false);
                    } else if (!this.w || H == null || H.equals(yb0.a)) {
                        V();
                    } else {
                        a0(200, cg3Var);
                        o35.l(2, H);
                        or4.E(this, (pg1) H);
                        q(false);
                    }
                    a.k(a.q - 1);
                    v();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        cc0.a("Check failed");
                    }
                    x();
                } catch (Throwable th) {
                    a.k(a.q - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final int o0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        q73 q73Var = this.p;
        if (q73Var == null || q73Var.c(i) < 0) {
            return 0;
        }
        int c = q73Var.c(i);
        if (c >= 0) {
            return q73Var.c[c];
        }
        u26.f("Cannot find value for key " + i);
        throw null;
    }

    public final void p(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        p(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object n = this.G.n(i);
            ac0 ac0Var = this.M;
            ac0Var.c();
            ac0Var.h.add(n);
        }
    }

    public final void p0() {
        if (!this.r) {
            cc0.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            cc0.a("useNode() called while inserting");
        }
        bi4 bi4Var = this.G;
        Object n = bi4Var.n(bi4Var.i);
        ac0 ac0Var = this.M;
        ac0Var.c();
        ac0Var.h.add(n);
        if (this.y && (n instanceof ib0)) {
            ac0Var.b();
            ac0Var.b.t.m0(bi3.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04ce  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(boolean r43) {
        /*
            Method dump skipped, instructions count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.q(boolean):void");
    }

    public final void r() {
        q(false);
        ey3 A = A();
        if (A != null) {
            int i = A.b;
            if ((i & 1) != 0) {
                A.b = i | 2;
            }
        }
    }

    public final void s() {
        q(true);
    }

    public final void t() {
        q(false);
    }

    public final ey3 u() {
        ey3 ey3Var;
        dh1 a;
        bg1 bg1Var;
        ArrayList arrayList = this.E;
        final ey3 ey3Var2 = !arrayList.isEmpty() ? (ey3) arrayList.remove(arrayList.size() - 1) : null;
        if (ey3Var2 != null) {
            ey3Var2.b &= -9;
            this.g.i();
            final int i = this.B;
            final d83 d83Var = ey3Var2.f;
            if (d83Var != null && (ey3Var2.b & 16) == 0) {
                Object[] objArr = d83Var.b;
                int[] iArr = d83Var.c;
                long[] jArr = d83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr[i5];
                                    if (iArr[i5] != i) {
                                        bg1Var = new bg1() { // from class: dy3
                                            @Override // defpackage.bg1
                                            public final Object k(Object obj2) {
                                                ec0 ec0Var;
                                                ec0 ec0Var2;
                                                int i6;
                                                ec0 ec0Var3 = (ec0) obj2;
                                                ey3 ey3Var3 = ey3.this;
                                                int i7 = ey3Var3.e;
                                                int i8 = i;
                                                if (i7 == i8) {
                                                    d83 d83Var2 = ey3Var3.f;
                                                    d83 d83Var3 = d83Var;
                                                    if (x92.j(d83Var3, d83Var2) && (ec0Var3 instanceof kc0)) {
                                                        long[] jArr2 = d83Var3.a;
                                                        int length2 = jArr2.length - 2;
                                                        if (length2 >= 0) {
                                                            int i9 = 0;
                                                            while (true) {
                                                                long j2 = jArr2[i9];
                                                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i10 = 8;
                                                                    int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                                                    int i12 = 0;
                                                                    while (i12 < i11) {
                                                                        if ((255 & j2) < 128) {
                                                                            int i13 = (i9 << 3) + i12;
                                                                            Object obj3 = d83Var3.b[i13];
                                                                            boolean z = d83Var3.c[i13] != i8;
                                                                            if (z) {
                                                                                kc0 kc0Var = (kc0) ec0Var3;
                                                                                i6 = i10;
                                                                                q83 q83Var = kc0Var.u;
                                                                                u42.I(q83Var, obj3, ey3Var3);
                                                                                ec0Var2 = ec0Var3;
                                                                                if (obj3 instanceof ov0) {
                                                                                    ov0 ov0Var = (ov0) obj3;
                                                                                    if (!q83Var.c(ov0Var)) {
                                                                                        u42.J(kc0Var.x, ov0Var);
                                                                                    }
                                                                                    q83 q83Var2 = ey3Var3.g;
                                                                                    if (q83Var2 != null) {
                                                                                        q83Var2.k(obj3);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                ec0Var2 = ec0Var3;
                                                                                i6 = i10;
                                                                            }
                                                                            if (z) {
                                                                                d83Var3.g(i13);
                                                                            }
                                                                        } else {
                                                                            ec0Var2 = ec0Var3;
                                                                            i6 = i10;
                                                                        }
                                                                        j2 >>= i6;
                                                                        i12++;
                                                                        i10 = i6;
                                                                        ec0Var3 = ec0Var2;
                                                                    }
                                                                    ec0Var = ec0Var3;
                                                                    if (i11 != i10) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ec0Var = ec0Var3;
                                                                }
                                                                if (i9 == length2) {
                                                                    break;
                                                                }
                                                                i9++;
                                                                ec0Var3 = ec0Var;
                                                            }
                                                        }
                                                    }
                                                }
                                                return t45.a;
                                            }
                                        };
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            bg1Var = null;
            ac0 ac0Var = this.M;
            if (bg1Var != null) {
                ei3 ei3Var = ac0Var.b.t;
                ei3Var.m0(dh3.c);
                x92.d0(ei3Var, 0, bg1Var, 1, this.h);
            }
            int i6 = ey3Var2.b;
            if ((i6 & 512) != 0) {
                ey3Var2.b = i6 & (-513);
                ei3 ei3Var2 = ac0Var.b.t;
                ei3Var2.m0(gh3.c);
                x92.c0(ei3Var2, 0, ey3Var2);
                int i7 = ey3Var2.b;
                ey3Var2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    ey3Var2.b = i7 & (-1153);
                    if (this.z == this.G.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (ey3Var2 != null) {
            int i8 = ey3Var2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (ey3Var2.c == null) {
                    if (this.S) {
                        fi4 fi4Var = this.I;
                        a = fi4Var.b(fi4Var.v);
                    } else {
                        bi4 bi4Var = this.G;
                        a = bi4Var.a(bi4Var.i);
                    }
                    ey3Var2.c = a;
                }
                ey3Var2.b &= -5;
                ey3Var = ey3Var2;
                q(false);
                return ey3Var;
            }
        }
        ey3Var = null;
        q(false);
        return ey3Var;
    }

    public final void v() {
        q(false);
        this.b.d();
        q(false);
        ac0 ac0Var = this.M;
        if (ac0Var.c) {
            ac0Var.d(false);
            ac0Var.d(false);
            ac0Var.b.t.m0(eh3.c);
            ac0Var.c = false;
        }
        ac0Var.b();
        if (ac0Var.d.a != 0) {
            cc0.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            cc0.a("Start/end imbalance");
        }
        i();
        this.G.c();
        this.w = this.x.d() != 0;
    }

    public final void w(boolean z, mh1 mh1Var) {
        this.i.add(this.j);
        this.j = mh1Var;
        int i = this.l;
        c92 c92Var = this.n;
        c92Var.e(i);
        c92Var.e(this.m);
        c92Var.e(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void x() {
        ci4 ci4Var = new ci4();
        if (this.C) {
            ci4Var.d();
        }
        if (this.b.e()) {
            ci4Var.y = new s73();
        }
        this.H = ci4Var;
        fi4 i = ci4Var.i();
        i.e(true);
        this.I = i;
    }

    public final hc0 y() {
        jh1 jh1Var = this.U;
        if (jh1Var != null) {
            return jh1Var;
        }
        jh1 jh1Var2 = new jh1(this.h);
        this.U = jh1Var2;
        return jh1Var2;
    }

    public final to3 z() {
        return l();
    }
}
