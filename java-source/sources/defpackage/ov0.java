package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ov0 extends rn4 implements hn4 {
    public final zf1 p;
    public final lj4 q;
    public nv0 r = new nv0(ej4.h().g());

    public ov0(zf1 zf1Var, lj4 lj4Var) {
        this.p = zf1Var;
        this.q = lj4Var;
    }

    @Override // defpackage.qn4
    public final sn4 b() {
        return this.r;
    }

    @Override // defpackage.qn4
    public final void e(sn4 sn4Var) {
        this.r = (nv0) sn4Var;
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        bg1 e = ej4.h().e();
        if (e != null) {
            e.k(this);
        }
        xi4 h = ej4.h();
        return h((nv0) ej4.g(this.r, h), h, true, this.p).f;
    }

    public final nv0 h(nv0 nv0Var, xi4 xi4Var, boolean z, zf1 zf1Var) {
        z83 a;
        lj4 lj4Var;
        int i;
        nv0 nv0Var2 = nv0Var;
        if (nv0Var2.c(this, xi4Var)) {
            if (z) {
                a = mj4.a();
                Object[] objArr = a.o;
                int i2 = a.q;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((hh1) objArr[i3]).b();
                }
                try {
                    d83 d83Var = nv0Var2.e;
                    sk skVar = mj4.a;
                    y82 y82Var = (y82) skVar.h();
                    if (y82Var == null) {
                        y82Var = new y82();
                        skVar.z(y82Var);
                    }
                    int i4 = y82Var.a;
                    Object[] objArr2 = d83Var.b;
                    int[] iArr = d83Var.c;
                    long[] jArr = d83Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        qn4 qn4Var = (qn4) objArr2[i9];
                                        i = i6;
                                        y82Var.a = i4 + iArr[i9];
                                        bg1 e = xi4Var.e();
                                        if (e != null) {
                                            e.k(qn4Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                        }
                    }
                    y82Var.a = i4;
                    Object[] objArr3 = a.o;
                    int i10 = a.q;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((hh1) objArr3[i11]).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return nv0Var2;
        }
        d83 d83Var2 = new d83();
        sk skVar2 = mj4.a;
        y82 y82Var2 = (y82) skVar2.h();
        if (y82Var2 == null) {
            y82Var2 = new y82();
            skVar2.z(y82Var2);
        }
        int i12 = y82Var2.a;
        a = mj4.a();
        Object[] objArr4 = a.o;
        int i13 = a.q;
        for (int i14 = 0; i14 < i13; i14++) {
            ((hh1) objArr4[i14]).b();
        }
        try {
            y82Var2.a = i12 + 1;
            Object K = x92.K(new mv0(this, y82Var2, d83Var2, i12), zf1Var);
            y82Var2.a = i12;
            Object[] objArr5 = a.o;
            int i15 = a.q;
            for (int i16 = 0; i16 < i15; i16++) {
                ((hh1) objArr5[i16]).a();
            }
            Object obj = ej4.c;
            synchronized (obj) {
                try {
                    xi4 h = ej4.h();
                    Object obj2 = nv0Var2.f;
                    if (obj2 == nv0.h || (lj4Var = this.q) == null || !lj4Var.a(K, obj2)) {
                        nv0 nv0Var3 = this.r;
                        synchronized (obj) {
                            sn4 k = ej4.k(nv0Var3, this);
                            k.a(nv0Var3);
                            k.a = h.g();
                            nv0Var2 = (nv0) k;
                            nv0Var2.e = d83Var2;
                            nv0Var2.g = nv0Var2.d(this, h);
                            nv0Var2.f = K;
                        }
                        return nv0Var2;
                    }
                    nv0Var2.e = d83Var2;
                    nv0Var2.g = nv0Var2.d(this, h);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            y82 y82Var3 = (y82) mj4.a.h();
            if (y82Var3 == null || y82Var3.a != 0) {
                return nv0Var2;
            }
            ej4.h().m();
            synchronized (obj) {
                xi4 h2 = ej4.h();
                nv0Var2.c = h2.g();
                nv0Var2.d = h2.h();
                return nv0Var2;
            }
        } finally {
            Object[] objArr6 = a.o;
            int i17 = a.q;
            for (int i18 = 0; i18 < i17; i18++) {
                ((hh1) objArr6[i18]).a();
            }
        }
    }

    public final nv0 i() {
        xi4 h = ej4.h();
        return h((nv0) ej4.g(this.r, h), h, false, this.p);
    }

    public final String toString() {
        nv0 nv0Var = (nv0) ej4.f(this.r);
        return "DerivedState(value=" + (nv0Var.c(this, ej4.h()) ? String.valueOf(nv0Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
