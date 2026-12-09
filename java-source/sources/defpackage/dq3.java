package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dq3 extends q0 implements Collection, vc2 {
    public v0 o;
    public Object[] p;
    public Object[] q;
    public int r;
    public za6 s = new za6(17);
    public Object[] t;
    public Object[] u;
    public int v;

    public dq3(v0 v0Var, Object[] objArr, Object[] objArr2, int i) {
        this.o = v0Var;
        this.p = objArr;
        this.q = objArr2;
        this.r = i;
        this.t = objArr;
        this.u = objArr2;
        this.v = v0Var.b();
    }

    public static void f(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(int i, Object[] objArr, Object[] objArr2) {
        int d = ok4.d(b() - 1, i);
        Object[] q = q(objArr);
        if (i == 5) {
            q[d] = objArr2;
            return q;
        }
        q[d] = A(i - 5, (Object[]) q[d], objArr2);
        return q;
    }

    public final int B(bg1 bg1Var, Object[] objArr, int i, int i2, l2 l2Var, ArrayList arrayList, ArrayList arrayList2) {
        if (o(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = l2Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) bg1Var.k(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : s();
                    i2 = 0;
                }
                objArr3[i2] = obj2;
                i2++;
            }
        }
        l2Var.a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int C(bg1 bg1Var, Object[] objArr, int i, l2 l2Var) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) bg1Var.k(obj)).booleanValue()) {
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
        l2Var.a = objArr2;
        return i2;
    }

    public final int D(bg1 bg1Var, int i, l2 l2Var) {
        int C = C(bg1Var, this.u, i, l2Var);
        Object obj = l2Var.a;
        if (C == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, C, i, (Object) null);
        this.u = objArr;
        this.v -= i - C;
        return C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (D(r1, r8, r5) != r8) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean E(defpackage.bg1 r16) {
        /*
            r15 = this;
            r1 = r16
            int r8 = r15.K()
            l2 r5 = new l2
            r9 = 0
            r5.<init>(r9)
            java.lang.Object[] r0 = r15.t
            r10 = 0
            r11 = 1
            if (r0 != 0) goto L1b
            int r0 = r15.D(r1, r8, r5)
            if (r0 == r8) goto Ld1
        L18:
            r10 = r11
            goto Ld1
        L1b:
            n0 r12 = r15.p(r10)
            r13 = 32
            r0 = r13
        L22:
            if (r0 != r13) goto L35
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r0 = r12.next()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r15.C(r1, r0, r13, r5)
            goto L22
        L35:
            if (r0 != r13) goto L49
            int r0 = r15.D(r1, r8, r5)
            if (r0 != 0) goto L46
            java.lang.Object[] r1 = r15.t
            int r2 = r15.v
            int r3 = r15.r
            r15.w(r1, r2, r3)
        L46:
            if (r0 == r8) goto Ld1
            goto L18
        L49:
            int r2 = r12.o
            int r2 = r2 - r11
            int r14 = r2 << 5
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4 = r0
        L59:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r12.next()
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 32
            r0 = r15
            int r4 = r0.B(r1, r2, r3, r4, r5, r6, r7)
            r1 = r16
            goto L59
        L70:
            java.lang.Object[] r2 = r15.u
            r0 = r15
            r1 = r16
            r3 = r8
            int r1 = r0.B(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r2 = r5.a
            r2.getClass()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.util.Arrays.fill(r2, r1, r13, r9)
            boolean r3 = r7.isEmpty()
            java.lang.Object[] r4 = r15.t
            if (r3 == 0) goto L90
            r4.getClass()
            goto L9a
        L90:
            int r3 = r15.r
            java.util.Iterator r5 = r7.iterator()
            java.lang.Object[] r4 = r15.x(r4, r14, r3, r5)
        L9a:
            int r3 = r7.size()
            int r3 = r3 << 5
            int r14 = r14 + r3
            r3 = r14 & 31
            if (r3 != 0) goto La6
            goto Lab
        La6:
            java.lang.String r3 = "invalid size"
            defpackage.cu3.a(r3)
        Lab:
            if (r14 != 0) goto Lb0
            r15.r = r10
            goto Lc8
        Lb0:
            int r3 = r14 + (-1)
        Lb2:
            int r5 = r15.r
            int r6 = r3 >> r5
            if (r6 != 0) goto Lc4
            int r5 = r5 + (-5)
            r15.r = r5
            r4 = r4[r10]
            r4.getClass()
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            goto Lb2
        Lc4:
            java.lang.Object[] r9 = r15.u(r4, r3, r5)
        Lc8:
            r15.t = r9
            r15.u = r2
            int r14 = r14 + r1
            r15.v = r14
            goto L18
        Ld1:
            if (r10 == 0) goto Ld8
            int r1 = r15.modCount
            int r1 = r1 + r11
            r15.modCount = r1
        Ld8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq3.E(bg1):boolean");
    }

    public final Object[] F(Object[] objArr, int i, int i2, l2 l2Var) {
        int d = ok4.d(i2, i);
        if (i == 0) {
            Object obj = objArr[d];
            Object[] q = q(objArr);
            aq.m0(d, d + 1, 32, objArr, q);
            q[31] = l2Var.a;
            l2Var.a = obj;
            return q;
        }
        int d2 = objArr[31] == null ? ok4.d(H() - 1, i) : 31;
        Object[] q2 = q(objArr);
        int i3 = i - 5;
        int i4 = d + 1;
        if (i4 <= d2) {
            while (true) {
                Object obj2 = q2[d2];
                obj2.getClass();
                q2[d2] = F((Object[]) obj2, i3, 0, l2Var);
                if (d2 == i4) {
                    break;
                }
                d2--;
            }
        }
        Object obj3 = q2[d];
        obj3.getClass();
        q2[d] = F((Object[]) obj3, i3, i2, l2Var);
        return q2;
    }

    public final Object G(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.v - i;
        Object[] objArr2 = this.u;
        if (i4 == 1) {
            Object obj = objArr2[0];
            w(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] q = q(objArr2);
        aq.m0(i3, i3 + 1, i4, objArr2, q);
        q[i4 - 1] = null;
        this.t = objArr;
        this.u = q;
        this.v = (i + i4) - 1;
        this.r = i2;
        return obj2;
    }

    public final int H() {
        int i = this.v;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] I(Object[] objArr, int i, int i2, Object obj, l2 l2Var) {
        int d = ok4.d(i2, i);
        Object[] q = q(objArr);
        if (i != 0) {
            Object obj2 = q[d];
            obj2.getClass();
            q[d] = I((Object[]) obj2, i - 5, i2, obj, l2Var);
            return q;
        }
        if (q != objArr) {
            ((AbstractList) this).modCount++;
        }
        l2Var.a = q[d];
        q[d] = obj;
        return q;
    }

    public final void J(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] s;
        if (i3 < 1) {
            cu3.a("requires at least one nullBuffer");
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

    public final int K() {
        int i = this.v;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        n37.b(i, b());
        if (i == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int H = H();
        if (i >= H) {
            l(i - H, obj, this.t);
            return;
        }
        l2 l2Var = new l2(null);
        Object[] objArr = this.t;
        objArr.getClass();
        l(0, l2Var.a, j(objArr, this.r, i, obj, l2Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] s;
        n37.b(i, this.v);
        if (i == this.v) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.v - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.u;
            Object[] q = q(objArr);
            aq.m0(size2 + 1, i3, K(), objArr, q);
            f(q, i3, collection.iterator());
            this.u = q;
            this.v = collection.size() + this.v;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int K = K();
        int size3 = collection.size() + this.v;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= H()) {
            s = s();
            collection2 = collection;
            J(collection2, i, this.u, K, objArr2, size, s);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.u;
            if (size3 > K) {
                int i4 = size3 - K;
                Object[] r = r(i4, objArr3);
                i(collection2, i, i4, objArr2, size, r);
                objArr2 = objArr2;
                s = r;
            } else {
                s = s();
                int i5 = K - size3;
                aq.m0(0, i5, K, objArr3, s);
                int i6 = 32 - i5;
                Object[] r2 = r(i6, this.u);
                int i7 = size - 1;
                objArr2[i7] = r2;
                i(collection2, i, i6, objArr2, i7, r2);
                collection2 = collection2;
            }
        }
        this.t = y(this.t, i2, objArr2);
        this.u = s;
        this.v = collection2.size() + this.v;
        return true;
    }

    @Override // defpackage.q0
    public final int b() {
        return this.v;
    }

    @Override // defpackage.q0
    public final Object d(int i) {
        n37.a(i, b());
        ((AbstractList) this).modCount++;
        int H = H();
        if (i >= H) {
            return G(this.t, H, this.r, i - H);
        }
        l2 l2Var = new l2(this.u[0]);
        Object[] objArr = this.t;
        objArr.getClass();
        G(F(objArr, this.r, i, l2Var), H, this.r, 0);
        return l2Var.a;
    }

    public final v0 e() {
        v0 hi4Var;
        Object[] objArr = this.t;
        if (objArr == this.p && this.u == this.q) {
            hi4Var = this.o;
        } else {
            this.s = new za6((byte) 17);
            this.p = objArr;
            Object[] objArr2 = this.u;
            this.q = objArr2;
            hi4Var = objArr == null ? objArr2.length == 0 ? hi4.p : new hi4(Arrays.copyOf(objArr2, this.v)) : new bq3(objArr, objArr2, this.v, this.r);
        }
        this.o = hi4Var;
        return hi4Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        n37.a(i, b());
        if (H() <= i) {
            objArr = this.u;
        } else {
            Object[] objArr2 = this.t;
            objArr2.getClass();
            for (int i2 = this.r; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[ok4.d(i, i2)];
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

    public final void i(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.t == null) {
            kp.w("root is null");
            return;
        }
        int i4 = i >> 5;
        n0 p = p(H() >> 5);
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
        int H = i3 - (((H() >> 5) - 1) - i4);
        if (H < i3) {
            objArr2 = objArr[H];
            objArr2.getClass();
        }
        J(collection, i, objArr5, 32, objArr, H, objArr2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object[] j(Object[] objArr, int i, int i2, Object obj, l2 l2Var) {
        Object obj2;
        int d = ok4.d(i2, i);
        if (i == 0) {
            l2Var.a = objArr[31];
            Object[] q = q(objArr);
            aq.m0(d + 1, d, 31, objArr, q);
            q[d] = obj;
            return q;
        }
        Object[] q2 = q(objArr);
        int i3 = i - 5;
        Object obj3 = q2[d];
        obj3.getClass();
        q2[d] = j((Object[]) obj3, i3, i2, obj, l2Var);
        while (true) {
            d++;
            if (d >= 32 || (obj2 = q2[d]) == null) {
                break;
            }
            q2[d] = j((Object[]) obj2, i3, 0, l2Var.a, l2Var);
        }
        return q2;
    }

    public final void l(int i, Object obj, Object[] objArr) {
        int K = K();
        Object[] q = q(this.u);
        Object[] objArr2 = this.u;
        if (K >= 32) {
            Object obj2 = objArr2[31];
            aq.m0(i + 1, i, 31, objArr2, q);
            q[i] = obj;
            z(objArr, q, t(obj2));
            return;
        }
        aq.m0(i + 1, i, K, objArr2, q);
        q[i] = obj;
        this.t = objArr;
        this.u = q;
        this.v++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        n37.b(i, this.v);
        return new hq3(this, i);
    }

    public final boolean o(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.s;
    }

    public final n0 p(int i) {
        Object[] objArr = this.t;
        if (objArr == null) {
            kp.w("Invalid root");
            return null;
        }
        int H = H() >> 5;
        n37.b(i, H);
        int i2 = this.r;
        return i2 == 0 ? new a10(i, objArr) : new p25(objArr, i, H, i2 / 5);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return E(new t0(collection, (byte) 2));
    }

    public final Object[] s() {
        Object[] objArr = new Object[33];
        objArr[32] = this.s;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        n37.a(i, b());
        if (H() > i) {
            l2 l2Var = new l2(null);
            Object[] objArr = this.t;
            objArr.getClass();
            this.t = I(objArr, this.r, i, obj, l2Var);
            return l2Var.a;
        }
        Object[] q = q(this.u);
        if (q != this.u) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = q[i2];
        q[i2] = obj;
        this.u = q;
        return obj2;
    }

    public final Object[] t(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.s;
        return objArr;
    }

    public final Object[] u(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            cu3.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int d = ok4.d(i, i2);
        Object obj = objArr[d];
        obj.getClass();
        Object u = u((Object[]) obj, i, i2 - 5);
        if (d < 31) {
            int i3 = d + 1;
            if (objArr[i3] != null) {
                if (o(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] s = s();
                aq.m0(0, 0, i3, objArr, s);
                objArr = s;
            }
        }
        if (u == objArr[d]) {
            return objArr;
        }
        Object[] q = q(objArr);
        q[d] = u;
        return q;
    }

    public final Object[] v(Object[] objArr, int i, int i2, l2 l2Var) {
        Object[] v;
        int d = ok4.d(i2 - 1, i);
        if (i == 5) {
            l2Var.a = objArr[d];
            v = null;
        } else {
            Object obj = objArr[d];
            obj.getClass();
            v = v((Object[]) obj, i - 5, i2, l2Var);
        }
        if (v == null && d == 0) {
            return null;
        }
        Object[] q = q(objArr);
        q[d] = v;
        return q;
    }

    public final void w(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.t = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.u = objArr;
            this.v = i;
            this.r = i2;
            return;
        }
        l2 l2Var = new l2(null);
        objArr.getClass();
        Object[] v = v(objArr, i2, i, l2Var);
        v.getClass();
        Object obj = l2Var.a;
        obj.getClass();
        this.u = (Object[]) obj;
        this.v = i;
        if (v[1] == null) {
            this.t = (Object[]) v[0];
            this.r = i2 - 5;
        } else {
            this.t = v;
            this.r = i2;
        }
    }

    public final Object[] x(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            cu3.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            cu3.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] q = q(objArr);
        int d = ok4.d(i, i2);
        int i3 = i2 - 5;
        q[d] = x((Object[]) q[d], i, i3, it);
        while (true) {
            d++;
            if (d >= 32 || !it.hasNext()) {
                break;
            }
            q[d] = x((Object[]) q[d], 0, i3, it);
        }
        return q;
    }

    public final Object[] y(Object[] objArr, int i, Object[][] objArr2) {
        k62 k62Var = new k62(objArr2);
        int i2 = i >> 5;
        int i3 = this.r;
        Object[] x = i2 < (1 << i3) ? x(objArr, i, i3, k62Var) : q(objArr);
        while (k62Var.hasNext()) {
            this.r += 5;
            x = t(x);
            int i4 = this.r;
            x(x, 1 << i4, i4, k62Var);
        }
        return x;
    }

    public final void z(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.v;
        int i2 = i >> 5;
        int i3 = this.r;
        if (i2 > (1 << i3)) {
            this.t = A(this.r + 5, t(objArr), objArr2);
            this.u = objArr3;
            this.r += 5;
            this.v++;
            return;
        }
        if (objArr == null) {
            this.t = objArr2;
            this.u = objArr3;
            this.v = i + 1;
        } else {
            this.t = A(i3, objArr, objArr2);
            this.u = objArr3;
            this.v++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int K = K();
        if (K < 32) {
            Object[] q = q(this.u);
            q[K] = obj;
            this.u = q;
            this.v = b() + 1;
        } else {
            z(this.t, this.u, t(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int K = K();
        Iterator it = collection.iterator();
        if (32 - K >= collection.size()) {
            Object[] q = q(this.u);
            f(q, K, it);
            this.u = q;
            this.v = collection.size() + this.v;
            return true;
        }
        int size = ((collection.size() + K) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] q2 = q(this.u);
        f(q2, K, it);
        objArr[0] = q2;
        for (int i = 1; i < size; i++) {
            Object[] s = s();
            f(s, 0, it);
            objArr[i] = s;
        }
        this.t = y(this.t, H(), objArr);
        Object[] s2 = s();
        f(s2, 0, it);
        this.u = s2;
        this.v = collection.size() + this.v;
        return true;
    }
}
