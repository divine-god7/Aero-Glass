package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nv0 extends sn4 {
    public static final Object h = new Object();
    public long c;
    public int d;
    public d83 e;
    public Object f;
    public int g;

    public nv0(long j) {
        super(j);
        d83 d83Var = gc3.a;
        d83Var.getClass();
        this.e = d83Var;
        this.f = h;
    }

    @Override // defpackage.sn4
    public final void a(sn4 sn4Var) {
        sn4Var.getClass();
        nv0 nv0Var = (nv0) sn4Var;
        this.e = nv0Var.e;
        this.f = nv0Var.f;
        this.g = nv0Var.g;
    }

    public final boolean c(ov0 ov0Var, xi4 xi4Var) {
        boolean z;
        boolean z2;
        Object obj = ej4.c;
        synchronized (obj) {
            z = true;
            if (this.c == xi4Var.g()) {
                if (this.d == xi4Var.h()) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        if (this.f == h || (z2 && this.g != d(ov0Var, xi4Var))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.c = xi4Var.g();
            this.d = xi4Var.h();
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [nv0] */
    /* JADX WARN: Type inference failed for: r13v5, types: [sn4] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, sn4] */
    public final int d(ov0 ov0Var, xi4 xi4Var) {
        d83 d83Var;
        int i;
        long[] jArr;
        int i2;
        Object[] objArr;
        long[] jArr2;
        int i3;
        Object[] objArr2;
        long j;
        long j2;
        int i4;
        ?? g;
        synchronized (ej4.c) {
            d83Var = this.e;
        }
        int i5 = 7;
        if (d83Var.e == 0) {
            return 7;
        }
        z83 a = mj4.a();
        Object[] objArr3 = a.o;
        int i6 = a.q;
        boolean z = false;
        for (int i7 = 0; i7 < i6; i7++) {
            ((hh1) objArr3[i7]).b();
        }
        try {
            Object[] objArr4 = d83Var.b;
            int[] iArr = d83Var.c;
            long[] jArr3 = d83Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                i = 7;
                int i8 = 0;
                while (true) {
                    long j3 = jArr3[i8];
                    long j4 = -9187201950435737472L;
                    if ((((~j3) << i5) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        i2 = i5;
                        int i11 = z ? 1 : 0;
                        while (i11 < i10) {
                            if ((j3 & 255) < 128) {
                                int i12 = (i8 << 3) + i11;
                                j2 = j4;
                                qn4 qn4Var = (qn4) objArr4[i12];
                                int i13 = i9;
                                if (iArr[i12] != 1) {
                                    jArr2 = jArr3;
                                    i3 = i11;
                                    objArr2 = objArr4;
                                    j = j3;
                                } else {
                                    if (qn4Var instanceof ov0) {
                                        ov0 ov0Var2 = (ov0) qn4Var;
                                        g = ov0Var2.h((nv0) ej4.g(ov0Var2.r, xi4Var), xi4Var, z, ov0Var2.p);
                                        d83 d83Var2 = g.e;
                                        Object[] objArr5 = d83Var2.b;
                                        long[] jArr4 = d83Var2.a;
                                        int length2 = jArr4.length - 2;
                                        jArr2 = jArr3;
                                        i3 = i11;
                                        objArr2 = objArr4;
                                        if (length2 >= 0) {
                                            int i14 = 0;
                                            while (true) {
                                                long j5 = jArr4[i14];
                                                j = j3;
                                                int i15 = i;
                                                if ((((~j5) << i2) & j5 & j2) != j2) {
                                                    int i16 = 8 - ((~(i14 - length2)) >>> 31);
                                                    for (int i17 = 0; i17 < i16; i17++) {
                                                        if ((j5 & 255) < 128) {
                                                            i15 = (i15 * 31) + System.identityHashCode((qn4) objArr5[(i14 << 3) + i17]);
                                                        }
                                                        j5 >>= i13;
                                                    }
                                                    if (i16 != i13) {
                                                        i = i15;
                                                        break;
                                                    }
                                                }
                                                i = i15;
                                                if (i14 == length2) {
                                                    break;
                                                }
                                                i14++;
                                                j3 = j;
                                                i13 = 8;
                                            }
                                        } else {
                                            j = j3;
                                        }
                                    } else {
                                        jArr2 = jArr3;
                                        i3 = i11;
                                        objArr2 = objArr4;
                                        j = j3;
                                        g = ej4.g(qn4Var.b(), xi4Var);
                                    }
                                    i = (((i * 31) + System.identityHashCode(g)) * 31) + Long.hashCode(g.a);
                                }
                                i4 = 8;
                            } else {
                                jArr2 = jArr3;
                                i3 = i11;
                                objArr2 = objArr4;
                                j = j3;
                                j2 = j4;
                                i4 = i9;
                            }
                            j3 = j >> i4;
                            i9 = i4;
                            j4 = j2;
                            objArr4 = objArr2;
                            z = false;
                            i11 = i3 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        objArr = objArr4;
                        if (i10 != i9) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i2 = i5;
                        objArr = objArr4;
                    }
                    if (i8 == length) {
                        i5 = i;
                        break;
                    }
                    i8++;
                    i5 = i2;
                    jArr3 = jArr;
                    objArr4 = objArr;
                    z = false;
                }
            }
            i = i5;
            Object[] objArr6 = a.o;
            int i18 = a.q;
            for (int i19 = 0; i19 < i18; i19++) {
                ((hh1) objArr6[i19]).a();
            }
            return i;
        } catch (Throwable th) {
            Object[] objArr7 = a.o;
            int i20 = a.q;
            for (int i21 = 0; i21 < i20; i21++) {
                ((hh1) objArr7[i21]).a();
            }
            throw th;
        }
    }
}
