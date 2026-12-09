package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ej4 {
    public static final n64 a = new n64(24);
    public static final sk b = new sk((byte) 15);
    public static final Object c = new Object();
    public static cj4 d;
    public static long e;
    public static final aj4 f;
    public static final v73 g;
    public static List h;
    public static List i;
    public static final ws1 j;
    public static final mq k;

    static {
        cj4 cj4Var = cj4.s;
        d = cj4Var;
        e = 2L;
        aj4 aj4Var = new aj4();
        aj4Var.b = new long[16];
        aj4Var.c = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        aj4Var.d = iArr;
        f = aj4Var;
        v73 v73Var = new v73();
        v73Var.b = new int[16];
        v73Var.c = new nb5[16];
        g = v73Var;
        s31 s31Var = s31.o;
        h = s31Var;
        i = s31Var;
        long j2 = e;
        e = 1 + j2;
        ws1 ws1Var = new ws1(j2, cj4Var, null, new j1((byte) 23));
        d = d.h(ws1Var.b);
        j = ws1Var;
        k = new mq(0);
    }

    public static final cj4 a(cj4 cj4Var, long j2, long j3) {
        while (x92.q(j2, j3) < 0) {
            cj4Var = cj4Var.h(j2);
            j2++;
        }
        return cj4Var;
    }

    public static final Object b(bg1 bg1Var) {
        r83 r83Var;
        Object u;
        ws1 ws1Var = j;
        synchronized (c) {
            try {
                r83Var = ws1Var.h;
                if (r83Var != null) {
                    k.addAndGet(1);
                }
                u = u(ws1Var, bg1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (r83Var != null) {
            try {
                List list = h;
                w64 w64Var = new w64(r83Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((pg1) list.get(i2)).f(w64Var, ws1Var);
                }
            } finally {
                k.addAndGet(-1);
            }
        }
        synchronized (c) {
            d();
            if (r83Var != null) {
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((qn4) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                        }
                        if (i3 == length) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        return u;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        v73 v73Var = g;
        int i2 = v73Var.a;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            nb5 nb5Var = ((nb5[]) v73Var.c)[i3];
            Object obj = nb5Var != null ? nb5Var.get() : null;
            if (obj != null && o((qn4) obj)) {
                if (i4 != i3) {
                    ((nb5[]) v73Var.c)[i4] = nb5Var;
                    int[] iArr = (int[]) v73Var.b;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((nb5[]) v73Var.c)[i5] = null;
            ((int[]) v73Var.b)[i5] = 0;
        }
        if (i4 != i2) {
            v73Var.a = i4;
        }
    }

    public static final xi4 e(xi4 xi4Var, bg1 bg1Var, boolean z) {
        boolean z2 = xi4Var instanceof v83;
        if (z2 || xi4Var == null) {
            return new b25(z2 ? (v83) xi4Var : null, bg1Var, null, false, z);
        }
        return new c25(xi4Var, bg1Var, false, z);
    }

    public static final sn4 f(sn4 sn4Var) {
        sn4 r;
        xi4 h2 = h();
        sn4 r2 = r(sn4Var, h2.g(), h2.d());
        if (r2 != null) {
            return r2;
        }
        synchronized (c) {
            xi4 h3 = h();
            r = r(sn4Var, h3.g(), h3.d());
        }
        if (r != null) {
            return r;
        }
        q();
        throw null;
    }

    public static final sn4 g(sn4 sn4Var, xi4 xi4Var) {
        sn4 r;
        sn4 r2 = r(sn4Var, xi4Var.g(), xi4Var.d());
        if (r2 != null) {
            return r2;
        }
        synchronized (c) {
            r = r(sn4Var, xi4Var.g(), xi4Var.d());
        }
        if (r != null) {
            return r;
        }
        q();
        throw null;
    }

    public static final xi4 h() {
        xi4 xi4Var = (xi4) b.h();
        return xi4Var == null ? j : xi4Var;
    }

    public static final bg1 i(bg1 bg1Var, bg1 bg1Var2, boolean z) {
        if (!z) {
            bg1Var2 = null;
        }
        return (bg1Var == null || bg1Var2 == null || bg1Var == bg1Var2) ? bg1Var == null ? bg1Var2 : bg1Var : new dj4(bg1Var, bg1Var2, (byte) 0);
    }

    public static final bg1 j(bg1 bg1Var, bg1 bg1Var2) {
        return (bg1Var == null || bg1Var2 == null || bg1Var == bg1Var2) ? bg1Var == null ? bg1Var2 : bg1Var : new dj4(bg1Var, bg1Var2, (byte) 1);
    }

    public static final sn4 k(sn4 sn4Var, qn4 qn4Var) {
        sn4 b2 = qn4Var.b();
        long j2 = e;
        aj4 aj4Var = f;
        if (aj4Var.a > 0) {
            j2 = aj4Var.b[0];
        }
        long j3 = j2 - 1;
        sn4 sn4Var2 = null;
        sn4 sn4Var3 = null;
        while (true) {
            if (b2 == null) {
                break;
            }
            long j4 = b2.a;
            if (j4 == 0) {
                break;
            }
            if (j4 != 0 && x92.q(j4, j3) <= 0 && !cj4.s.e(j4)) {
                if (sn4Var3 == null) {
                    sn4Var3 = b2;
                } else if (x92.q(b2.a, sn4Var3.a) >= 0) {
                    sn4Var2 = sn4Var3;
                }
            }
            b2 = b2.b;
        }
        sn4Var2 = b2;
        if (sn4Var2 != null) {
            sn4Var2.a = Long.MAX_VALUE;
            return sn4Var2;
        }
        sn4 b3 = sn4Var.b(Long.MAX_VALUE);
        b3.b = qn4Var.b();
        qn4Var.e(b3);
        return b3;
    }

    public static final void l(xi4 xi4Var, qn4 qn4Var) {
        xi4Var.t(xi4Var.h() + 1);
        bg1 i2 = xi4Var.i();
        if (i2 != null) {
            i2.k(qn4Var);
        }
    }

    public static final HashMap m(long j2, v83 v83Var, cj4 cj4Var) {
        long[] jArr;
        cj4 cj4Var2;
        long[] jArr2;
        cj4 cj4Var3;
        int i2;
        int i3;
        sn4 r;
        r83 x = v83Var.x();
        if (x != null) {
            long g2 = v83Var.g();
            cj4 f2 = v83Var.d().h(g2).f(v83Var.j);
            Object[] objArr = x.b;
            long[] jArr3 = x.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                qn4 qn4Var = (qn4) objArr[(i4 << 3) + i7];
                                sn4 b2 = qn4Var.b();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                sn4 r2 = r(b2, j2, cj4Var);
                                if (r2 == null || (r = r(b2, g2, f2)) == null || r2.equals(r)) {
                                    cj4Var3 = f2;
                                } else {
                                    cj4Var3 = f2;
                                    sn4 r3 = r(b2, g2, v83Var.d());
                                    if (r3 == null) {
                                        q();
                                        throw null;
                                    }
                                    sn4 d2 = qn4Var.d(r, r2, r3);
                                    if (d2 == null) {
                                        return null;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(r2, d2);
                                    hashMap = hashMap;
                                }
                            } else {
                                jArr2 = jArr3;
                                cj4Var3 = f2;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            f2 = cj4Var3;
                        }
                        jArr = jArr3;
                        cj4Var2 = f2;
                        if (i6 != i5) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        cj4Var2 = f2;
                    }
                    if (i4 == length) {
                        return hashMap;
                    }
                    i4++;
                    jArr3 = jArr;
                    f2 = cj4Var2;
                }
            }
        }
        return null;
    }

    public static final sn4 n(sn4 sn4Var, rn4 rn4Var, xi4 xi4Var, sn4 sn4Var2) {
        sn4 k2;
        if (xi4Var.f()) {
            xi4Var.n(rn4Var);
        }
        long g2 = xi4Var.g();
        if (sn4Var2.a == g2) {
            return sn4Var2;
        }
        synchronized (c) {
            k2 = k(sn4Var, rn4Var);
        }
        k2.a = g2;
        xi4Var.n(rn4Var);
        return k2;
    }

    public static final boolean o(qn4 qn4Var) {
        sn4 sn4Var;
        long j2 = e;
        aj4 aj4Var = f;
        if (aj4Var.a > 0) {
            j2 = aj4Var.b[0];
        }
        sn4 sn4Var2 = null;
        sn4 sn4Var3 = null;
        int i2 = 0;
        for (sn4 b2 = qn4Var.b(); b2 != null; b2 = b2.b) {
            long j3 = b2.a;
            if (j3 != 0) {
                if (x92.q(j3, j2) >= 0) {
                    i2++;
                } else if (sn4Var2 == null) {
                    i2++;
                    sn4Var2 = b2;
                } else {
                    if (x92.q(b2.a, sn4Var2.a) < 0) {
                        sn4Var = sn4Var2;
                        sn4Var2 = b2;
                    } else {
                        sn4Var = b2;
                    }
                    if (sn4Var3 == null) {
                        sn4Var3 = qn4Var.b();
                        sn4 sn4Var4 = sn4Var3;
                        while (true) {
                            if (sn4Var3 == null) {
                                sn4Var3 = sn4Var4;
                                break;
                            }
                            if (x92.q(sn4Var3.a, j2) >= 0) {
                                break;
                            }
                            if (x92.q(sn4Var4.a, sn4Var3.a) < 0) {
                                sn4Var4 = sn4Var3;
                            }
                            sn4Var3 = sn4Var3.b;
                        }
                    }
                    sn4Var2.a = 0L;
                    sn4Var2.a(sn4Var3);
                    sn4Var2 = sn4Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(qn4 qn4Var) {
        if (o(qn4Var)) {
            v73 v73Var = g;
            int i2 = v73Var.a;
            int identityHashCode = System.identityHashCode(qn4Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = v73Var.a - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) v73Var.b)[i6];
                    if (i7 < identityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > identityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        nb5 nb5Var = ((nb5[]) v73Var.c)[i6];
                        if (qn4Var != (nb5Var != null ? nb5Var.get() : null)) {
                            for (int i8 = i6 - 1; -1 < i8 && ((int[]) v73Var.b)[i8] == identityHashCode; i8--) {
                                nb5 nb5Var2 = ((nb5[]) v73Var.c)[i8];
                                if ((nb5Var2 != null ? nb5Var2.get() : null) == qn4Var) {
                                    i3 = i8;
                                    break;
                                }
                            }
                            i6++;
                            int i9 = v73Var.a;
                            while (true) {
                                if (i6 >= i9) {
                                    i3 = -(v73Var.a + 1);
                                    break;
                                } else {
                                    if (((int[]) v73Var.b)[i6] != identityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    nb5 nb5Var3 = ((nb5[]) v73Var.c)[i6];
                                    if ((nb5Var3 != null ? nb5Var3.get() : null) == qn4Var) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                        }
                        i3 = i6;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            nb5[] nb5VarArr = (nb5[]) v73Var.c;
            int length = nb5VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                nb5[] nb5VarArr2 = new nb5[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(nb5VarArr, i10, nb5VarArr2, i12, i2 - i10);
                System.arraycopy((nb5[]) v73Var.c, 0, nb5VarArr2, 0, i10);
                aq.n0((int[]) v73Var.b, iArr, i12, i10, i2);
                aq.q0((int[]) v73Var.b, iArr, 0, i10, 6);
                v73Var.c = nb5VarArr2;
                v73Var.b = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(nb5VarArr, i10, nb5VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) v73Var.b;
                aq.n0(iArr2, iArr2, i13, i10, i2);
            }
            ((nb5[]) v73Var.c)[i10] = new nb5(qn4Var);
            ((int[]) v73Var.b)[i10] = identityHashCode;
            v73Var.a++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final sn4 r(sn4 sn4Var, long j2, cj4 cj4Var) {
        sn4 sn4Var2 = null;
        while (sn4Var != null) {
            long j3 = sn4Var.a;
            if (j3 != 0 && x92.q(j3, j2) <= 0 && !cj4Var.e(j3) && (sn4Var2 == null || x92.q(sn4Var2.a, sn4Var.a) < 0)) {
                sn4Var2 = sn4Var;
            }
            sn4Var = sn4Var.b;
        }
        if (sn4Var2 != null) {
            return sn4Var2;
        }
        return null;
    }

    public static final sn4 s(sn4 sn4Var, qn4 qn4Var) {
        sn4 r;
        xi4 h2 = h();
        bg1 e2 = h2.e();
        if (e2 != null) {
            e2.k(qn4Var);
        }
        sn4 r2 = r(sn4Var, h2.g(), h2.d());
        if (r2 != null) {
            return r2;
        }
        synchronized (c) {
            xi4 h3 = h();
            sn4 b2 = qn4Var.b();
            b2.getClass();
            r = r(b2, h3.g(), h3.d());
            if (r == null) {
                q();
                throw null;
            }
        }
        return r;
    }

    public static final void t(int i2) {
        aj4 aj4Var = f;
        int i3 = aj4Var.d[i2];
        aj4Var.b(i3, aj4Var.a - 1);
        aj4Var.a--;
        long[] jArr = aj4Var.b;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (x92.q(jArr[i5], j2) <= 0) {
                break;
            }
            aj4Var.b(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = aj4Var.b;
        int i6 = aj4Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < aj4Var.a && x92.q(jArr2[i7], jArr2[i8]) < 0) {
                if (x92.q(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                aj4Var.b(i7, i3);
                i3 = i7;
            } else {
                if (x92.q(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                aj4Var.b(i8, i3);
                i3 = i8;
            }
        }
        aj4Var.d[i2] = aj4Var.e;
        aj4Var.e = i2;
    }

    public static final Object u(ws1 ws1Var, bg1 bg1Var) {
        long j2 = ws1Var.b;
        Object k2 = bg1Var.k(d.d(j2));
        long j3 = e;
        e = 1 + j3;
        cj4 d2 = d.d(j2);
        d = d2;
        ws1Var.b = j3;
        ws1Var.a = d2;
        ws1Var.g = 0;
        ws1Var.h = null;
        ws1Var.o();
        d = d.h(j3);
        return k2;
    }

    public static final void v(xi4 xi4Var) {
        Long valueOf;
        if (d.e(xi4Var.g())) {
            return;
        }
        long g2 = xi4Var.g();
        boolean z = xi4Var.c;
        v83 v83Var = xi4Var instanceof v83 ? (v83) xi4Var : null;
        String valueOf2 = v83Var != null ? Boolean.valueOf(v83Var.m) : "read-only";
        synchronized (c) {
            aj4 aj4Var = f;
            valueOf = Long.valueOf(aj4Var.a > 0 ? aj4Var.b[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + g2 + ", disposed=" + z + ", applied=" + valueOf2 + ", lowestPin=" + valueOf).toString());
    }

    public static final sn4 w(sn4 sn4Var, qn4 qn4Var, xi4 xi4Var) {
        sn4 r;
        sn4 r2;
        if (xi4Var.f()) {
            xi4Var.n(qn4Var);
        }
        long g2 = xi4Var.g();
        sn4 r3 = r(sn4Var, g2, xi4Var.d());
        if (r3 == null) {
            synchronized (c) {
                xi4 h2 = h();
                sn4 b2 = qn4Var.b();
                b2.getClass();
                r2 = r(b2, h2.g(), h2.d());
                if (r2 == null) {
                    q();
                    throw null;
                }
            }
            r3 = r2;
        }
        if (r3.a == xi4Var.g()) {
            return r3;
        }
        synchronized (c) {
            r = r(qn4Var.b(), g2, xi4Var.d());
            if (r == null) {
                q();
                throw null;
            }
            if (r.a != g2) {
                sn4 k2 = k(r, qn4Var);
                k2.a(r);
                k2.a = xi4Var.g();
                r = k2;
            }
        }
        xi4Var.n(qn4Var);
        return r;
    }
}
