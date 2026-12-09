package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq3 extends q0 implements pp3 {
    public int o;
    public u0 p;
    public y57 q;
    public Object[] r;
    public Object[] s;
    public int t;

    public cq3(u0 u0Var, Object[] objArr, Object[] objArr2, int i) {
        objArr2.getClass();
        this.o = i;
        this.p = u0Var;
        this.q = new y57((byte) 21);
        this.r = objArr;
        this.s = objArr2;
        this.t = u0Var.b();
    }

    public static void f(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(int i, Object[] objArr, Object[] objArr2) {
        int c = ik4.c(b() - 1, i);
        Object[] q = q(objArr);
        if (i == 5) {
            q[c] = objArr2;
            return q;
        }
        q[c] = A(i - 5, (Object[]) q[c], objArr2);
        return q;
    }

    public final int B(t0 t0Var, Object[] objArr, int i, int i2, k2 k2Var, ArrayList arrayList, ArrayList arrayList2) {
        if (o(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = k2Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) t0Var.k(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : s();
                    i2 = 0;
                }
                objArr3[i2] = obj2;
                i2++;
            }
        }
        k2Var.a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int C(t0 t0Var, Object[] objArr, int i, k2 k2Var) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) t0Var.k(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = q(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArr2[i2] = obj;
                i2++;
            }
        }
        k2Var.a = objArr2;
        return i2;
    }

    public final int D(t0 t0Var, int i, k2 k2Var) {
        int C = C(t0Var, this.s, i, k2Var);
        if (C == i) {
            return i;
        }
        Object obj = k2Var.a;
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, C, i, (Object) null);
        J(objArr);
        this.t -= i - C;
        return C;
    }

    public final Object[] E(Object[] objArr, int i, int i2, k2 k2Var) {
        int c = ik4.c(i2, i);
        if (i == 0) {
            Object obj = objArr[c];
            Object[] q = q(objArr);
            aq.m0(c, c + 1, 32, objArr, q);
            q[31] = k2Var.a;
            k2Var.a = obj;
            return q;
        }
        int c2 = objArr[31] == null ? ik4.c(G() - 1, i) : 31;
        Object[] q2 = q(objArr);
        int i3 = i - 5;
        int i4 = c + 1;
        if (i4 <= c2) {
            while (true) {
                Object obj2 = q2[c2];
                obj2.getClass();
                q2[c2] = E((Object[]) obj2, i3, 0, k2Var);
                if (c2 == i4) {
                    break;
                }
                c2--;
            }
        }
        Object obj3 = q2[c];
        obj3.getClass();
        q2[c] = E((Object[]) obj3, i3, i2, k2Var);
        return q2;
    }

    public final Object F(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.t - i;
        Object[] objArr2 = this.s;
        if (i4 == 1) {
            Object obj = objArr2[0];
            w(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] q = q(objArr2);
        aq.m0(i3, i3 + 1, i4, objArr2, q);
        q[i4 - 1] = null;
        I(objArr);
        J(q);
        this.t = (i + i4) - 1;
        this.o = i2;
        return obj2;
    }

    public final int G() {
        int i = this.t;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] H(Object[] objArr, int i, int i2, Object obj, k2 k2Var) {
        int c = ik4.c(i2, i);
        Object[] q = q(objArr);
        if (i != 0) {
            Object obj2 = q[c];
            obj2.getClass();
            q[c] = H((Object[]) obj2, i - 5, i2, obj, k2Var);
            return q;
        }
        if (q != objArr) {
            ((AbstractList) this).modCount++;
        }
        k2Var.a = q[c];
        q[c] = obj;
        return q;
    }

    public final void I(Object[] objArr) {
        if (objArr != this.r) {
            this.p = null;
            this.r = objArr;
        }
    }

    public final void J(Object[] objArr) {
        if (objArr != this.s) {
            this.p = null;
            this.s = objArr;
        }
    }

    public final void K(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] s;
        if (i3 < 1) {
            kp.w("Check failed.");
            return;
        }
        Object[] q = q(objArr);
        objArr2[0] = q;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            aq.m0(size + 1, i4, i2, q, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                s = q;
            } else {
                s = s();
                i3--;
                objArr2[i3] = s;
            }
            int i7 = i2 - i6;
            aq.m0(0, i7, i2, q, objArr3);
            aq.m0(size + 1, i4, i7, q, s);
            objArr3 = s;
        }
        Iterator it = collection.iterator();
        f(q, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] s2 = s();
            f(s2, 0, it);
            objArr2[i8] = s2;
        }
        f(objArr3, 0, it);
    }

    public final int L() {
        int i = this.t;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        o35.v(i, b());
        if (i == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int G = G();
        if (i >= G) {
            l(i - G, obj, this.r);
            return;
        }
        k2 k2Var = new k2(null);
        Object[] objArr = this.r;
        objArr.getClass();
        l(0, k2Var.a, i(objArr, this.o, i, obj, k2Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] s;
        collection.getClass();
        o35.v(i, this.t);
        if (i == this.t) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.t - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.s;
            Object[] q = q(objArr);
            aq.m0(size2 + 1, i3, L(), objArr, q);
            f(q, i3, collection.iterator());
            J(q);
            this.t = collection.size() + this.t;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int L = L();
        int size3 = collection.size() + this.t;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= G()) {
            s = s();
            collection2 = collection;
            K(collection2, i, this.s, L, objArr2, size, s);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.s;
            if (size3 > L) {
                int i4 = size3 - L;
                Object[] r = r(i4, objArr3);
                j(collection2, i, i4, objArr2, size, r);
                objArr2 = objArr2;
                s = r;
            } else {
                s = s();
                int i5 = L - size3;
                aq.m0(0, i5, L, objArr3, s);
                int i6 = 32 - i5;
                Object[] r2 = r(i6, this.s);
                int i7 = size - 1;
                objArr2[i7] = r2;
                j(collection2, i, i6, objArr2, i7, r2);
                collection2 = collection2;
            }
        }
        I(y(this.r, i2, objArr2));
        J(s);
        this.t = collection2.size() + this.t;
        return true;
    }

    @Override // defpackage.q0
    public final int b() {
        return this.t;
    }

    @Override // defpackage.q0
    public final Object d(int i) {
        o35.o(i, b());
        ((AbstractList) this).modCount++;
        int G = G();
        if (i >= G) {
            return F(this.r, G, this.o, i - G);
        }
        k2 k2Var = new k2(this.s[0]);
        Object[] objArr = this.r;
        objArr.getClass();
        F(E(objArr, this.o, i, k2Var), G, this.o, 0);
        return k2Var.a;
    }

    public final u0 e() {
        u0 u0Var = this.p;
        if (u0Var == null) {
            Object[] objArr = this.r;
            Object[] objArr2 = this.s;
            this.q = new y57((byte) 21);
            u0Var = objArr == null ? objArr2.length == 0 ? gi4.p : new gi4(Arrays.copyOf(objArr2, this.t)) : new aq3(objArr, objArr2, this.t, this.o);
            this.p = u0Var;
        }
        return u0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        o35.o(i, b());
        if (G() <= i) {
            objArr = this.s;
        } else {
            Object[] objArr2 = this.r;
            objArr2.getClass();
            for (int i2 = this.o; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[ik4.c(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final int h() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] i(Object[] objArr, int i, int i2, Object obj, k2 k2Var) {
        Object obj2;
        int c = ik4.c(i2, i);
        if (i == 0) {
            k2Var.a = objArr[31];
            Object[] q = q(objArr);
            aq.m0(c + 1, c, 31, objArr, q);
            q[c] = obj;
            return q;
        }
        Object[] q2 = q(objArr);
        int i3 = i - 5;
        Object obj3 = q2[c];
        obj3.getClass();
        q2[c] = i((Object[]) obj3, i3, i2, obj, k2Var);
        while (true) {
            c++;
            if (c >= 32 || (obj2 = q2[c]) == null) {
                break;
            }
            q2[c] = i((Object[]) obj2, i3, 0, k2Var.a, k2Var);
        }
        return q2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.r == null) {
            kp.w("Required value was null.");
            return;
        }
        int i4 = i >> 5;
        m0 p = p(G() >> 5);
        int i5 = i3;
        Object[] objArr3 = objArr2;
        while (p.o - 1 != i4) {
            Object[] objArr4 = (Object[]) p.previous();
            aq.m0(0, 32 - i2, 32, objArr4, objArr3);
            objArr3 = r(i2, objArr4);
            i5--;
            objArr[i5] = objArr3;
        }
        Object[] objArr5 = (Object[]) p.previous();
        int G = i3 - (((G() >> 5) - 1) - i4);
        if (G < i3) {
            objArr2 = objArr[G];
            objArr2.getClass();
        }
        K(collection, i, objArr5, 32, objArr, G, objArr2);
    }

    public final void l(int i, Object obj, Object[] objArr) {
        int L = L();
        Object[] q = q(this.s);
        Object[] objArr2 = this.s;
        if (L >= 32) {
            Object obj2 = objArr2[31];
            aq.m0(i + 1, i, 31, objArr2, q);
            q[i] = obj;
            z(objArr, q, t(obj2));
            return;
        }
        aq.m0(i + 1, i, L, objArr2, q);
        q[i] = obj;
        I(objArr);
        J(q);
        this.t++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        o35.v(i, this.t);
        return new gq3(this, i);
    }

    public final boolean o(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.q;
    }

    public final m0 p(int i) {
        if (this.r == null) {
            kp.w("Required value was null.");
            return null;
        }
        int G = G() >> 5;
        o35.v(i, G);
        int i2 = this.o;
        Object[] objArr = this.r;
        if (i2 == 0) {
            objArr.getClass();
            return new ih4(i, objArr);
        }
        objArr.getClass();
        return new o25(objArr, i, G, i2 / 5);
    }

    public final Object[] q(Object[] objArr) {
        if (objArr == null) {
            return s();
        }
        if (o(objArr)) {
            return objArr;
        }
        Object[] s = s();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        aq.p0(0, length, 6, objArr, s);
        return s;
    }

    public final Object[] r(int i, Object[] objArr) {
        if (o(objArr)) {
            aq.m0(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] s = s();
        aq.m0(i, 0, 32 - i, objArr, s);
        return s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r2 != r15) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (D(r3, r15, r7) != r15) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r2 = r14;
     */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeAll(java.util.Collection r15) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.removeAll(java.util.Collection):boolean");
    }

    public final Object[] s() {
        Object[] objArr = new Object[33];
        objArr[32] = this.q;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        o35.o(i, b());
        if (G() > i) {
            k2 k2Var = new k2(null);
            Object[] objArr = this.r;
            objArr.getClass();
            I(H(objArr, this.o, i, obj, k2Var));
            return k2Var.a;
        }
        Object[] q = q(this.s);
        if (q != this.s) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = q[i2];
        q[i2] = obj;
        J(q);
        return obj2;
    }

    public final Object[] t(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.q;
        return objArr;
    }

    public final Object[] u(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            kp.w("Check failed.");
            return null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int c = ik4.c(i, i2);
        Object obj = objArr[c];
        obj.getClass();
        Object u = u((Object[]) obj, i, i2 - 5);
        if (c < 31) {
            int i3 = c + 1;
            if (objArr[i3] != null) {
                if (o(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] s = s();
                aq.m0(0, 0, i3, objArr, s);
                objArr = s;
            }
        }
        if (u == objArr[c]) {
            return objArr;
        }
        Object[] q = q(objArr);
        q[c] = u;
        return q;
    }

    public final Object[] v(Object[] objArr, int i, int i2, k2 k2Var) {
        Object[] v;
        int c = ik4.c(i2 - 1, i);
        if (i == 5) {
            k2Var.a = objArr[c];
            v = null;
        } else {
            Object obj = objArr[c];
            obj.getClass();
            v = v((Object[]) obj, i - 5, i2, k2Var);
        }
        if (v == null && c == 0) {
            return null;
        }
        Object[] q = q(objArr);
        q[c] = v;
        return q;
    }

    public final void w(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            I(null);
            if (objArr == null) {
                objArr = new Object[0];
            }
            J(objArr);
            this.t = i;
            this.o = i2;
            return;
        }
        k2 k2Var = new k2(null);
        objArr.getClass();
        Object[] v = v(objArr, i2, i, k2Var);
        v.getClass();
        Object obj = k2Var.a;
        obj.getClass();
        J((Object[]) obj);
        this.t = i;
        if (v[1] == null) {
            I((Object[]) v[0]);
            this.o = i2 - 5;
        } else {
            I(v);
            this.o = i2;
        }
    }

    public final Object[] x(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            kp.w("Check failed.");
            return null;
        }
        if (i2 < 0) {
            kp.w("Check failed.");
            return null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] q = q(objArr);
        int c = ik4.c(i, i2);
        int i3 = i2 - 5;
        q[c] = x((Object[]) q[c], i, i3, it);
        while (true) {
            c++;
            if (c >= 32 || !it.hasNext()) {
                break;
            }
            q[c] = x((Object[]) q[c], 0, i3, it);
        }
        return q;
    }

    public final Object[] y(Object[] objArr, int i, Object[][] objArr2) {
        k62 k62Var = new k62(objArr2);
        int i2 = i >> 5;
        int i3 = this.o;
        Object[] x = i2 < (1 << i3) ? x(objArr, i, i3, k62Var) : q(objArr);
        while (k62Var.hasNext()) {
            this.o += 5;
            x = t(x);
            int i4 = this.o;
            x(x, 1 << i4, i4, k62Var);
        }
        return x;
    }

    public final void z(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.t >> 5;
        int i2 = this.o;
        if (i > (1 << i2)) {
            I(A(this.o + 5, t(objArr), objArr2));
            J(objArr3);
            this.o += 5;
            this.t++;
            return;
        }
        if (objArr == null) {
            I(objArr2);
            J(objArr3);
            this.t++;
        } else {
            I(A(i2, objArr, objArr2));
            J(objArr3);
            this.t++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int L = L();
        if (L < 32) {
            Object[] q = q(this.s);
            q[L] = obj;
            J(q);
            this.t = b() + 1;
        } else {
            z(this.r, this.s, t(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int L = L();
        Iterator it = collection.iterator();
        if (32 - L >= collection.size()) {
            Object[] q = q(this.s);
            f(q, L, it);
            J(q);
            this.t = collection.size() + this.t;
            return true;
        }
        int size = ((collection.size() + L) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] q2 = q(this.s);
        f(q2, L, it);
        objArr[0] = q2;
        for (int i = 1; i < size; i++) {
            Object[] s = s();
            f(s, 0, it);
            objArr[i] = s;
        }
        I(y(this.r, G(), objArr));
        Object[] s2 = s();
        f(s2, 0, it);
        J(s2);
        this.t = collection.size() + this.t;
        return true;
    }
}
