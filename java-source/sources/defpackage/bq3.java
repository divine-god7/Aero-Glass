package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bq3 extends v0 {
    public final Object[] o;
    public final Object[] p;
    public final int q;
    public final int r;

    public bq3(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.o = objArr;
        this.p = objArr2;
        this.q = i;
        this.r = i2;
        if (!(b() > 32)) {
            cu3.a("Trie-based persistent vector should have at least 33 elements, got " + b());
        }
        int length = objArr2.length;
    }

    public static Object[] o(Object[] objArr, int i, int i2, Object obj, l2 l2Var) {
        int d = ok4.d(i2, i);
        if (i == 0) {
            Object[] copyOf = d == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            aq.m0(d + 1, d, 31, objArr, copyOf);
            l2Var.a = objArr[31];
            copyOf[d] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[d];
        obj2.getClass();
        copyOf2[d] = o((Object[]) obj2, i3, i2, obj, l2Var);
        while (true) {
            d++;
            if (d >= 32 || copyOf2[d] == null) {
                break;
            }
            Object obj3 = objArr[d];
            obj3.getClass();
            copyOf2[d] = o((Object[]) obj3, i3, 0, l2Var.a, l2Var);
        }
        return copyOf2;
    }

    public static Object[] q(Object[] objArr, int i, int i2, l2 l2Var) {
        Object[] q;
        int d = ok4.d(i2, i);
        if (i == 5) {
            l2Var.a = objArr[d];
            q = null;
        } else {
            Object obj = objArr[d];
            obj.getClass();
            q = q((Object[]) obj, i - 5, i2, l2Var);
        }
        if (q == null && d == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        copyOf[d] = q;
        return copyOf;
    }

    public static Object[] w(int i, int i2, Object obj, Object[] objArr) {
        int d = ok4.d(i2, i);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            copyOf[d] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[d];
        obj2.getClass();
        copyOf[d] = w(i - 5, i2, obj, (Object[]) obj2);
        return copyOf;
    }

    @Override // defpackage.x
    public final int b() {
        return this.q;
    }

    @Override // defpackage.v0
    public final v0 d(int i, Object obj) {
        int i2 = this.q;
        n37.b(i, i2);
        if (i == i2) {
            return e(obj);
        }
        int v = v();
        Object[] objArr = this.o;
        if (i >= v) {
            return p(i - v, obj, objArr);
        }
        l2 l2Var = new l2(null);
        return p(0, l2Var.a, o(objArr, this.r, i, obj, l2Var));
    }

    @Override // defpackage.v0
    public final v0 e(Object obj) {
        int v = v();
        int i = this.q;
        int i2 = i - v;
        Object[] objArr = this.o;
        Object[] objArr2 = this.p;
        if (i2 < 32) {
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            copyOf[i2] = obj;
            return new bq3(objArr, copyOf, i + 1, this.r);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return r(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        n37.a(i, b());
        if (v() <= i) {
            objArr = this.p;
        } else {
            Object[] objArr2 = this.o;
            for (int i2 = this.r; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[ok4.d(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.v0
    public final dq3 h() {
        return new dq3(this, this.o, this.p, this.r);
    }

    @Override // defpackage.v0
    public final v0 i(t0 t0Var) {
        dq3 dq3Var = new dq3(this, this.o, this.p, this.r);
        dq3Var.E(t0Var);
        return dq3Var.e();
    }

    @Override // defpackage.v0
    public final v0 j(int i) {
        n37.a(i, b());
        int v = v();
        int i2 = this.r;
        Object[] objArr = this.o;
        return i >= v ? u(objArr, v, i2, i - v) : u(t(objArr, i2, i, new l2(this.p[0])), v, i2, 0);
    }

    @Override // defpackage.v0
    public final v0 l(int i, Object obj) {
        int i2 = this.q;
        n37.a(i, i2);
        int v = v();
        Object[] objArr = this.o;
        Object[] objArr2 = this.p;
        int i3 = this.r;
        if (v > i) {
            return new bq3(w(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        copyOf[i & 31] = obj;
        return new bq3(objArr, copyOf, i2, i3);
    }

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator(int i) {
        n37.b(i, this.q);
        return new fq3(i, this.q, (this.r / 5) + 1, this.o, this.p);
    }

    public final bq3 p(int i, Object obj, Object[] objArr) {
        int v = v();
        int i2 = this.q;
        int i3 = i2 - v;
        Object[] objArr2 = this.p;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            aq.m0(i + 1, i, i3, objArr2, copyOf);
            copyOf[i] = obj;
            return new bq3(objArr, copyOf, i2 + 1, this.r);
        }
        Object obj2 = objArr2[31];
        aq.m0(i + 1, i, i3 - 1, objArr2, copyOf);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return r(objArr, copyOf, objArr3);
    }

    public final bq3 r(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.q;
        int i2 = i >> 5;
        int i3 = this.r;
        if (i2 <= (1 << i3)) {
            return new bq3(s(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new bq3(s(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] s(int i, Object[] objArr, Object[] objArr2) {
        int d = ok4.d(b() - 1, i);
        Object[] copyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            copyOf[d] = objArr2;
            return copyOf;
        }
        copyOf[d] = s(i - 5, (Object[]) copyOf[d], objArr2);
        return copyOf;
    }

    public final Object[] t(Object[] objArr, int i, int i2, l2 l2Var) {
        int d = ok4.d(i2, i);
        if (i == 0) {
            Object[] copyOf = d == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            aq.m0(d, d + 1, 32, objArr, copyOf);
            copyOf[31] = l2Var.a;
            l2Var.a = objArr[d];
            return copyOf;
        }
        int d2 = objArr[31] == null ? ok4.d(v() - 1, i) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = d + 1;
        if (i4 <= d2) {
            while (true) {
                Object obj = copyOf2[d2];
                obj.getClass();
                copyOf2[d2] = t((Object[]) obj, i3, 0, l2Var);
                if (d2 == i4) {
                    break;
                }
                d2--;
            }
        }
        Object obj2 = copyOf2[d];
        obj2.getClass();
        copyOf2[d] = t((Object[]) obj2, i3, i2, l2Var);
        return copyOf2;
    }

    public final v0 u(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.q - i;
        if (i4 != 1) {
            Object[] objArr2 = this.p;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                aq.m0(i3, i3 + 1, i4, objArr2, copyOf);
            }
            copyOf[i5] = null;
            return new bq3(objArr, copyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new hi4(objArr);
        }
        l2 l2Var = new l2(null);
        Object[] q = q(objArr, i2, i - 1, l2Var);
        q.getClass();
        Object obj = l2Var.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (q[1] != null) {
            return new bq3(q, objArr3, i, i2);
        }
        Object obj2 = q[0];
        obj2.getClass();
        return new bq3((Object[]) obj2, objArr3, i, i2 - 5);
    }

    public final int v() {
        return (this.q - 1) & (-32);
    }
}
