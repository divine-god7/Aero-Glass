package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kc0 implements fy3, ec0 {
    public final q83 A;
    public q83 B;
    public boolean C;
    public ch4 D;
    public fo3 E;
    public kc0 F;
    public int G;
    public final m04 H;
    public final wz3 I;
    public final ih1 J;
    public byte K;
    public final fc0 o;
    public final h45 p;
    public final AtomicReference q = new AtomicReference(null);
    public final Object r = new Object();
    public final t83 s;
    public final ci4 t;
    public final q83 u;
    public final r83 v;
    public final r83 w;
    public final q83 x;
    public final s40 y;
    public final s40 z;

    public kc0(fc0 fc0Var, h45 h45Var) {
        this.o = fc0Var;
        this.p = h45Var;
        t83 t83Var = new t83(new r83());
        this.s = t83Var;
        ci4 ci4Var = new ci4();
        if (fc0Var.e()) {
            ci4Var.y = new s73();
        }
        if (fc0Var.g()) {
            ci4Var.d();
        }
        this.t = ci4Var;
        this.u = u42.m();
        this.v = new r83();
        this.w = new r83();
        this.x = u42.m();
        s40 s40Var = new s40();
        this.y = s40Var;
        s40 s40Var2 = new s40();
        this.z = s40Var2;
        this.A = u42.m();
        this.B = u42.m();
        m04 m04Var = new m04((Object) fc0Var, (byte) 7);
        this.H = m04Var;
        this.I = new wz3();
        ih1 ih1Var = new ih1(h45Var, fc0Var, ei4.a(ci4Var), t83Var, s40Var, s40Var2, m04Var, this);
        fc0Var.s(ih1Var);
        this.J = ih1Var;
    }

    public final void A(Object obj) {
        synchronized (this.r) {
            try {
                w(obj);
                Object g = this.x.g(obj);
                if (g != null) {
                    if (g instanceof r83) {
                        r83 r83Var = (r83) g;
                        Object[] objArr = r83Var.b;
                        long[] jArr = r83Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            w((ov0) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        w((ov0) g);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(pg1 pg1Var) {
        boolean l = l();
        t();
        fc0 fc0Var = this.o;
        if (!l) {
            fc0Var.a(this, pg1Var);
            return;
        }
        ih1 ih1Var = this.J;
        ih1Var.z = 0;
        ih1Var.y = true;
        fc0Var.a(this, pg1Var);
        if (ih1Var.F || ih1Var.z != 0) {
            cu3.a("Cannot disable reuse from root if it was caused by other groups");
        }
        ih1Var.z = -1;
        ih1Var.y = false;
    }

    @Override // defpackage.fy3
    public final ja2 a(ey3 ey3Var, Object obj) {
        kc0 kc0Var;
        int i = ey3Var.b;
        if ((i & 2) != 0) {
            ey3Var.b = i | 4;
        }
        dh1 dh1Var = ey3Var.c;
        if (dh1Var == null || !dh1Var.a()) {
            return ja2.o;
        }
        ci4 ci4Var = this.t;
        ci4Var.getClass();
        dh1 dh1Var2 = ey3Var.c;
        if (dh1Var2 != null && ci4Var.j(x92.k(dh1Var2))) {
            if (ey3Var.d == null) {
                return ja2.o;
            }
            ja2 v = v(ey3Var, dh1Var, obj);
            if (v != ja2.o) {
                this.H.i();
            }
            return v;
        }
        synchronized (this.r) {
            kc0Var = this.F;
        }
        if (kc0Var != null) {
            ih1 ih1Var = kc0Var.J;
            if (ih1Var.F && ih1Var.i0(ey3Var, obj)) {
                return ja2.r;
            }
        }
        return ja2.o;
    }

    @Override // defpackage.fy3
    public final void b() {
        this.C = true;
        this.H.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc0.c(java.lang.Object):void");
    }

    public final void d() {
        this.q.set(null);
        this.y.t.j0();
        this.z.t.j0();
        t83 t83Var = this.s;
        if (t83Var.o.g()) {
            return;
        }
        wz3 wz3Var = this.I;
        try {
            wz3Var.g(t83Var, this.J.C());
            wz3Var.b();
        } finally {
            wz3Var.a();
        }
    }

    public final void e(Object obj, boolean z) {
        Object g = this.u.g(obj);
        if (g == null) {
            return;
        }
        boolean z2 = g instanceof r83;
        ja2 ja2Var = ja2.o;
        r83 r83Var = this.v;
        r83 r83Var2 = this.w;
        q83 q83Var = this.A;
        if (!z2) {
            ey3 ey3Var = (ey3) g;
            if (u42.I(q83Var, obj, ey3Var) || ey3Var.b(obj) == ja2Var) {
                return;
            }
            if (ey3Var.g == null || z) {
                r83Var.a(ey3Var);
                return;
            } else {
                r83Var2.a(ey3Var);
                return;
            }
        }
        r83 r83Var3 = (r83) g;
        Object[] objArr = r83Var3.b;
        long[] jArr = r83Var3.a;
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
                    if ((255 & j) < 128) {
                        ey3 ey3Var2 = (ey3) objArr[(i << 3) + i3];
                        if (!u42.I(q83Var, obj, ey3Var2) && ey3Var2.b(obj) != ja2Var) {
                            if (ey3Var2.g == null || z) {
                                r83Var.a(ey3Var2);
                            } else {
                                r83Var2.a(ey3Var2);
                            }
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

    public final void f(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        int i;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean c2;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean z2;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c3;
        long j8;
        int i2;
        int i3;
        long[] jArr9;
        boolean z3 = set instanceof w64;
        q83 q83Var = this.x;
        Object obj = null;
        int i4 = 8;
        if (z3) {
            r83 r83Var = ((w64) set).o;
            Object[] objArr = r83Var.b;
            long[] jArr10 = r83Var.a;
            int length = jArr10.length - 2;
            if (length >= 0) {
                int i5 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr10[i5];
                    char c4 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i5 << 3) + i7];
                                c3 = c4;
                                if (obj2 instanceof ey3) {
                                    ((ey3) obj2).b(obj);
                                } else {
                                    e(obj2, z);
                                    Object g = q83Var.g(obj2);
                                    if (g != null) {
                                        if (g instanceof r83) {
                                            r83 r83Var2 = (r83) g;
                                            Object[] objArr2 = r83Var2.b;
                                            long[] jArr11 = r83Var2.a;
                                            int length2 = jArr11.length - 2;
                                            if (length2 >= 0) {
                                                int i8 = i4;
                                                i2 = length;
                                                int i9 = 0;
                                                while (true) {
                                                    long j10 = jArr11[i9];
                                                    j8 = j9;
                                                    long[] jArr12 = jArr11;
                                                    if ((((~j10) << c3) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                                        int i11 = 0;
                                                        while (i11 < i10) {
                                                            if ((j10 & 255) < 128) {
                                                                jArr9 = jArr10;
                                                                e((ov0) objArr2[(i9 << 3) + i11], z);
                                                            } else {
                                                                jArr9 = jArr10;
                                                            }
                                                            j10 >>= i8;
                                                            i11++;
                                                            jArr10 = jArr9;
                                                        }
                                                        jArr8 = jArr10;
                                                        if (i10 != i8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr10;
                                                    }
                                                    if (i9 == length2) {
                                                        break;
                                                    }
                                                    i9++;
                                                    jArr11 = jArr12;
                                                    j9 = j8;
                                                    jArr10 = jArr8;
                                                    i8 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr10;
                                            j8 = j9;
                                            i2 = length;
                                            e((ov0) g, z);
                                        }
                                        i3 = 8;
                                    }
                                }
                                jArr8 = jArr10;
                                j8 = j9;
                                i2 = length;
                                i3 = 8;
                            } else {
                                jArr8 = jArr10;
                                c3 = c4;
                                j8 = j9;
                                i2 = length;
                                i3 = i4;
                            }
                            j9 = j8 >> i3;
                            i7++;
                            length = i2;
                            i4 = i3;
                            c4 = c3;
                            jArr10 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr10;
                        c = c4;
                        int i12 = length;
                        if (i6 != i4) {
                            break;
                        } else {
                            length = i12;
                        }
                    } else {
                        jArr7 = jArr10;
                        c = 7;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr10 = jArr7;
                    obj = null;
                    i4 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof ey3) {
                    ((ey3) obj3).b(null);
                } else {
                    e(obj3, z);
                    Object g2 = q83Var.g(obj3);
                    if (g2 != null) {
                        if (g2 instanceof r83) {
                            r83 r83Var3 = (r83) g2;
                            Object[] objArr3 = r83Var3.b;
                            long[] jArr13 = r83Var3.a;
                            int length3 = jArr13.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j11 = jArr13[i];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                e((ov0) objArr3[(i << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                    }
                                    i = i != length3 ? i + 1 : 0;
                                }
                            }
                        } else {
                            e((ov0) g2, z);
                        }
                    }
                }
            }
        }
        q83 q83Var2 = this.u;
        r83 r83Var4 = this.v;
        if (z) {
            r83 r83Var5 = this.w;
            if (r83Var5.h()) {
                long[] jArr14 = q83Var2.a;
                int length4 = jArr14.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr14[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = q83Var2.b[i18];
                                    Object obj5 = q83Var2.c[i18];
                                    if (obj5 instanceof r83) {
                                        r83 r83Var6 = (r83) obj5;
                                        Object[] objArr4 = r83Var6.b;
                                        long[] jArr15 = r83Var6.a;
                                        int length5 = jArr15.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr15[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr16 = jArr15;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr14;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            ey3 ey3Var = (ey3) objArr5[i22];
                                                            if (r83Var5.c(ey3Var) || r83Var4.c(ey3Var)) {
                                                                r83Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr14;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr14 = jArr6;
                                                    }
                                                    jArr5 = jArr14;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr14;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr15 = jArr16;
                                                jArr14 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr14;
                                            j6 = j12;
                                        }
                                        z2 = r83Var6.g();
                                    } else {
                                        jArr5 = jArr14;
                                        j6 = j12;
                                        obj5.getClass();
                                        ey3 ey3Var2 = (ey3) obj5;
                                        z2 = r83Var5.c(ey3Var2) || r83Var4.c(ey3Var2);
                                    }
                                    if (z2) {
                                        q83Var2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr14;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr14 = jArr5;
                            }
                            jArr4 = jArr14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr14;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr14 = jArr4;
                    }
                }
                r83Var5.b();
                k();
                return;
            }
        }
        if (r83Var4.h()) {
            long[] jArr17 = q83Var2.a;
            int length6 = jArr17.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr17[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = q83Var2.b[i26];
                                Object obj7 = q83Var2.c[i26];
                                if (obj7 instanceof r83) {
                                    r83 r83Var7 = (r83) obj7;
                                    Object[] objArr6 = r83Var7.b;
                                    long[] jArr18 = r83Var7.a;
                                    int length7 = jArr18.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr18[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr19 = jArr18;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr17;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (r83Var4.c((ey3) objArr7[i30])) {
                                                            r83Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr17;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr17 = jArr3;
                                                }
                                                jArr2 = jArr17;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr17;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr18 = jArr19;
                                            jArr17 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr17;
                                        j4 = j14;
                                    }
                                    c2 = r83Var7.g();
                                } else {
                                    jArr2 = jArr17;
                                    j4 = j14;
                                    obj7.getClass();
                                    c2 = r83Var4.c((ey3) obj7);
                                }
                                if (c2) {
                                    q83Var2.l(i26);
                                }
                            } else {
                                jArr2 = jArr17;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr17 = jArr2;
                        }
                        jArr = jArr17;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr17;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr17 = jArr;
                }
            }
            k();
            r83Var4.b();
        }
    }

    public final void g() {
        synchronized (this.r) {
            try {
                h(this.y);
                r();
            } catch (Throwable th) {
                try {
                    if (!this.s.o.g()) {
                        wz3 wz3Var = this.I;
                        try {
                            wz3Var.g(this.s, this.J.C());
                            wz3Var.b();
                            wz3Var.a();
                        } catch (Throwable th2) {
                            wz3Var.a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    d();
                    throw th3;
                }
            }
        }
    }

    public final void h(s40 s40Var) {
        wz3 wz3Var;
        long[] jArr;
        int i;
        long[] jArr2;
        wz3 wz3Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean z;
        long j3;
        s40 s40Var2 = this.z;
        ih1 ih1Var = this.J;
        ic0 C = ih1Var.C();
        wz3 wz3Var3 = this.I;
        wz3Var3.g(this.s, C);
        try {
            if (s40Var.t.l0()) {
                try {
                    if (s40Var2.t.l0() && this.E == null) {
                        wz3Var3.b();
                    }
                    return;
                } finally {
                }
            }
            fo3 fo3Var = this.E;
            xo xoVar = fo3Var != null ? fo3Var.l : this.p;
            try {
                Trace.beginSection(xoVar.equals(fo3Var != null ? fo3Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    fo3 fo3Var2 = this.E;
                    wz3 wz3Var4 = fo3Var2 != null ? fo3Var2.k : wz3Var3;
                    ci4 ci4Var = this.t;
                    ic0 C2 = ih1Var.C();
                    fi4 i3 = ei4.a(ci4Var).i();
                    int i4 = 0;
                    try {
                        s40Var.O(xoVar, i3, wz3Var4, C2);
                        i3.e(true);
                        xoVar.g();
                        Trace.endSection();
                        wz3Var3.c();
                        wz3Var3.d();
                        if (this.C) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.C = false;
                                q83 q83Var = this.u;
                                long[] jArr3 = q83Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i5 = 0;
                                    while (true) {
                                        long j4 = jArr3[i5];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i6 = 8;
                                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                                            int i8 = i4;
                                            while (i8 < i7) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i9 = (i5 << 3) + i8;
                                                    j2 = j5;
                                                    Object obj = q83Var.b[i9];
                                                    Object obj2 = q83Var.c[i9];
                                                    if (obj2 instanceof r83) {
                                                        r83 r83Var = (r83) obj2;
                                                        Object[] objArr = r83Var.b;
                                                        long[] jArr4 = r83Var.a;
                                                        int i10 = i6;
                                                        int length2 = jArr4.length - 2;
                                                        i = i8;
                                                        jArr2 = jArr3;
                                                        wz3Var2 = wz3Var3;
                                                        if (length2 >= 0) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i11];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                                        for (int i13 = 0; i13 < i12; i13++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i14 = (i11 << 3) + i13;
                                                                                if (!((ey3) objArr[i14]).a()) {
                                                                                    r83Var.m(i14);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i10;
                                                                        }
                                                                        if (i12 != i10) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i11 == length2) {
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                    jArr4 = jArr5;
                                                                    j4 = j;
                                                                    i10 = 8;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        z = r83Var.g();
                                                    } else {
                                                        i = i8;
                                                        jArr2 = jArr3;
                                                        wz3Var2 = wz3Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        z = !((ey3) obj2).a();
                                                    }
                                                    if (z) {
                                                        q83Var.l(i9);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i8;
                                                    jArr2 = jArr3;
                                                    wz3Var2 = wz3Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i6;
                                                }
                                                j4 = j >> i2;
                                                i8 = i + 1;
                                                i6 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                wz3Var3 = wz3Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            wz3Var = wz3Var3;
                                            if (i7 != i6) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            wz3Var = wz3Var3;
                                        }
                                        if (i5 == length) {
                                            break;
                                        }
                                        i5++;
                                        wz3Var3 = wz3Var;
                                        jArr3 = jArr;
                                        i4 = 0;
                                    }
                                } else {
                                    wz3Var = wz3Var3;
                                }
                                k();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            wz3Var = wz3Var3;
                        }
                        try {
                            if (s40Var2.t.l0() && this.E == null) {
                                wz3Var.b();
                            }
                        } finally {
                            wz3Var.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            i3.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                try {
                    if (s40Var2.t.l0() && this.E == null) {
                        wz3Var3.b();
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final void i() {
        synchronized (this.r) {
            try {
                s40 s40Var = this.z;
                s40Var.getClass();
                if (!s40Var.t.l0()) {
                    h(this.z);
                }
            } catch (Throwable th) {
                try {
                    if (!this.s.o.g()) {
                        wz3 wz3Var = this.I;
                        try {
                            wz3Var.g(this.s, this.J.C());
                            wz3Var.b();
                            wz3Var.a();
                        } catch (Throwable th2) {
                            wz3Var.a();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void j() {
        wz3 wz3Var;
        synchronized (this.r) {
            try {
                this.J.v = null;
                if (!this.s.o.g()) {
                    wz3Var = this.I;
                    try {
                        wz3Var.g(this.s, this.J.C());
                        wz3Var.b();
                        wz3Var.a();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.s.o.g()) {
                        wz3Var = this.I;
                        try {
                            wz3Var.g(this.s, this.J.C());
                            wz3Var.b();
                            wz3Var.a();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    d();
                    throw th2;
                }
            }
        }
    }

    public final void k() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean z;
        int i4;
        int i5;
        q83 q83Var = this.x;
        long[] jArr3 = q83Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = q83Var.b[i10];
                            Object obj2 = q83Var.c[i10];
                            c2 = c3;
                            boolean z2 = obj2 instanceof r83;
                            j5 = j8;
                            q83 q83Var2 = this.u;
                            if (z2) {
                                r83 r83Var = (r83) obj2;
                                Object[] objArr = r83Var.b;
                                long[] jArr4 = r83Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!q83Var2.c((ov0) objArr[i15])) {
                                                        r83Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                z = r83Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                z = !q83Var2.c((ov0) obj2);
                            }
                            if (z) {
                                q83Var.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        r83 r83Var2 = this.w;
        if (!r83Var2.h()) {
            return;
        }
        Object[] objArr2 = r83Var2.b;
        long[] jArr5 = r83Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((ey3) objArr2[i20]).g == null) {
                            r83Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean l() {
        boolean z;
        synchronized (this.r) {
            z = true;
            if (this.K != 1) {
                z = false;
            }
            if (z) {
                this.K = (byte) 0;
            }
        }
        return z;
    }

    public final void m(pg1 pg1Var) {
        try {
            synchronized (this.r) {
                q();
                q83 q83Var = this.B;
                this.B = u42.m();
                try {
                    ih1 ih1Var = this.J;
                    ch4 ch4Var = this.D;
                    if (!ih1Var.e.t.l0()) {
                        cc0.a("Expected applyChanges() to have been called");
                    }
                    ih1Var.P = ch4Var;
                    try {
                        ih1Var.o(q83Var, pg1Var);
                    } finally {
                        ih1Var.P = null;
                    }
                } catch (Throwable th) {
                    this.B = q83Var;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.s.o.g()) {
                    wz3 wz3Var = this.I;
                    try {
                        wz3Var.g(this.s, this.J.C());
                        wz3Var.b();
                        wz3Var.a();
                    } catch (Throwable th3) {
                        wz3Var.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                d();
                throw th4;
            }
        }
    }

    public final fo3 n(boolean z, pg1 pg1Var) {
        if (this.E != null) {
            cu3.b("A pausable composition is in progress");
        }
        fo3 fo3Var = new fo3(this, this.o, this.J, this.s, pg1Var, z, this.p, this.r);
        this.E = fo3Var;
        return fo3Var;
    }

    public final void o() {
        wz3 wz3Var;
        synchronized (this.r) {
            try {
                if (this.E != null) {
                    cu3.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.t.p == 0;
                try {
                    try {
                        if (z) {
                            if (!this.s.o.g()) {
                            }
                            this.u.a();
                            this.x.a();
                            this.B.a();
                            this.y.t.j0();
                            this.z.t.j0();
                            ih1 ih1Var = this.J;
                            ih1Var.E.clear();
                            ih1Var.s.clear();
                            ih1Var.e.t.j0();
                            ih1Var.v = null;
                            this.K = (byte) 1;
                        }
                        wz3Var.g(this.s, this.J.C());
                        if (!z) {
                            ci4 ci4Var = this.t;
                            wz3 wz3Var2 = this.I;
                            fi4 i = ci4Var.i();
                            try {
                                i.m(i.t, new c00((Object) wz3Var2, (Object) i, (byte) 2));
                                i.e(true);
                                this.p.g();
                                wz3Var.c();
                            } catch (Throwable th) {
                                i.e(false);
                                throw th;
                            }
                        }
                        wz3Var.b();
                        wz3Var.a();
                        this.u.a();
                        this.x.a();
                        this.B.a();
                        this.y.t.j0();
                        this.z.t.j0();
                        ih1 ih1Var2 = this.J;
                        ih1Var2.E.clear();
                        ih1Var2.s.clear();
                        ih1Var2.e.t.j0();
                        ih1Var2.v = null;
                        this.K = (byte) 1;
                    } catch (Throwable th2) {
                        wz3Var.a();
                        throw th2;
                    }
                    wz3Var = this.I;
                } finally {
                    Trace.endSection();
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void p() {
        synchronized (this.r) {
            try {
                if (this.J.F) {
                    cu3.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.K != 3) {
                    this.K = (byte) 3;
                    s40 s40Var = this.J.L;
                    if (s40Var != null) {
                        h(s40Var);
                    }
                    boolean z = this.t.p == 0;
                    if (!z || !this.s.o.g()) {
                        wz3 wz3Var = this.I;
                        try {
                            wz3Var.g(this.s, this.J.C());
                            if (!z) {
                                ci4 ci4Var = this.t;
                                wz3 wz3Var2 = this.I;
                                fi4 i = ci4Var.i();
                                try {
                                    i.m(i.t, new y(wz3Var2, (byte) 4));
                                    i.I();
                                    i.e(true);
                                    this.p.a();
                                    this.p.g();
                                    wz3Var.c();
                                } catch (Throwable th) {
                                    i.e(false);
                                    throw th;
                                }
                            }
                            wz3Var.b();
                            wz3Var.a();
                        } catch (Throwable th2) {
                            wz3Var.a();
                            throw th2;
                        }
                    }
                    this.A.a();
                    ih1 ih1Var = this.J;
                    ih1Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        ih1Var.b.x(ih1Var);
                        ih1Var.E.clear();
                        ih1Var.s.clear();
                        ih1Var.e.t.j0();
                        ih1Var.v = null;
                        ih1Var.a.a();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.o.y(this);
    }

    public final void q() {
        Object obj = kp0.b;
        AtomicReference atomicReference = this.q;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                cc0.b("pending composition has not been applied");
                kp.o();
                return;
            }
            if (andSet instanceof Set) {
                f((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                cc0.b("corrupt pendingModifications drain: " + atomicReference);
                kp.o();
                return;
            }
            for (Set set : (Set[]) andSet) {
                f(set, true);
            }
        }
    }

    public final void r() {
        AtomicReference atomicReference = this.q;
        Object andSet = atomicReference.getAndSet(null);
        if (x92.j(andSet, kp0.b)) {
            return;
        }
        if (andSet instanceof Set) {
            f((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                f(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.E == null) {
                cc0.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            cc0.b("corrupt pendingModifications drain: " + atomicReference);
            kp.o();
        }
    }

    public final void s() {
        x31 x31Var = x31.o;
        AtomicReference atomicReference = this.q;
        Object andSet = atomicReference.getAndSet(x31Var);
        if (x92.j(andSet, kp0.b) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            f((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            cc0.b("corrupt pendingModifications drain: " + atomicReference);
            kp.o();
            return;
        }
        for (Set set : (Set[]) andSet) {
            f(set, false);
        }
    }

    public final void t() {
        byte b = this.K;
        if (b != 0) {
            cu3.b(b != 1 ? b != 2 ? b != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.E == null) {
            return;
        }
        cu3.b("A pausable composition is in progress");
    }

    public final void u(ArrayList arrayList) {
        t83 t83Var = this.s;
        ih1 ih1Var = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((k63) ((dm3) arrayList.get(i)).o).b().equals(this)) {
                cc0.a("Check failed");
                break;
            }
        }
        try {
            ih1Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    ih1Var.F(arrayList);
                    ih1Var.i();
                } catch (Throwable th) {
                    ih1Var.a();
                    throw th;
                }
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            try {
                if (!t83Var.o.g()) {
                    wz3 wz3Var = this.I;
                    try {
                        wz3Var.g(t83Var, ih1Var.C());
                        wz3Var.b();
                        wz3Var.a();
                    } catch (Throwable th3) {
                        wz3Var.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                d();
                throw th4;
            }
        }
    }

    public final ja2 v(ey3 ey3Var, dh1 dh1Var, Object obj) {
        kc0 kc0Var;
        synchronized (this.r) {
            try {
                kc0 kc0Var2 = this.F;
                if (kc0Var2 != null) {
                    ci4 ci4Var = this.t;
                    int i = this.G;
                    if (ci4Var.u) {
                        cc0.a("Writer is active");
                    }
                    if (i < 0 || i >= ci4Var.p) {
                        cc0.a("Invalid group index");
                    }
                    dh1 k = x92.k(dh1Var);
                    if (ci4Var.j(k)) {
                        int i2 = ci4Var.o[(i * 5) + 3] + i;
                        int i3 = k.a;
                        kc0Var = (i <= i3 && i3 < i2) ? kc0Var2 : null;
                    }
                    kc0Var2 = null;
                }
                if (kc0Var == null) {
                    ih1 ih1Var = this.J;
                    if (ih1Var.F && ih1Var.i0(ey3Var, obj)) {
                        return ja2.r;
                    }
                    if (obj == null) {
                        this.B.m(ey3Var, g70.I);
                    } else {
                        boolean z = obj instanceof ov0;
                        q83 q83Var = this.B;
                        if (z) {
                            Object g = q83Var.g(ey3Var);
                            if (g != null) {
                                if (g instanceof r83) {
                                    r83 r83Var = (r83) g;
                                    Object[] objArr = r83Var.b;
                                    long[] jArr = r83Var.a;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        int i4 = 0;
                                        loop0: while (true) {
                                            long j = jArr[i4];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                                for (int i6 = 0; i6 < i5; i6++) {
                                                    if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == g70.I) {
                                                        break loop0;
                                                    }
                                                    j >>= 8;
                                                }
                                                if (i5 != 8) {
                                                    break;
                                                }
                                            }
                                            if (i4 == length) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                } else if (g == g70.I) {
                                }
                            }
                            u42.f(this.B, ey3Var, obj);
                        } else {
                            q83Var.m(ey3Var, g70.I);
                        }
                    }
                }
                if (kc0Var != null) {
                    return kc0Var.v(ey3Var, dh1Var, obj);
                }
                this.o.n(this);
                return this.J.F ? ja2.q : ja2.p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(Object obj) {
        Object g = this.u.g(obj);
        if (g == null) {
            return;
        }
        boolean z = g instanceof r83;
        ja2 ja2Var = ja2.r;
        q83 q83Var = this.A;
        if (!z) {
            ey3 ey3Var = (ey3) g;
            if (ey3Var.b(obj) != ja2Var || (obj instanceof ov0)) {
                return;
            }
            u42.f(q83Var, obj, ey3Var);
            return;
        }
        r83 r83Var = (r83) g;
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
                    if ((255 & j) < 128) {
                        ey3 ey3Var2 = (ey3) objArr[(i << 3) + i3];
                        if (ey3Var2.b(obj) == ja2Var && !(obj instanceof ov0)) {
                            u42.f(q83Var, obj, ey3Var2);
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

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x(java.util.Set r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof defpackage.w64
            q83 r3 = r0.x
            q83 r0 = r0.u
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L5e
            w64 r1 = (defpackage.w64) r1
            r83 r1 = r1.o
            java.lang.Object[] r2 = r1.b
            long[] r1 = r1.a
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L7b
            r7 = r4
        L1c:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L36:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r2[r13]
            boolean r14 = r0.c(r13)
            if (r14 != 0) goto L52
            boolean r13 = r3.c(r13)
            if (r13 == 0) goto L53
        L52:
            return r5
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L36
        L57:
            if (r10 != r11) goto L7b
        L59:
            if (r7 == r6) goto L7b
            int r7 = r7 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r6 = r0.c(r2)
            if (r6 != 0) goto L7a
            boolean r2 = r3.c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r5
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc0.x(java.util.Set):boolean");
    }

    public final boolean y() {
        synchronized (this.r) {
            fo3 fo3Var = this.E;
            boolean z = false;
            if (fo3Var != null && (fo3Var.h.get() != ho3.s || fo3Var.i != ho4.a())) {
                yk2.r(fo3Var.h);
                fo3Var.l.o.a(9);
                return false;
            }
            q();
            try {
                q83 q83Var = this.B;
                this.B = u42.m();
                try {
                    ih1 ih1Var = this.J;
                    ch4 ch4Var = this.D;
                    ei3 ei3Var = ih1Var.e.t;
                    if (!ei3Var.l0()) {
                        cc0.a("Expected applyChanges() to have been called");
                    }
                    if (q83Var.e > 0 || !ih1Var.s.isEmpty()) {
                        ih1Var.P = ch4Var;
                        try {
                            ih1Var.o(q83Var, null);
                            ih1Var.P = null;
                            z = !ei3Var.l0();
                        } catch (Throwable th) {
                            ih1Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        r();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.B = q83Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.s.o.g()) {
                        wz3 wz3Var = this.I;
                        try {
                            wz3Var.g(this.s, this.J.C());
                            wz3Var.b();
                            wz3Var.a();
                        } catch (Throwable th4) {
                            wz3Var.a();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    d();
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object[]] */
    public final void z(w64 w64Var) {
        w64 w64Var2;
        while (true) {
            Object obj = this.q.get();
            if (obj == null || obj.equals(kp0.b)) {
                w64Var2 = w64Var;
            } else if (obj instanceof Set) {
                w64Var2 = new Set[]{obj, w64Var};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.q).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = w64Var;
                w64Var2 = copyOf;
            }
            AtomicReference atomicReference = this.q;
            while (!atomicReference.compareAndSet(obj, w64Var2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.r) {
                    r();
                }
                return;
            }
            return;
        }
    }
}
