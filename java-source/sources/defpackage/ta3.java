package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ta3 extends hb3 {
    public final f53 c;
    public cb3 f;
    public qs3 g;
    public boolean h;
    public final v90 d = new v90();
    public final m03 e = new m03(2);
    public boolean i = true;
    public boolean j = true;

    public ta3(f53 f53Var) {
        this.c = f53Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    @Override // defpackage.hb3
    public final boolean a(m03 m03Var, ok2 ok2Var, h77 h77Var, boolean z) {
        v90 v90Var;
        m03 m03Var2;
        xs3 xs3Var;
        boolean z2;
        boolean z3;
        qs3 qs3Var;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        int i4;
        boolean a = super.a(m03Var, ok2Var, h77Var, z);
        gr0 gr0Var = this.c;
        boolean z6 = true;
        if (gr0Var.B) {
            ?? r8 = 0;
            while (gr0Var != 0) {
                if (gr0Var instanceof bt3) {
                    this.f = oy5.a((bt3) gr0Var);
                } else if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                    f53 f53Var = gr0Var.D;
                    int i5 = 0;
                    gr0Var = gr0Var;
                    r8 = r8;
                    while (f53Var != null) {
                        if ((f53Var.q & 16) != 0) {
                            i5++;
                            r8 = r8;
                            if (i5 == 1) {
                                gr0Var = f53Var;
                            } else {
                                if (r8 == 0) {
                                    r8 = new z83(new f53[16]);
                                }
                                if (gr0Var != 0) {
                                    r8.b(gr0Var);
                                    gr0Var = 0;
                                }
                                r8.b(f53Var);
                            }
                        }
                        f53Var = f53Var.t;
                        gr0Var = gr0Var;
                        r8 = r8;
                    }
                    if (i5 == 1) {
                    }
                }
                gr0Var = x92.O(r8);
            }
            if (this.f != null) {
                int e = m03Var.e();
                int i6 = 0;
                while (true) {
                    v90Var = this.d;
                    m03Var2 = this.e;
                    if (i6 >= e) {
                        break;
                    }
                    long b = m03Var.b(i6);
                    xs3 xs3Var2 = (xs3) m03Var.f(i6);
                    if (v90Var.d(b)) {
                        long h = xs3Var2.h();
                        z5 = z6;
                        long e2 = xs3Var2.e();
                        if ((((h & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((e2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            ArrayList arrayList = new ArrayList(xs3Var2.c().size());
                            List c = xs3Var2.c();
                            z4 = a;
                            int size = c.size();
                            i2 = e;
                            int i7 = 0;
                            while (i7 < size) {
                                pv1 pv1Var = (pv1) c.get(i7);
                                int i8 = size;
                                int i9 = i7;
                                long c2 = pv1Var.c();
                                if ((((c2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long e3 = pv1Var.e();
                                    i4 = i6;
                                    cb3 cb3Var = this.f;
                                    cb3Var.getClass();
                                    arrayList.add(new pv1(e3, cb3Var.K(ok2Var, c2), pv1Var.d(), pv1Var.b(), pv1Var.a()));
                                } else {
                                    i4 = i6;
                                }
                                i7 = i9 + 1;
                                size = i8;
                                i6 = i4;
                            }
                            i3 = i6;
                            cb3 cb3Var2 = this.f;
                            cb3Var2.getClass();
                            long K = cb3Var2.K(ok2Var, h);
                            cb3 cb3Var3 = this.f;
                            cb3Var3.getClass();
                            m03Var2.c(b, xs3.b(xs3Var2, cb3Var3.K(ok2Var, e2), K, arrayList));
                        } else {
                            z4 = a;
                            i2 = e;
                            i3 = i6;
                        }
                    } else {
                        z4 = a;
                        i2 = e;
                        z5 = z6;
                        i3 = i6;
                    }
                    i6 = i3 + 1;
                    z6 = z5;
                    a = z4;
                    e = i2;
                }
                boolean z7 = a;
                boolean z8 = z6;
                if (m03Var2.e() == 0) {
                    v90Var.c();
                    this.a.g();
                    return z8;
                }
                int h2 = v90Var.h();
                while (true) {
                    h2--;
                    if (-1 >= h2) {
                        break;
                    }
                    long g = v90Var.g(h2);
                    if (m03Var.o) {
                        int i10 = m03Var.r;
                        long[] jArr = m03Var.p;
                        Object[] objArr = m03Var.q;
                        int i11 = 0;
                        for (int i12 = 0; i12 < i10; i12++) {
                            Object obj = objArr[i12];
                            if (obj != z36.a) {
                                if (i12 != i11) {
                                    jArr[i11] = jArr[i12];
                                    objArr[i11] = obj;
                                    objArr[i12] = null;
                                }
                                i11++;
                            }
                        }
                        m03Var.o = false;
                        m03Var.r = i11;
                    }
                    if (w70.n(m03Var.p, m03Var.r, g) < 0) {
                        v90Var.o(h2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(m03Var2.e());
                int e4 = m03Var2.e();
                for (int i13 = 0; i13 < e4; i13++) {
                    arrayList2.add(m03Var2.f(i13));
                }
                qs3 qs3Var2 = new qs3(arrayList2, h77Var);
                int size2 = arrayList2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        xs3Var = null;
                        break;
                    }
                    ?? r5 = arrayList2.get(i14);
                    if (h77Var.a(((xs3) r5).d())) {
                        xs3Var = r5;
                        break;
                    }
                    i14++;
                }
                xs3 xs3Var3 = xs3Var;
                if (xs3Var3 != null) {
                    if (z) {
                        z2 = false;
                        if (!this.i && (xs3Var3.f() || xs3Var3.i())) {
                            this.f.getClass();
                            this.i = !ky5.e(r3.q, xs3Var3);
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                    }
                    boolean z9 = this.i;
                    boolean z10 = this.h;
                    if (z9 == z10 || !((i = qs3Var2.f) == 3 || i == 4 || i == 5)) {
                        int i15 = qs3Var2.f;
                        if (i15 == 4 && z10 && !this.j) {
                            qs3Var2.f = 3;
                        } else if (i15 == 5 && z9 && xs3Var3.f()) {
                            qs3Var2.f = 3;
                        }
                    } else {
                        qs3Var2.f = z9 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z7 && qs3Var2.f == 3 && (qs3Var = this.g) != null) {
                    ?? r1 = qs3Var.a;
                    int size3 = r1.size();
                    ?? r4 = qs3Var2.a;
                    if (size3 == r4.size()) {
                        int size4 = r4.size();
                        for (?? r52 = z2; r52 < size4; r52++) {
                            if (qc3.c(((xs3) r1.get(r52)).e(), ((xs3) r4.get(r52)).e())) {
                            }
                        }
                        z3 = z2;
                        this.g = qs3Var2;
                        return z3;
                    }
                }
                z3 = z8;
                this.g = qs3Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // defpackage.hb3
    public final void b(h77 h77Var) {
        super.b(h77Var);
        qs3 qs3Var = this.g;
        if (qs3Var == null) {
            return;
        }
        this.h = this.i;
        List list = qs3Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xs3 xs3Var = (xs3) list.get(i);
            boolean f = xs3Var.f();
            boolean a = h77Var.a(xs3Var.d());
            boolean z = this.i;
            if ((!f && !a) || (!f && !z)) {
                this.d.n(xs3Var.d());
            }
        }
        this.i = false;
        this.j = qs3Var.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [z83] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [z83] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [f53] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [f53] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        z83 z83Var = this.a;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((ta3) objArr[i2]).c();
        }
        gr0 gr0Var = this.c;
        ?? r1 = 0;
        while (gr0Var != 0) {
            if (gr0Var instanceof bt3) {
                ((bt3) gr0Var).x0();
            } else if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                f53 f53Var = gr0Var.D;
                int i3 = 0;
                r1 = r1;
                gr0Var = gr0Var;
                while (f53Var != null) {
                    if ((f53Var.q & 16) != 0) {
                        i3++;
                        r1 = r1;
                        if (i3 == 1) {
                            gr0Var = f53Var;
                        } else {
                            if (r1 == 0) {
                                r1 = new z83(new f53[16]);
                            }
                            if (gr0Var != 0) {
                                r1.b(gr0Var);
                                gr0Var = 0;
                            }
                            r1.b(f53Var);
                        }
                    }
                    f53Var = f53Var.t;
                    r1 = r1;
                    gr0Var = gr0Var;
                }
                if (i3 == 1) {
                }
            }
            gr0Var = x92.O(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x009e A[LOOP:0: B:5:0x009c->B:6:0x009e, LOOP_END] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(defpackage.h77 r15) {
        /*
            r14 = this;
            m03 r0 = r14.e
            int r1 = r0.e()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto Ld
        La:
            r9 = r3
            goto L94
        Ld:
            f53 r1 = r14.c
            boolean r4 = r1.B
            if (r4 != 0) goto L14
            goto La
        L14:
            cb3 r4 = r1.v
            if (r4 == 0) goto L21
            gl2 r4 = r4.I
            if (r4 == 0) goto L21
            boolean r4 = r4.J()
            goto L22
        L21:
            r4 = r3
        L22:
            if (r4 != 0) goto L25
            goto La
        L25:
            qs3 r4 = r14.g
            r4.getClass()
            cb3 r5 = r14.f
            r5.getClass()
            long r5 = r5.q
            r7 = r1
            r8 = r2
        L33:
            r9 = 1
            if (r7 == 0) goto L7d
            boolean r10 = r7 instanceof defpackage.bt3
            if (r10 == 0) goto L42
            bt3 r7 = (defpackage.bt3) r7
            rs3 r9 = defpackage.rs3.q
            r7.S(r4, r9, r5)
            goto L78
        L42:
            int r10 = r7.q
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L78
            boolean r10 = r7 instanceof defpackage.gr0
            if (r10 == 0) goto L78
            r10 = r7
            gr0 r10 = (defpackage.gr0) r10
            f53 r10 = r10.D
            r12 = r3
        L53:
            if (r10 == 0) goto L75
            int r13 = r10.q
            r13 = r13 & r11
            if (r13 == 0) goto L72
            int r12 = r12 + 1
            if (r12 != r9) goto L60
            r7 = r10
            goto L72
        L60:
            if (r8 != 0) goto L69
            z83 r8 = new z83
            f53[] r13 = new defpackage.f53[r11]
            r8.<init>(r13)
        L69:
            if (r7 == 0) goto L6f
            r8.b(r7)
            r7 = r2
        L6f:
            r8.b(r10)
        L72:
            f53 r10 = r10.t
            goto L53
        L75:
            if (r12 != r9) goto L78
            goto L33
        L78:
            f53 r7 = defpackage.x92.O(r8)
            goto L33
        L7d:
            boolean r1 = r1.B
            if (r1 == 0) goto L94
            z83 r1 = r14.a
            java.lang.Object[] r4 = r1.o
            int r1 = r1.q
            r5 = r3
        L88:
            if (r5 >= r1) goto L94
            r6 = r4[r5]
            ta3 r6 = (defpackage.ta3) r6
            r6.d(r15)
            int r5 = r5 + 1
            goto L88
        L94:
            r14.b(r15)
            int r15 = r0.r
            java.lang.Object[] r1 = r0.q
            r4 = r3
        L9c:
            if (r4 >= r15) goto La3
            r1[r4] = r2
            int r4 = r4 + 1
            goto L9c
        La3:
            r0.r = r3
            r0.o = r3
            r14.f = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta3.d(h77):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [f53] */
    /* JADX WARN: Type inference failed for: r0v3, types: [f53] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [f53] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [z83] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [z83] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v10, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(h77 h77Var, boolean z) {
        gl2 gl2Var;
        if (this.e.e() == 0) {
            return false;
        }
        gr0 gr0Var = this.c;
        if (gr0Var.B) {
            cb3 cb3Var = gr0Var.v;
            if ((cb3Var == null || (gl2Var = cb3Var.I) == null) ? false : gl2Var.J()) {
                qs3 qs3Var = this.g;
                qs3Var.getClass();
                cb3 cb3Var2 = this.f;
                cb3Var2.getClass();
                long j = cb3Var2.q;
                gr0 gr0Var2 = gr0Var;
                ?? r7 = 0;
                while (gr0Var2 != 0) {
                    if (gr0Var2 instanceof bt3) {
                        ((bt3) gr0Var2).S(qs3Var, rs3.o, j);
                    } else if ((gr0Var2.q & 16) != 0 && (gr0Var2 instanceof gr0)) {
                        f53 f53Var = gr0Var2.D;
                        int i = 0;
                        gr0Var2 = gr0Var2;
                        r7 = r7;
                        while (f53Var != null) {
                            if ((f53Var.q & 16) != 0) {
                                i++;
                                r7 = r7;
                                if (i == 1) {
                                    gr0Var2 = f53Var;
                                } else {
                                    if (r7 == 0) {
                                        r7 = new z83(new f53[16]);
                                    }
                                    if (gr0Var2 != 0) {
                                        r7.b(gr0Var2);
                                        gr0Var2 = 0;
                                    }
                                    r7.b(f53Var);
                                }
                            }
                            f53Var = f53Var.t;
                            gr0Var2 = gr0Var2;
                            r7 = r7;
                        }
                        if (i == 1) {
                        }
                    }
                    gr0Var2 = x92.O(r7);
                }
                if (gr0Var.B) {
                    z83 z83Var = this.a;
                    Object[] objArr = z83Var.o;
                    int i2 = z83Var.q;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ta3 ta3Var = (ta3) objArr[i3];
                        this.f.getClass();
                        ta3Var.e(h77Var, z);
                    }
                }
                if (gr0Var.B) {
                    ?? r13 = 0;
                    while (gr0Var != 0) {
                        if (gr0Var instanceof bt3) {
                            ((bt3) gr0Var).S(qs3Var, rs3.p, j);
                        } else if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                            f53 f53Var2 = gr0Var.D;
                            int i4 = 0;
                            gr0Var = gr0Var;
                            r13 = r13;
                            while (f53Var2 != null) {
                                if ((f53Var2.q & 16) != 0) {
                                    i4++;
                                    r13 = r13;
                                    if (i4 == 1) {
                                        gr0Var = f53Var2;
                                    } else {
                                        if (r13 == 0) {
                                            r13 = new z83(new f53[16]);
                                        }
                                        if (gr0Var != 0) {
                                            r13.b(gr0Var);
                                            gr0Var = 0;
                                        }
                                        r13.b(f53Var2);
                                    }
                                }
                                f53Var2 = f53Var2.t;
                                gr0Var = gr0Var;
                                r13 = r13;
                            }
                            if (i4 == 1) {
                            }
                        }
                        gr0Var = x92.O(r13);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, h83 h83Var) {
        v90 v90Var = this.d;
        if (v90Var.d(j) && !h83Var.e(this)) {
            v90Var.n(j);
            this.e.d(j);
        }
        z83 z83Var = this.a;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((ta3) objArr[i2]).f(j, h83Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ")";
    }
}
