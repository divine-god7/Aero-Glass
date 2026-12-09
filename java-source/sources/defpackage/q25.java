package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q25 {
    public static final q25 e = new q25(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final y57 c;
    public Object[] d;

    public q25(int i, int i2, Object[] objArr, y57 y57Var) {
        this.a = i;
        this.b = i2;
        this.c = y57Var;
        this.d = objArr;
    }

    public static q25 k(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, y57 y57Var) {
        if (i3 > 30) {
            return new q25(0, 0, new Object[]{obj, obj2, obj3, obj4}, y57Var);
        }
        int a = el6.a(i, i3);
        int a2 = el6.a(i2, i3);
        if (a != a2) {
            return new q25((1 << a) | (1 << a2), 0, a < a2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, y57Var);
        }
        return new q25(0, 1 << a, new Object[]{k(i, obj, obj2, i2, obj3, obj4, i3 + 5, y57Var)}, y57Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, y57 y57Var) {
        Object obj3 = this.d[i];
        q25 k = k(obj3 != null ? obj3.hashCode() : 0, obj3, w(i), i3, obj, obj2, i4 + 5, y57Var);
        int u = u(i2);
        int i5 = u + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        aq.p0(0, i, 6, objArr, objArr2);
        aq.m0(i, i + 2, i5, objArr, objArr2);
        objArr2[u - 1] = k;
        aq.m0(u, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int bitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += t(i).b();
        }
        return bitCount;
    }

    public final int c(Object obj) {
        int i = 0;
        int C = x92.C(0, this.d.length - 1, 2);
        if (C >= 0) {
            while (!x92.j(obj, this.d[i])) {
                if (i != C) {
                    i += 2;
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean d(int i, int i2, Object obj) {
        int a = 1 << el6.a(i, i2);
        if (i(a)) {
            return x92.j(obj, this.d[f(a)]);
        }
        if (!j(a)) {
            return false;
        }
        q25 t = t(u(a));
        return i2 == 30 ? t.c(obj) != -1 : t.d(i, i2 + 5, obj);
    }

    public final boolean e(q25 q25Var) {
        if (this == q25Var) {
            return true;
        }
        if (this.b == q25Var.b && this.a == q25Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == q25Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final boolean g(q25 q25Var, pg1 pg1Var) {
        int i;
        Object w;
        int c;
        q25Var.getClass();
        if (this != q25Var) {
            int i2 = this.a;
            if (i2 == q25Var.a && (i = this.b) == q25Var.b) {
                if (i2 == 0 && i == 0) {
                    Object[] objArr = this.d;
                    if (objArr.length == q25Var.d.length) {
                        Iterable b0 = b33.b0(new w82(0, objArr.length - 1, 1));
                        if (!(b0 instanceof Collection) || !((Collection) b0).isEmpty()) {
                            Iterator it = b0.iterator();
                            do {
                                v82 v82Var = (v82) it;
                                if (v82Var.q) {
                                    int nextInt = v82Var.nextInt();
                                    Object obj = q25Var.d[nextInt];
                                    w = q25Var.w(nextInt);
                                    c = c(obj);
                                }
                            } while (c != -1 ? ((Boolean) pg1Var.f(w(c), w)).booleanValue() : false);
                        }
                    }
                } else {
                    int bitCount = Integer.bitCount(i2) * 2;
                    u82 b02 = b33.b0(b33.g0(0, bitCount));
                    int i3 = b02.o;
                    int i4 = b02.p;
                    int i5 = b02.q;
                    if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                        while (x92.j(this.d[i3], q25Var.d[i3]) && ((Boolean) pg1Var.f(w(i3), q25Var.w(i3))).booleanValue()) {
                            if (i3 != i4) {
                                i3 += i5;
                            }
                        }
                    }
                    int length = this.d.length;
                    while (bitCount < length) {
                        if (t(bitCount).g(q25Var.t(bitCount), pg1Var)) {
                            bitCount++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final Object h(int i, int i2, Object obj) {
        int a = 1 << el6.a(i, i2);
        if (i(a)) {
            int f = f(a);
            if (x92.j(obj, this.d[f])) {
                return w(f);
            }
            return null;
        }
        if (!j(a)) {
            return null;
        }
        q25 t = t(u(a));
        if (i2 != 30) {
            return t.h(i, i2 + 5, obj);
        }
        int c = t.c(obj);
        if (c != -1) {
            return t.w(c);
        }
        return null;
    }

    public final boolean i(int i) {
        return (this.a & i) != 0;
    }

    public final boolean j(int i) {
        return (this.b & i) != 0;
    }

    public final q25 l(Object obj, Object obj2, yo3 yo3Var) {
        int c = c(obj);
        if (c == -1) {
            yo3Var.g(yo3Var.u + 1);
            return new q25(0, 0, el6.b(this.d, 0, obj, obj2), yo3Var.p);
        }
        yo3Var.r = w(c);
        if (w(c) == obj2) {
            return this;
        }
        if (this.c == yo3Var.p) {
            this.d[c + 1] = obj2;
            return this;
        }
        yo3Var.s++;
        Object[] objArr = this.d;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[c + 1] = obj2;
        return new q25(0, 0, copyOf, yo3Var.p);
    }

    public final q25 m(int i, yo3 yo3Var) {
        yo3Var.g(yo3Var.u - 1);
        yo3Var.r = w(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yo3Var.p) {
            return new q25(0, 0, el6.c(i, objArr), yo3Var.p);
        }
        this.d = el6.c(i, objArr);
        return this;
    }

    public final q25 n(int i, Object obj, Object obj2, int i2, yo3 yo3Var) {
        int a = 1 << el6.a(i, i2);
        boolean i3 = i(a);
        y57 y57Var = this.c;
        if (i3) {
            int f = f(a);
            if (!x92.j(obj, this.d[f])) {
                yo3Var.g(yo3Var.u + 1);
                y57 y57Var2 = yo3Var.p;
                if (y57Var != y57Var2) {
                    return new q25(this.a ^ a, this.b | a, a(f, a, i, obj, obj2, i2, y57Var2), y57Var2);
                }
                this.d = a(f, a, i, obj, obj2, i2, y57Var2);
                this.a ^= a;
                this.b |= a;
                return this;
            }
            yo3Var.r = w(f);
            if (w(f) != obj2) {
                if (y57Var == yo3Var.p) {
                    this.d[f + 1] = obj2;
                    return this;
                }
                yo3Var.s++;
                Object[] objArr = this.d;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                copyOf[f + 1] = obj2;
                return new q25(this.a, this.b, copyOf, yo3Var.p);
            }
        } else {
            if (!j(a)) {
                yo3Var.g(yo3Var.u + 1);
                y57 y57Var3 = yo3Var.p;
                int f2 = f(a);
                Object[] objArr2 = this.d;
                if (y57Var != y57Var3) {
                    return new q25(this.a | a, this.b, el6.b(objArr2, f2, obj, obj2), y57Var3);
                }
                this.d = el6.b(objArr2, f2, obj, obj2);
                this.a |= a;
                return this;
            }
            int u = u(a);
            q25 t = t(u);
            q25 l = i2 == 30 ? t.l(obj, obj2, yo3Var) : t.n(i, obj, obj2, i2 + 5, yo3Var);
            if (t != l) {
                return v(u, a, l, yo3Var.p);
            }
        }
        return this;
    }

    public final q25 o(q25 q25Var, int i, yr0 yr0Var, yo3 yo3Var) {
        Object[] objArr;
        int i2;
        Object[] objArr2;
        char c;
        q25 k;
        boolean d;
        int i3;
        boolean z;
        int i4;
        q25Var.getClass();
        if (this == q25Var) {
            yr0Var.a += b();
            return this;
        }
        char c2 = 65535;
        int i5 = 1;
        if (i > 30) {
            Object[] objArr3 = this.d;
            Object[] copyOf = Arrays.copyOf(objArr3, objArr3.length + q25Var.d.length);
            int length = this.d.length;
            int C = x92.C(0, q25Var.d.length - 1, 2);
            if (C >= 0) {
                int i6 = 0;
                i3 = 0;
                z = true;
                while (true) {
                    int c3 = c(q25Var.d[i6]);
                    if (c3 == -1) {
                        Object[] objArr4 = q25Var.d;
                        copyOf[length] = objArr4[i6];
                        copyOf[length + 1] = objArr4[i6 + 1];
                        length += 2;
                        i4 = i5;
                    } else {
                        yr0Var.a += i5;
                        Object obj = copyOf[c3];
                        Object[] objArr5 = q25Var.d;
                        i4 = i5;
                        if (obj != objArr5[i6]) {
                            z = false;
                        }
                        int i7 = c3 + 1;
                        Object obj2 = copyOf[i7];
                        Object obj3 = objArr5[i6 + 1];
                        if (obj2 != obj3) {
                            copyOf[i7] = obj3;
                            i3 = i4;
                        }
                    }
                    if (i6 == C) {
                        break;
                    }
                    i6 += 2;
                    i5 = i4;
                }
            } else {
                i3 = 0;
                z = true;
            }
            if (i3 != 0) {
                yo3Var.s++;
            }
            if (length != this.d.length || i3 != 0) {
                if (length != q25Var.d.length || !z) {
                    return length == copyOf.length ? new q25(0, 0, copyOf, yo3Var.p) : new q25(0, 0, Arrays.copyOf(copyOf, length), yo3Var.p);
                }
            }
            return this;
        }
        int i8 = this.b | q25Var.b;
        int i9 = this.a;
        int i10 = q25Var.a;
        int i11 = (i9 ^ i10) & (~i8);
        int i12 = i9 & i10;
        int i13 = i11;
        while (i12 != 0) {
            int lowestOneBit = Integer.lowestOneBit(i12);
            if (x92.j(this.d[f(lowestOneBit)], q25Var.d[q25Var.f(lowestOneBit)])) {
                i13 |= lowestOneBit;
            } else {
                i8 |= lowestOneBit;
            }
            i12 ^= lowestOneBit;
        }
        if ((i8 & i13) != 0) {
            kp.w("Check failed.");
            return null;
        }
        q25 q25Var2 = (x92.j(this.c, yo3Var.p) && this.a == i13 && this.b == i8) ? this : new q25(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
        int i14 = i8;
        int i15 = 0;
        while (i14 != 0) {
            int lowestOneBit2 = Integer.lowestOneBit(i14);
            Object[] objArr6 = q25Var2.d;
            int length2 = (objArr6.length - 1) - i15;
            if (j(lowestOneBit2)) {
                k = t(u(lowestOneBit2));
                if (q25Var.j(lowestOneBit2)) {
                    k = k.o(q25Var.t(q25Var.u(lowestOneBit2)), i + 5, yr0Var, yo3Var);
                    objArr2 = objArr6;
                    c = c2;
                    i2 = lowestOneBit2;
                } else {
                    if (q25Var.i(lowestOneBit2)) {
                        int f = q25Var.f(lowestOneBit2);
                        Object obj4 = q25Var.d[f];
                        Object w = q25Var.w(f);
                        int i16 = yo3Var.u;
                        if (i == 30) {
                            k = k.l(obj4, w, yo3Var);
                            i2 = lowestOneBit2;
                            objArr2 = objArr6;
                        } else {
                            objArr2 = objArr6;
                            i2 = lowestOneBit2;
                            k = k.n(obj4 != null ? obj4.hashCode() : 0, obj4, w, i + 5, yo3Var);
                        }
                        if (yo3Var.u == i16) {
                            yr0Var.a++;
                        }
                    } else {
                        i2 = lowestOneBit2;
                        objArr2 = objArr6;
                    }
                    c = 65535;
                }
            } else {
                i2 = lowestOneBit2;
                objArr2 = objArr6;
                if (q25Var.j(i2)) {
                    q25 t = q25Var.t(q25Var.u(i2));
                    if (i(i2)) {
                        int f2 = f(i2);
                        Object obj5 = this.d[f2];
                        if (i == 30) {
                            c = 65535;
                            d = t.c(obj5) != -1;
                        } else {
                            c = 65535;
                            d = t.d(obj5 != null ? obj5.hashCode() : 0, i + 5, obj5);
                        }
                        if (d) {
                            yr0Var.a++;
                        } else {
                            Object w2 = w(f2);
                            if (i == 30) {
                                k = t.l(obj5, w2, yo3Var);
                            } else {
                                k = t.n(obj5 != null ? obj5.hashCode() : 0, obj5, w2, i + 5, yo3Var);
                            }
                        }
                    } else {
                        c = 65535;
                    }
                    k = t;
                } else {
                    c = 65535;
                    int f3 = f(i2);
                    Object obj6 = this.d[f3];
                    Object w3 = w(f3);
                    int f4 = q25Var.f(i2);
                    Object obj7 = q25Var.d[f4];
                    k = k(obj6 != null ? obj6.hashCode() : 0, obj6, w3, obj7 != null ? obj7.hashCode() : 0, obj7, q25Var.w(f4), i + 5, yo3Var.p);
                }
            }
            objArr2[length2] = k;
            i15++;
            i14 ^= i2;
            c2 = c;
        }
        int i17 = 0;
        while (i13 != 0) {
            int lowestOneBit3 = Integer.lowestOneBit(i13);
            int i18 = i17 * 2;
            if (q25Var.i(lowestOneBit3)) {
                int f5 = q25Var.f(lowestOneBit3);
                Object w4 = q25Var.w(f5);
                if (i(lowestOneBit3)) {
                    int f6 = f(lowestOneBit3);
                    yr0Var.a++;
                    if (q25Var2 != this && w(f6) != w4) {
                        yo3Var.s++;
                    }
                    objArr = q25Var2.d;
                    objArr[i18] = this.d[f6];
                } else {
                    objArr = q25Var2.d;
                    objArr[i18] = q25Var.d[f5];
                }
                objArr[i18 + 1] = w4;
            } else {
                int f7 = f(lowestOneBit3);
                Object[] objArr7 = q25Var2.d;
                objArr7[i18] = this.d[f7];
                objArr7[i18 + 1] = w(f7);
            }
            i17++;
            i13 ^= lowestOneBit3;
        }
        if (!e(q25Var2)) {
            return q25Var.e(q25Var2) ? q25Var : q25Var2;
        }
        return this;
    }

    public final q25 p(int i, Object obj, int i2, yo3 yo3Var) {
        q25 p;
        int a = 1 << el6.a(i, i2);
        if (i(a)) {
            int f = f(a);
            if (x92.j(obj, this.d[f])) {
                return r(f, a, yo3Var);
            }
        } else if (j(a)) {
            int u = u(a);
            q25 t = t(u);
            if (i2 == 30) {
                int c = t.c(obj);
                p = c != -1 ? t.m(c, yo3Var) : t;
            } else {
                p = t.p(i, obj, i2 + 5, yo3Var);
            }
            return s(t, p, u, a, yo3Var.p);
        }
        return this;
    }

    public final q25 q(int i, Object obj, Object obj2, int i2, yo3 yo3Var) {
        yo3 yo3Var2;
        q25 q;
        int a = 1 << el6.a(i, i2);
        if (i(a)) {
            int f = f(a);
            return (x92.j(obj, this.d[f]) && x92.j(obj2, w(f))) ? r(f, a, yo3Var) : this;
        }
        if (!j(a)) {
            return this;
        }
        int u = u(a);
        q25 t = t(u);
        if (i2 == 30) {
            int c = t.c(obj);
            q = (c == -1 || !x92.j(obj2, t.w(c))) ? t : t.m(c, yo3Var);
            yo3Var2 = yo3Var;
        } else {
            yo3Var2 = yo3Var;
            q = t.q(i, obj, obj2, i2 + 5, yo3Var2);
        }
        return s(t, q, u, a, yo3Var2.p);
    }

    public final q25 r(int i, int i2, yo3 yo3Var) {
        yo3Var.g(yo3Var.u - 1);
        yo3Var.r = w(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yo3Var.p) {
            return new q25(i2 ^ this.a, this.b, el6.c(i, objArr), yo3Var.p);
        }
        this.d = el6.c(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final q25 s(q25 q25Var, q25 q25Var2, int i, int i2, y57 y57Var) {
        if (q25Var2 != null) {
            return (q25Var2 != q25Var || (q25Var2.d.length == 2 && q25Var2.b == 0)) ? v(i, i2, q25Var2, y57Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.c != y57Var) {
            Object[] objArr2 = new Object[objArr.length - 1];
            aq.p0(0, i, 6, objArr, objArr2);
            aq.m0(i, i + 1, objArr.length, objArr, objArr2);
            return new q25(this.a, this.b ^ i2, objArr2, y57Var);
        }
        Object[] objArr3 = new Object[objArr.length - 1];
        aq.p0(0, i, 6, objArr, objArr3);
        aq.m0(i, i + 1, objArr.length, objArr, objArr3);
        this.d = objArr3;
        this.b ^= i2;
        return this;
    }

    public final q25 t(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (q25) obj;
    }

    public final int u(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    public final q25 v(int i, int i2, q25 q25Var, y57 y57Var) {
        if (q25Var.d.length != 2 || q25Var.b != 0) {
            Object[] objArr = this.d;
            if (this.c == y57Var) {
                objArr[i] = q25Var;
                return this;
            }
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            copyOf[i] = q25Var;
            return new q25(this.a, this.b, copyOf, y57Var);
        }
        if (this.d.length == 1) {
            q25Var.a = this.b;
            return q25Var;
        }
        int f = f(i2);
        Object[] objArr2 = this.d;
        Object[] objArr3 = q25Var.d;
        Object obj = objArr3[0];
        Object obj2 = objArr3[1];
        Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length + 1);
        aq.m0(i + 2, i + 1, objArr2.length, copyOf2, copyOf2);
        aq.m0(f + 2, f, i, copyOf2, copyOf2);
        copyOf2[f] = obj;
        copyOf2[f + 1] = obj2;
        return new q25(this.a ^ i2, this.b ^ i2, copyOf2, y57Var);
    }

    public final Object w(int i) {
        return this.d[i + 1];
    }
}
