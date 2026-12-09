package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qv1 {
    public final ok2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final h83 f = new h83();
    public final hb3 g = new hb3();
    public final y73 h = new y73(10);

    public qv1(ok2 ok2Var) {
        this.a = ok2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    public final void a(long j, List list, boolean z) {
        y73 y73Var;
        long[] jArr;
        long[] jArr2;
        int i;
        ta3 ta3Var;
        ta3 ta3Var2;
        int size = list.size();
        hb3 hb3Var = this.g;
        hb3 hb3Var2 = hb3Var;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            y73Var = this.h;
            if (i2 >= size) {
                break;
            }
            f53 f53Var = (f53) list.get(i2);
            if (f53Var.B) {
                f53Var.A = new ti1(this, f53Var, (byte) 11);
                if (z2) {
                    z83 z83Var = hb3Var2.a;
                    ?? r14 = z83Var.o;
                    int i3 = z83Var.q;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            ta3Var2 = 0;
                            break;
                        }
                        ta3Var2 = r14[i4];
                        if (((ta3) ta3Var2).c.equals(f53Var)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    ta3Var = ta3Var2;
                    if (ta3Var != null) {
                        ta3Var.i = true;
                        ta3Var.d.a(j);
                        if (z) {
                            Object d = y73Var.d(j);
                            if (d == null) {
                                d = new h83();
                                y73Var.g(j, d);
                            }
                            ((h83) d).a(ta3Var);
                        }
                        hb3Var2 = ta3Var;
                    } else {
                        z2 = false;
                    }
                }
                ta3Var = new ta3(f53Var);
                ta3Var.d.a(j);
                if (z) {
                    Object d2 = y73Var.d(j);
                    if (d2 == null) {
                        d2 = new h83();
                        y73Var.g(j, d2);
                    }
                    ((h83) d2).a(ta3Var);
                }
                hb3Var2.a.b(ta3Var);
                hb3Var2 = ta3Var;
            }
            i2++;
        }
        if (z) {
            long[] jArr3 = y73Var.b;
            Object[] objArr = y73Var.c;
            long[] jArr4 = y73Var.a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j2 = jArr4[i5];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j2) < 128) {
                                int i9 = (i5 << 3) + i8;
                                long j3 = jArr3[i9];
                                h83 h83Var = (h83) objArr[i9];
                                z83 z83Var2 = hb3Var.a;
                                i = i6;
                                Object[] objArr2 = z83Var2.o;
                                int i10 = z83Var2.q;
                                jArr2 = jArr3;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    ((ta3) objArr2[i11]).f(j3, h83Var);
                                }
                            } else {
                                jArr2 = jArr3;
                                i = i6;
                            }
                            j2 >>= i;
                            i8++;
                            i6 = i;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr3 = jArr;
                }
            }
        }
        y73Var.a();
    }

    public final boolean b(h77 h77Var, boolean z) {
        hb3 hb3Var = this.g;
        z83 z83Var = hb3Var.a;
        if (!hb3Var.a(h77Var.b(), this.a, h77Var, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((ta3) objArr[i2]).e(h77Var, z) || z3;
        }
        Object[] objArr2 = z83Var.o;
        int i3 = z83Var.q;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((ta3) objArr2[i4]).d(h77Var) || z4;
        }
        hb3Var.b(h77Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            h83 h83Var = this.f;
            int i5 = h83Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((f53) h83Var.g(i6));
            }
            h83Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            hb3Var.a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        hb3 hb3Var = this.g;
        z83 z83Var = hb3Var.a;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((ta3) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            hb3Var.a.g();
        }
    }

    public final void d(f53 f53Var) {
        if (this.b) {
            this.e = true;
            this.f.a(f53Var);
            return;
        }
        hb3 hb3Var = this.g;
        h83 h83Var = hb3Var.b;
        h83Var.d();
        h83Var.a(hb3Var);
        while (h83Var.j()) {
            hb3 hb3Var2 = (hb3) h83Var.l(h83Var.b - 1);
            int i = 0;
            while (true) {
                z83 z83Var = hb3Var2.a;
                if (i < z83Var.q) {
                    ta3 ta3Var = (ta3) z83Var.o[i];
                    if (ta3Var.c.equals(f53Var)) {
                        hb3Var2.a.j(ta3Var);
                        ta3Var.c();
                    } else {
                        h83Var.a(ta3Var);
                        i++;
                    }
                }
            }
        }
    }
}
