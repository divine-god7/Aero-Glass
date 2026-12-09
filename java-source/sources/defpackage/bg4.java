package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class bg4 extends l1 implements u83, ha1, bh1 {
    public final int s;
    public final int t;
    public final b10 u;
    public Object[] v;
    public long w;
    public long x;
    public int y;
    public int z;

    public bg4(int i, int i2, b10 b10Var) {
        this.s = i;
        this.t = i2;
        this.u = b10Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:14:0x002f, B:18:0x0076, B:21:0x0080, B:30:0x0093, B:33:0x009a, B:34:0x009e, B:36:0x009f, B:42:0x0047), top: B:7:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r4v1, types: [l1] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [bg4] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ia1] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [m1] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [cg4] */
    /* JADX WARN: Type inference failed for: r9v8, types: [cg4] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ad -> B:15:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(defpackage.bg4 r8, defpackage.ia1 r9, defpackage.ne0 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.ag4
            if (r0 == 0) goto L13
            r0 = r10
            ag4 r0 = (defpackage.ag4) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            ag4 r0 = new ag4
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.v
            int r1 = r0.x
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5a
            r8 = 1
            if (r1 == r8) goto L4b
            if (r1 == r3) goto L3f
            if (r1 != r2) goto L39
            yb2 r8 = r0.u
            cg4 r9 = r0.t
            ia1 r1 = r0.s
            bg4 r4 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L73
        L36:
            r8 = move-exception
            goto Lb3
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return
        L3f:
            yb2 r8 = r0.u
            cg4 r9 = r0.t
            ia1 r1 = r0.s
            bg4 r4 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L36
            goto L76
        L4b:
            cg4 r9 = r0.t
            ia1 r8 = r0.s
            bg4 r1 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L57
            r10 = r8
            r8 = r1
            goto L66
        L57:
            r8 = move-exception
            r4 = r1
            goto Lb3
        L5a:
            defpackage.u42.R(r10)
            m1 r10 = r8.d()
            cg4 r10 = (defpackage.cg4) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L66:
            rh0 r1 = r0.p     // Catch: java.lang.Throwable -> Lb0
            r1.getClass()     // Catch: java.lang.Throwable -> Lb0
            c53 r4 = defpackage.c53.x     // Catch: java.lang.Throwable -> Lb0
            ph0 r1 = r1.q(r4)     // Catch: java.lang.Throwable -> Lb0
            yb2 r1 = (defpackage.yb2) r1     // Catch: java.lang.Throwable -> Lb0
        L73:
            r4 = r8
            r8 = r1
            r1 = r10
        L76:
            java.lang.Object r10 = r4.u(r9)     // Catch: java.lang.Throwable -> L36
            m04 r5 = defpackage.x92.j     // Catch: java.lang.Throwable -> L36
            bi0 r6 = defpackage.bi0.o
            if (r10 != r5) goto L91
            r0.r = r4     // Catch: java.lang.Throwable -> L36
            r0.s = r1     // Catch: java.lang.Throwable -> L36
            r0.t = r9     // Catch: java.lang.Throwable -> L36
            r0.u = r8     // Catch: java.lang.Throwable -> L36
            r0.x = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.i(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L76
            goto Laf
        L91:
            if (r8 == 0) goto L9f
            boolean r5 = r8.b()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L9a
            goto L9f
        L9a:
            java.util.concurrent.CancellationException r8 = r8.s()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        L9f:
            r0.r = r4     // Catch: java.lang.Throwable -> L36
            r0.s = r1     // Catch: java.lang.Throwable -> L36
            r0.t = r9     // Catch: java.lang.Throwable -> L36
            r0.u = r8     // Catch: java.lang.Throwable -> L36
            r0.x = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.m(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Laf:
            return
        Lb0:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb3:
            r4.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg4.k(bg4, ia1, ne0):void");
    }

    @Override // defpackage.bh1
    public final ha1 a(rh0 rh0Var, int i, b10 b10Var) {
        return x92.w(this, rh0Var, i, b10Var);
    }

    @Override // defpackage.ha1
    public final Object b(ia1 ia1Var, ne0 ne0Var) {
        k(this, ia1Var, ne0Var);
        return bi0.o;
    }

    public final Object i(cg4 cg4Var, ag4 ag4Var) {
        x30 x30Var = new x30(1, n63.E(ag4Var));
        x30Var.u();
        synchronized (this) {
            try {
                if (t(cg4Var) < 0) {
                    cg4Var.b = x30Var;
                } else {
                    x30Var.h(t45.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object t = x30Var.t();
        return t == bi0.o ? t : t45.a;
    }

    public final void j() {
        if (this.t != 0 || this.z > 1) {
            Object[] objArr = this.v;
            objArr.getClass();
            while (this.z > 0) {
                long p = p();
                int i = this.y;
                int i2 = this.z;
                if (objArr[((int) ((p + (i + i2)) - 1)) & (objArr.length - 1)] != x92.j) {
                    return;
                }
                this.z = i2 - 1;
                x92.b0(objArr, p() + this.y + this.z, null);
            }
        }
    }

    public final void l() {
        m1[] m1VarArr;
        Object[] objArr = this.v;
        objArr.getClass();
        x92.b0(objArr, p(), null);
        this.y--;
        long p = p() + 1;
        if (this.w < p) {
            this.w = p;
        }
        if (this.x < p) {
            if (this.p != 0 && (m1VarArr = this.o) != null) {
                for (m1 m1Var : m1VarArr) {
                    if (m1Var != null) {
                        cg4 cg4Var = (cg4) m1Var;
                        long j = cg4Var.a;
                        if (0 <= j && j < p) {
                            cg4Var.a = p;
                        }
                    }
                }
            }
            this.x = p;
        }
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        bg4 bg4Var;
        Throwable th;
        ne0[] o;
        zf4 zf4Var;
        if (r(obj)) {
            return t45.a;
        }
        byte b = 1;
        x30 x30Var = new x30(1, n63.E(ne0Var));
        x30Var.u();
        ne0[] ne0VarArr = kp0.a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    try {
                        x30Var.h(t45.a);
                        o = o(ne0VarArr);
                        zf4Var = null;
                        bg4Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        bg4Var = this;
                        throw th;
                    }
                } else {
                    try {
                        bg4Var = this;
                        try {
                            zf4 zf4Var2 = new zf4(bg4Var, p() + this.y + this.z, obj, x30Var);
                            bg4Var.n(zf4Var2);
                            bg4Var.z++;
                            if (bg4Var.t == 0) {
                                ne0VarArr = bg4Var.o(ne0VarArr);
                            }
                            o = ne0VarArr;
                            zf4Var = zf4Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        bg4Var = this;
                        th = th4;
                        throw th;
                    }
                }
                if (zf4Var != null) {
                    x30Var.x(new s30(zf4Var, b));
                }
                for (ne0 ne0Var2 : o) {
                    if (ne0Var2 != null) {
                        ne0Var2.h(t45.a);
                    }
                }
                Object t = x30Var.t();
                bi0 bi0Var = bi0.o;
                if (t != bi0Var) {
                    t = t45.a;
                }
                return t == bi0Var ? t : t45.a;
            } catch (Throwable th5) {
                th = th5;
                bg4Var = this;
            }
        }
    }

    public final void n(Object obj) {
        int i = this.y + this.z;
        Object[] objArr = this.v;
        if (objArr == null) {
            objArr = q(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = q(objArr, i, objArr.length * 2);
        }
        x92.b0(objArr, p() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ne0[] o(ne0[] ne0VarArr) {
        m1[] m1VarArr;
        cg4 cg4Var;
        x30 x30Var;
        int length = ne0VarArr.length;
        if (this.p != 0 && (m1VarArr = this.o) != null) {
            int length2 = m1VarArr.length;
            int i = 0;
            ne0VarArr = ne0VarArr;
            while (i < length2) {
                m1 m1Var = m1VarArr[i];
                if (m1Var != null && (x30Var = (cg4Var = (cg4) m1Var).b) != null && t(cg4Var) >= 0) {
                    int length3 = ne0VarArr.length;
                    ne0VarArr = ne0VarArr;
                    if (length >= length3) {
                        ne0VarArr = Arrays.copyOf(ne0VarArr, Math.max(2, ne0VarArr.length * 2));
                    }
                    ne0VarArr[length] = x30Var;
                    cg4Var.b = null;
                    length++;
                }
                i++;
                ne0VarArr = ne0VarArr;
            }
        }
        return ne0VarArr;
    }

    public final long p() {
        return Math.min(this.x, this.w);
    }

    public final Object[] q(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            kp.w("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.v = objArr2;
        if (objArr != null) {
            long p = p();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + p;
                x92.b0(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final boolean r(Object obj) {
        int i;
        boolean z;
        ne0[] ne0VarArr = kp0.a;
        synchronized (this) {
            if (s(obj)) {
                ne0VarArr = o(ne0VarArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (ne0 ne0Var : ne0VarArr) {
            if (ne0Var != null) {
                ne0Var.h(t45.a);
            }
        }
        return z;
    }

    public final boolean s(Object obj) {
        int i = this.p;
        int i2 = this.s;
        if (i != 0) {
            int i3 = this.y;
            int i4 = this.t;
            if (i3 >= i4 && this.x <= this.w) {
                int ordinal = this.u.ordinal();
                if (ordinal == 0) {
                    return false;
                }
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        kp.r();
                        return false;
                    }
                }
            }
            n(obj);
            int i5 = this.y + 1;
            this.y = i5;
            if (i5 > i4) {
                l();
            }
            long p = p() + this.y;
            long j = this.w;
            if (((int) (p - j)) > i2) {
                v(1 + j, this.x, p() + this.y, p() + this.y + this.z);
            }
        } else if (i2 != 0) {
            n(obj);
            int i6 = this.y + 1;
            this.y = i6;
            if (i6 > i2) {
                l();
            }
            this.x = p() + this.y;
            return true;
        }
        return true;
    }

    public final long t(cg4 cg4Var) {
        long j = cg4Var.a;
        if (j >= p() + this.y && (this.t > 0 || j > p() || this.z == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object u(cg4 cg4Var) {
        Object obj;
        ne0[] ne0VarArr = kp0.a;
        synchronized (this) {
            try {
                long t = t(cg4Var);
                if (t < 0) {
                    obj = x92.j;
                } else {
                    long j = cg4Var.a;
                    Object[] objArr = this.v;
                    objArr.getClass();
                    Object obj2 = objArr[((int) t) & (objArr.length - 1)];
                    if (obj2 instanceof zf4) {
                        obj2 = ((zf4) obj2).q;
                    }
                    cg4Var.a = t + 1;
                    Object obj3 = obj2;
                    ne0VarArr = w(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ne0 ne0Var : ne0VarArr) {
            if (ne0Var != null) {
                ne0Var.h(t45.a);
            }
        }
        return obj;
    }

    public final void v(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long p = p(); p < min; p++) {
            Object[] objArr = this.v;
            objArr.getClass();
            x92.b0(objArr, p, null);
        }
        this.w = j;
        this.x = j2;
        this.y = (int) (j3 - min);
        this.z = (int) (j4 - j3);
    }

    public final ne0[] w(long j) {
        long j2;
        long j3;
        int i;
        long j4;
        ne0[] ne0VarArr;
        ne0[] ne0VarArr2;
        m1[] m1VarArr;
        m04 m04Var = x92.j;
        ne0[] ne0VarArr3 = kp0.a;
        if (j <= this.x) {
            long p = p();
            long j5 = this.y + p;
            int i2 = this.t;
            if (i2 == 0 && this.z > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.p != 0 && (m1VarArr = this.o) != null) {
                for (m1 m1Var : m1VarArr) {
                    if (m1Var != null) {
                        long j6 = ((cg4) m1Var).a;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.x) {
                long p2 = p() + this.y;
                int i4 = this.p;
                int i5 = this.z;
                if (i4 > 0) {
                    j2 = 1;
                    i5 = Math.min(i5, i2 - ((int) (p2 - j5)));
                } else {
                    j2 = 1;
                }
                long j7 = this.z + p2;
                if (i5 > 0) {
                    ne0[] ne0VarArr4 = new ne0[i5];
                    Object[] objArr = this.v;
                    objArr.getClass();
                    j3 = j5;
                    long j8 = p2;
                    while (true) {
                        if (p2 >= j7) {
                            ne0VarArr2 = ne0VarArr4;
                            i = i2;
                            j4 = j7;
                            break;
                        }
                        ne0VarArr2 = ne0VarArr4;
                        Object obj = objArr[((int) p2) & (objArr.length - 1)];
                        if (obj != m04Var) {
                            obj.getClass();
                            zf4 zf4Var = (zf4) obj;
                            i = i2;
                            int i6 = i3 + 1;
                            j4 = j7;
                            ne0VarArr2[i3] = zf4Var.r;
                            x92.b0(objArr, p2, m04Var);
                            x92.b0(objArr, j8, zf4Var.q);
                            j8 += j2;
                            if (i6 >= i5) {
                                break;
                            }
                            i3 = i6;
                        } else {
                            i = i2;
                            j4 = j7;
                        }
                        p2 += j2;
                        ne0VarArr4 = ne0VarArr2;
                        i2 = i;
                        j7 = j4;
                    }
                    p2 = j8;
                    ne0VarArr = ne0VarArr2;
                } else {
                    j3 = j5;
                    i = i2;
                    j4 = j7;
                    ne0VarArr = ne0VarArr3;
                }
                long max = Math.max(this.w, Math.max(p, p2 - this.s));
                if (i == 0 && max < j4) {
                    Object[] objArr2 = this.v;
                    objArr2.getClass();
                    if (x92.j(objArr2[((int) max) & (objArr2.length - 1)], m04Var)) {
                        p2 += j2;
                        max += j2;
                    }
                }
                long j9 = p2;
                v(max, this.p == 0 ? j9 : j3, j9, j4);
                j();
                return ne0VarArr.length == 0 ? ne0VarArr : o(ne0VarArr);
            }
        }
        return ne0VarArr3;
    }
}
