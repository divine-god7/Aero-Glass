package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r25 {
    public static final r25 e = new r25(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final za6 c;
    public Object[] d;

    public r25(int i, int i2, Object[] objArr, za6 za6Var) {
        this.a = i;
        this.b = i2;
        this.c = za6Var;
        this.d = objArr;
    }

    public static r25 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, za6 za6Var) {
        if (i3 > 30) {
            return new r25(0, 0, new Object[]{obj, obj2, obj3, obj4}, za6Var);
        }
        int b = jm4.b(i, i3);
        int b2 = jm4.b(i2, i3);
        if (b != b2) {
            return new r25((1 << b) | (1 << b2), 0, b < b2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, za6Var);
        }
        return new r25(0, 1 << b, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, za6Var)}, za6Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, za6 za6Var) {
        Object obj3 = this.d[i];
        r25 j = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, za6Var);
        int t = t(i2);
        int i5 = t + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        aq.p0(0, i, 6, objArr, objArr2);
        aq.m0(i, i + 2, i5, objArr, objArr2);
        objArr2[t - 1] = j;
        aq.m0(t, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int bitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += s(i).b();
        }
        return bitCount;
    }

    public final boolean c(Object obj) {
        u82 b0 = b33.b0(b33.g0(0, this.d.length));
        int i = b0.o;
        int i2 = b0.p;
        int i3 = b0.q;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!x92.j(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int b = 1 << jm4.b(i, i2);
        if (h(b)) {
            return x92.j(obj, this.d[f(b)]);
        }
        if (!i(b)) {
            return false;
        }
        r25 s = s(t(b));
        return i2 == 30 ? s.c(obj) : s.d(i, i2 + 5, obj);
    }

    public final boolean e(r25 r25Var) {
        if (this == r25Var) {
            return true;
        }
        if (this.b == r25Var.b && this.a == r25Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == r25Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int b = 1 << jm4.b(i, i2);
        if (h(b)) {
            int f = f(b);
            if (x92.j(obj, this.d[f])) {
                return x(f);
            }
            return null;
        }
        if (!i(b)) {
            return null;
        }
        r25 s = s(t(b));
        if (i2 != 30) {
            return s.g(i, i2 + 5, obj);
        }
        u82 b0 = b33.b0(b33.g0(0, s.d.length));
        int i3 = b0.o;
        int i4 = b0.p;
        int i5 = b0.q;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!x92.j(obj, s.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return s.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final r25 k(int i, zo3 zo3Var) {
        zo3Var.g(zo3Var.t - 1);
        zo3Var.r = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != zo3Var.p) {
            return new r25(0, 0, jm4.e(i, objArr), zo3Var.p);
        }
        this.d = jm4.e(i, objArr);
        return this;
    }

    public final r25 l(int i, Object obj, Object obj2, int i2, zo3 zo3Var) {
        zo3 zo3Var2;
        r25 l;
        int b = 1 << jm4.b(i, i2);
        boolean h = h(b);
        za6 za6Var = this.c;
        if (h) {
            int f = f(b);
            if (!x92.j(obj, this.d[f])) {
                zo3Var.g(zo3Var.t + 1);
                za6 za6Var2 = zo3Var.p;
                if (za6Var != za6Var2) {
                    return new r25(this.a ^ b, this.b | b, a(f, b, i, obj, obj2, i2, za6Var2), za6Var2);
                }
                this.d = a(f, b, i, obj, obj2, i2, za6Var2);
                this.a ^= b;
                this.b |= b;
                return this;
            }
            zo3Var.r = x(f);
            if (x(f) == obj2) {
                return this;
            }
            if (za6Var == zo3Var.p) {
                this.d[f + 1] = obj2;
                return this;
            }
            zo3Var.s++;
            Object[] objArr = this.d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            copyOf[f + 1] = obj2;
            return new r25(this.a, this.b, copyOf, zo3Var.p);
        }
        if (!i(b)) {
            zo3Var.g(zo3Var.t + 1);
            za6 za6Var3 = zo3Var.p;
            int f2 = f(b);
            Object[] objArr2 = this.d;
            if (za6Var != za6Var3) {
                return new r25(this.a | b, this.b, jm4.c(objArr2, f2, obj, obj2), za6Var3);
            }
            this.d = jm4.c(objArr2, f2, obj, obj2);
            this.a |= b;
            return this;
        }
        int t = t(b);
        r25 s = s(t);
        if (i2 == 30) {
            u82 b0 = b33.b0(b33.g0(0, s.d.length));
            int i3 = b0.o;
            int i4 = b0.p;
            int i5 = b0.q;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!x92.j(obj, s.d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                zo3Var.r = s.x(i3);
                if (s.c == zo3Var.p) {
                    s.d[i3 + 1] = obj2;
                    l = s;
                } else {
                    zo3Var.s++;
                    Object[] objArr3 = s.d;
                    Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    copyOf2[i3 + 1] = obj2;
                    l = new r25(0, 0, copyOf2, zo3Var.p);
                }
                zo3Var2 = zo3Var;
            }
            zo3Var.g(zo3Var.t + 1);
            l = new r25(0, 0, jm4.c(s.d, 0, obj, obj2), zo3Var.p);
            zo3Var2 = zo3Var;
        } else {
            zo3Var2 = zo3Var;
            l = s.l(i, obj, obj2, i2 + 5, zo3Var2);
        }
        return s == l ? this : r(t, l, zo3Var2.p);
    }

    public final r25 m(r25 r25Var, int i, zr0 zr0Var, zo3 zo3Var) {
        Object[] objArr;
        r25 j;
        if (this == r25Var) {
            zr0Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            za6 za6Var = zo3Var.p;
            Object[] objArr2 = this.d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + r25Var.d.length);
            int length = this.d.length;
            u82 b0 = b33.b0(b33.g0(0, r25Var.d.length));
            int i3 = b0.o;
            int i4 = b0.p;
            int i5 = b0.q;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (c(r25Var.d[i3])) {
                        zr0Var.a++;
                    } else {
                        Object[] objArr3 = r25Var.d;
                        copyOf[length] = objArr3[i3];
                        copyOf[length + 1] = objArr3[i3 + 1];
                        length += 2;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
            if (length != this.d.length) {
                if (length != r25Var.d.length) {
                    return length == copyOf.length ? new r25(0, 0, copyOf, za6Var) : new r25(0, 0, Arrays.copyOf(copyOf, length), za6Var);
                }
            }
            return this;
        }
        int i6 = this.b | r25Var.b;
        int i7 = this.a;
        int i8 = r25Var.a;
        int i9 = (i7 ^ i8) & (~i6);
        int i10 = i7 & i8;
        int i11 = i9;
        while (i10 != 0) {
            int lowestOneBit = Integer.lowestOneBit(i10);
            if (x92.j(this.d[f(lowestOneBit)], r25Var.d[r25Var.f(lowestOneBit)])) {
                i11 |= lowestOneBit;
            } else {
                i6 |= lowestOneBit;
            }
            i10 ^= lowestOneBit;
        }
        if ((i6 & i11) != 0) {
            cu3.b("Check failed.");
        }
        r25 r25Var2 = (x92.j(this.c, zo3Var.p) && this.a == i11 && this.b == i6) ? this : new r25(i11, i6, new Object[Integer.bitCount(i6) + (Integer.bitCount(i11) * 2)], null);
        int i12 = i6;
        int i13 = 0;
        while (i12 != 0) {
            int lowestOneBit2 = Integer.lowestOneBit(i12);
            Object[] objArr4 = r25Var2.d;
            int length2 = (objArr4.length - 1) - i13;
            if (i(lowestOneBit2)) {
                j = s(t(lowestOneBit2));
                if (r25Var.i(lowestOneBit2)) {
                    j = j.m(r25Var.s(r25Var.t(lowestOneBit2)), i + 5, zr0Var, zo3Var);
                    objArr = objArr4;
                } else if (r25Var.h(lowestOneBit2)) {
                    int f = r25Var.f(lowestOneBit2);
                    Object obj = r25Var.d[f];
                    Object x = r25Var.x(f);
                    int i14 = zo3Var.t;
                    objArr = objArr4;
                    j = j.l(obj != null ? obj.hashCode() : i2, obj, x, i + 5, zo3Var);
                    if (zo3Var.t == i14) {
                        zr0Var.a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (r25Var.i(lowestOneBit2)) {
                    r25 s = r25Var.s(r25Var.t(lowestOneBit2));
                    if (h(lowestOneBit2)) {
                        int f2 = f(lowestOneBit2);
                        Object obj2 = this.d[f2];
                        int i15 = i + 5;
                        if (s.d(obj2 != null ? obj2.hashCode() : 0, i15, obj2)) {
                            zr0Var.a++;
                        } else {
                            j = s.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(f2), i15, zo3Var);
                        }
                    }
                    j = s;
                } else {
                    int f3 = f(lowestOneBit2);
                    Object obj3 = this.d[f3];
                    Object x2 = x(f3);
                    int f4 = r25Var.f(lowestOneBit2);
                    Object obj4 = r25Var.d[f4];
                    j = j(obj3 != null ? obj3.hashCode() : 0, obj3, x2, obj4 != null ? obj4.hashCode() : 0, obj4, r25Var.x(f4), i + 5, zo3Var.p);
                }
            }
            objArr[length2] = j;
            i13++;
            i12 ^= lowestOneBit2;
            i2 = 0;
        }
        int i16 = 0;
        while (i11 != 0) {
            int lowestOneBit3 = Integer.lowestOneBit(i11);
            int i17 = i16 * 2;
            if (r25Var.h(lowestOneBit3)) {
                int f5 = r25Var.f(lowestOneBit3);
                Object[] objArr5 = r25Var2.d;
                objArr5[i17] = r25Var.d[f5];
                objArr5[i17 + 1] = r25Var.x(f5);
                if (h(lowestOneBit3)) {
                    zr0Var.a++;
                }
            } else {
                int f6 = f(lowestOneBit3);
                Object[] objArr6 = r25Var2.d;
                objArr6[i17] = this.d[f6];
                objArr6[i17 + 1] = x(f6);
            }
            i16++;
            i11 ^= lowestOneBit3;
        }
        if (!e(r25Var2)) {
            return r25Var.e(r25Var2) ? r25Var : r25Var2;
        }
        return this;
    }

    public final r25 n(int i, Object obj, int i2, zo3 zo3Var) {
        r25 n;
        int b = 1 << jm4.b(i, i2);
        if (h(b)) {
            int f = f(b);
            if (x92.j(obj, this.d[f])) {
                return p(f, b, zo3Var);
            }
        } else if (i(b)) {
            int t = t(b);
            r25 s = s(t);
            if (i2 == 30) {
                u82 b0 = b33.b0(b33.g0(0, s.d.length));
                int i3 = b0.o;
                int i4 = b0.p;
                int i5 = b0.q;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!x92.j(obj, s.d[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    n = s.k(i3, zo3Var);
                }
                n = s;
                break;
            }
            n = s.n(i, obj, i2 + 5, zo3Var);
            return q(s, n, t, b, zo3Var.p);
        }
        return this;
    }

    public final r25 o(int i, Object obj, Object obj2, int i2, zo3 zo3Var) {
        zo3 zo3Var2;
        r25 o;
        int b = 1 << jm4.b(i, i2);
        if (h(b)) {
            int f = f(b);
            return (x92.j(obj, this.d[f]) && x92.j(obj2, x(f))) ? p(f, b, zo3Var) : this;
        }
        if (!i(b)) {
            return this;
        }
        int t = t(b);
        r25 s = s(t);
        if (i2 == 30) {
            u82 b0 = b33.b0(b33.g0(0, s.d.length));
            int i3 = b0.o;
            int i4 = b0.p;
            int i5 = b0.q;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!x92.j(obj, s.d[i3]) || !x92.j(obj2, s.x(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        o = s.k(i3, zo3Var);
                        break;
                    }
                }
            }
            o = s;
            zo3Var2 = zo3Var;
        } else {
            zo3Var2 = zo3Var;
            o = s.o(i, obj, obj2, i2 + 5, zo3Var2);
        }
        return q(s, o, t, b, zo3Var2.p);
    }

    public final r25 p(int i, int i2, zo3 zo3Var) {
        zo3Var.g(zo3Var.t - 1);
        zo3Var.r = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != zo3Var.p) {
            return new r25(i2 ^ this.a, this.b, jm4.e(i, objArr), zo3Var.p);
        }
        this.d = jm4.e(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final r25 q(r25 r25Var, r25 r25Var2, int i, int i2, za6 za6Var) {
        za6 za6Var2 = this.c;
        if (r25Var2 != null) {
            return (za6Var2 == za6Var || r25Var != r25Var2) ? r(i, r25Var2, za6Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (za6Var2 != za6Var) {
            return new r25(this.a, this.b ^ i2, jm4.f(i, objArr), za6Var);
        }
        this.d = jm4.f(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final r25 r(int i, r25 r25Var, za6 za6Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && r25Var.d.length == 2 && r25Var.b == 0) {
            r25Var.a = this.b;
            return r25Var;
        }
        if (this.c == za6Var) {
            objArr[i] = r25Var;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[i] = r25Var;
        return new r25(this.a, this.b, copyOf, za6Var);
    }

    public final r25 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (r25) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c5, code lost:
    
        if (r13 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d1, code lost:
    
        r13.p = w(r11, r4, (defpackage.r25) r13.p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00db, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ce, code lost:
    
        if (r13 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.se1 u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r25.u(int, int, java.lang.Object, java.lang.Object):se1");
    }

    public final r25 v(int i, int i2, Object obj) {
        r25 v;
        int b = 1 << jm4.b(i, i2);
        if (h(b)) {
            int f = f(b);
            if (!x92.j(obj, this.d[f])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new r25(this.a ^ b, this.b, jm4.e(f, objArr), null);
            }
        } else {
            if (!i(b)) {
                return this;
            }
            int t = t(b);
            r25 s = s(t);
            if (i2 == 30) {
                u82 b0 = b33.b0(b33.g0(0, s.d.length));
                int i3 = b0.o;
                int i4 = b0.p;
                int i5 = b0.q;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!x92.j(obj, s.d[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    Object[] objArr2 = s.d;
                    v = objArr2.length == 2 ? null : new r25(0, 0, jm4.e(i3, objArr2), null);
                }
                v = s;
                break;
            }
            v = s.v(i, i2 + 5, obj);
            if (v != null) {
                return s != v ? w(t, b, v) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new r25(this.a, this.b ^ b, jm4.f(t, objArr3), null);
            }
        }
        return null;
    }

    public final r25 w(int i, int i2, r25 r25Var) {
        Object[] objArr = r25Var.d;
        if (objArr.length != 2 || r25Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            copyOf[i] = r25Var;
            return new r25(this.a, this.b, copyOf, null);
        }
        if (this.d.length == 1) {
            r25Var.a = this.b;
            return r25Var;
        }
        int f = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        aq.m0(i + 2, i + 1, objArr3.length, copyOf2, copyOf2);
        aq.m0(f + 2, f, i, copyOf2, copyOf2);
        copyOf2[f] = obj;
        copyOf2[f + 1] = obj2;
        return new r25(this.a ^ i2, this.b ^ i2, copyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
