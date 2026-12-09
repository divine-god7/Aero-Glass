package defpackage;

import android.os.Trace;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xk3 {
    public final m04 a;
    public final s73 b;
    public final t73 c;
    public final q73 d;
    public final s73 e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public int m;
    public final eo2 n;
    public final sk o;

    public xk3(m04 m04Var, eo2 eo2Var, vn2 vn2Var) {
        this.a = m04Var;
        s73 s73Var = s82.a;
        this.b = new s73();
        this.c = new t73();
        int i = n82.a;
        this.d = new q73();
        this.e = new s73();
        this.g = -1;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MIN_VALUE;
        this.n = eo2Var;
        sk skVar = new sk();
        skVar.o = vn2Var;
        this.o = skVar;
    }

    public final int a(sk skVar, int i, boolean z) {
        List list;
        List list2;
        s73 s73Var = this.e;
        if (s73Var.a(i)) {
            Object b = s73Var.b(i);
            b.getClass();
            return ((p20) b).b;
        }
        s73 s73Var2 = this.b;
        int i2 = 0;
        if (s73Var2.a(i)) {
            if (!z || (list2 = (List) s73Var2.b(i)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i2 < size) {
                ((do2) list2.get(i2)).a();
                i2++;
            }
            return -1;
        }
        o20 o20Var = new o20(this, skVar, (byte) 0);
        long j = skVar.q().u;
        eo2 eo2Var = (eo2) skVar.q;
        if (eo2Var == null) {
            x92.g0("state");
            throw null;
        }
        s73Var2.i(i, w70.Q(eo2Var.a(i, j, true, new v4(o20Var, skVar, (byte) 10))));
        if (!z || (list = (List) s73Var2.b(i)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i2 < size2) {
            ((do2) list.get(i2)).a();
            i2++;
        }
        return -1;
    }

    public final boolean b() {
        return (this.h == Integer.MAX_VALUE || this.i == Integer.MIN_VALUE) ? false : true;
    }

    public final void c(sk skVar, int i, int i2) {
        int i3;
        int i4;
        s73 s73Var = this.e;
        p20 p20Var = (p20) s73Var.b(i);
        c53 c53Var = p20.c;
        if (p20Var != null) {
            p20Var.b = i2;
            p20Var.a = c53Var;
        } else {
            p20Var = new p20();
            p20Var.a = c53Var;
            p20Var.b = i2;
        }
        s73Var.i(i, p20Var);
        if (i > this.i) {
            this.i = i;
            this.k -= i2;
        } else if (i < this.h) {
            this.h = i;
            this.j -= i2;
        }
        if (Math.signum(this.f) <= 0.0f) {
            if (this.k > 0) {
                i3 = this.i + 1;
                i4 = i3;
            }
            i4 = -1;
        } else {
            if (Math.signum(this.f) > 0.0f && this.j > 0) {
                i3 = this.h - 1;
                i4 = i3;
            }
            i4 = -1;
        }
        if (i4 > 0 && i4 != -1 && i4 < this.m) {
            o20 o20Var = new o20(this, skVar, (byte) 1);
            long j = skVar.q().u;
            eo2 eo2Var = (eo2) skVar.q;
            if (eo2Var == null) {
                x92.g0("state");
                throw null;
            }
            this.b.i(i4, w70.Q(eo2Var.a(i4, j, true, new v4(o20Var, skVar, (byte) 10))));
        }
        h();
    }

    public final void d(sk skVar, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        int i6;
        int i7;
        boolean z2 = Math.signum(f) == Math.signum(this.f);
        if (!z) {
            if (!z2 || this.l) {
                this.j = i3 - i5;
                this.h = i;
            } else {
                int W = b33.W(Math.abs(f)) + this.j;
                int i8 = i3 - i5;
                if (W > i8) {
                    W = i8;
                }
                this.j = W;
            }
            while (this.j > 0 && (i6 = this.h) > 0) {
                int a = a(skVar, this.h - 1, i6 + (-1) == i + (-1) && f != 0.0f && Math.abs(f) >= ((float) i5));
                if (a == -1) {
                    return;
                }
                this.h--;
                this.j -= a;
            }
            return;
        }
        if (!z2 || this.l) {
            this.k = i3 - i4;
            this.i = i2;
        } else {
            int W2 = b33.W(Math.abs(f)) + this.k;
            int i9 = i3 - i4;
            if (W2 > i9) {
                W2 = i9;
            }
            this.k = W2;
        }
        while (this.k > 0 && (i7 = this.i) != -1 && i7 < this.m - 1) {
            int a2 = a(skVar, this.i + 1, i7 + 1 == i2 + 1 && f != 0.0f && Math.abs(f) >= ((float) i4));
            if (a2 == -1) {
                return;
            }
            this.i++;
            this.k -= a2;
        }
    }

    public final void e(float f, il3 il3Var) {
        xk3 xk3Var;
        boolean z;
        int i;
        int i2;
        int i3;
        sk skVar = this.o;
        skVar.p = il3Var;
        skVar.q = this.n;
        float f2 = -f;
        h();
        if (skVar.m()) {
            ux5.v(skVar.q());
            skVar.q();
            this.m = skVar.u();
            int l = skVar.l();
            int o = skVar.o();
            int u = skVar.u();
            int s = skVar.s();
            int r = skVar.r();
            s73 s73Var = this.e;
            if (f2 <= 0.0f) {
                this.j = 0 - s;
                this.h = l;
                while (this.j > 0 && (i3 = this.h) > 0 && s73Var.a(i3 - 1)) {
                    Object b = s73Var.b(this.h - 1);
                    b.getClass();
                    this.h--;
                    this.j -= ((p20) b).b;
                }
                f(0, this.h - 1);
            } else {
                this.k = 0 - r;
                this.i = o;
                while (this.k > 0 && (i2 = this.i) < u - 1 && s73Var.a(i2 + 1)) {
                    Object b2 = s73Var.b(this.i + 1);
                    b2.getClass();
                    int i4 = ((p20) b2).b;
                    this.i++;
                    this.k -= i4;
                }
                f(this.i + 1, u - 1);
            }
        }
        if (skVar.m()) {
            ux5.v(skVar.q());
            if (skVar.q().t != null) {
                i = ((tl3) this.a.p).o;
                z = false;
            } else {
                z = false;
                i = 0;
            }
            xk3Var = this;
            xk3Var.d(skVar, skVar.l(), skVar.o(), i, skVar.r(), skVar.s(), f2, f2 <= 0.0f ? true : z);
        } else {
            xk3Var = this;
        }
        xk3Var.f = f2;
        xk3Var.h();
    }

    public final void f(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        int i3;
        char c3;
        int i4;
        t73 t73Var = this.c;
        t73Var.b();
        s73 s73Var = this.b;
        int[] iArr3 = s73Var.b;
        long[] jArr3 = s73Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr3[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr3[(i5 << 3) + i7]) && i4 <= i2) {
                            t73Var.a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                } else {
                    i5++;
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        q73 q73Var = this.d;
        int[] iArr4 = q73Var.b;
        long[] jArr4 = q73Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr4[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr4[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                t73Var.a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        s73 s73Var2 = this.e;
        int[] iArr5 = s73Var2.b;
        long[] jArr5 = s73Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr5[i12];
                if ((((~j6) << c2) & j6 & j3) != j3) {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr5[(i12 << 3) + i14]) && i3 <= i2) {
                            t73Var.a(i3);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                }
                if (i12 == length3) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        int[] iArr6 = t73Var.b;
        long[] jArr6 = t73Var.a;
        int length4 = jArr6.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr6[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr6[(i15 << 3) + i17];
                        List list = (List) s73Var.g(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((do2) list.get(i19)).cancel();
                            }
                        }
                        int c4 = q73Var.c(i18);
                        if (c4 >= 0) {
                            q73Var.e--;
                            long[] jArr7 = q73Var.a;
                            int i20 = q73Var.d;
                            int i21 = c4 >> 3;
                            int i22 = (c4 & 7) << 3;
                            iArr2 = iArr6;
                            jArr2 = jArr6;
                            long j8 = (jArr7[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr7[i21] = j8;
                            jArr7[(((c4 - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        } else {
                            iArr2 = iArr6;
                            jArr2 = jArr6;
                        }
                        s73Var2.g(i18);
                    } else {
                        iArr2 = iArr6;
                        jArr2 = jArr6;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr6 = iArr2;
                    jArr6 = jArr2;
                }
                iArr = iArr6;
                jArr = jArr6;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr6;
                jArr = jArr6;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr6 = iArr;
            jArr6 = jArr;
        }
    }

    public final void g() {
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MIN_VALUE;
        this.j = 0;
        this.k = 0;
        this.l = false;
        this.d.a();
        this.e.c();
        s73 s73Var = this.b;
        long[] jArr = s73Var.a;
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
                        int i4 = (i << 3) + i3;
                        int i5 = s73Var.b[i4];
                        List list = (List) s73Var.c[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((do2) list.get(i6)).cancel();
                        }
                        s73Var.h(i4);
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

    public final void h() {
        Trace.setCounter("prefetchWindowStartExtraSpace", this.j);
        Trace.setCounter("prefetchWindowEndExtraSpace", this.k);
        Trace.setCounter("prefetchWindowStartIndex", this.h);
        Trace.setCounter("prefetchWindowEndIndex", this.i);
    }
}
