package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s13 implements Map, Serializable, xc2 {
    public static final s13 B;
    public boolean A;
    public Object[] o;
    public Object[] p;
    public int[] q;
    public int[] r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public t13 x;
    public u13 y;
    public t13 z;

    static {
        s13 s13Var = new s13(0);
        s13Var.A = true;
        B = s13Var;
    }

    public s13(int i) {
        if (i < 0) {
            kp.q("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.o = objArr;
        this.p = null;
        this.q = iArr;
        this.r = new int[highestOneBit];
        this.s = 2;
        this.t = 0;
        this.u = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.s * 2;
            int length = this.r.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.r;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.t;
                    Object[] objArr = this.o;
                    if (i5 < objArr.length) {
                        int i6 = i5 + 1;
                        this.t = i6;
                        objArr[i5] = obj;
                        this.q[i5] = i;
                        iArr[i] = i6;
                        this.w++;
                        this.v++;
                        if (i3 > this.s) {
                            this.s = i3;
                        }
                        return i5;
                    }
                    f(1);
                } else {
                    if (x92.j(this.o[i4 - 1], obj)) {
                        return -i4;
                    }
                    i3++;
                    if (i3 > i2) {
                        j(this.r.length * 2);
                        break;
                    }
                    i = i == 0 ? this.r.length - 1 : i - 1;
                }
            }
        }
    }

    public final s13 b() {
        c();
        this.A = true;
        if (this.w > 0) {
            return this;
        }
        s13 s13Var = B;
        s13Var.getClass();
        return s13Var;
    }

    public final void c() {
        if (this.A) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.t - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.q;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.r[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        or4.X(this.o, 0, this.t);
        Object[] objArr = this.p;
        if (objArr != null) {
            or4.X(objArr, 0, this.t);
        }
        this.w = 0;
        this.t = 0;
        this.v++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.p;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.t;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.q;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.o;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.r[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        or4.X(this.o, i3, i);
        if (objArr != null) {
            or4.X(objArr, i3, this.t);
        }
        this.t = i3;
    }

    public final boolean e(Collection collection) {
        boolean j;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int g = g(entry.getKey());
                    if (g < 0) {
                        j = false;
                    } else {
                        Object[] objArr = this.p;
                        objArr.getClass();
                        j = x92.j(objArr[g], entry.getValue());
                    }
                    if (!j) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        t13 t13Var = this.z;
        if (t13Var != null) {
            return t13Var;
        }
        t13 t13Var2 = new t13(this, (byte) 0);
        this.z = t13Var2;
        return t13Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.w == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.o;
        int length = objArr.length;
        int i2 = this.t;
        int i3 = length - i2;
        int i4 = i2 - this.w;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.o = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.p;
            this.p = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.q = Arrays.copyOf(this.q, i6);
            int highestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (highestOneBit > this.r.length) {
                j(highestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.s;
        while (true) {
            int i3 = this.r[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (x92.j(this.o[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.r.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int g = g(obj);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.p;
        objArr.getClass();
        return objArr[g];
    }

    public final int h(Object obj) {
        int i = this.t;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.q[i] >= 0) {
                Object[] objArr = this.p;
                objArr.getClass();
                if (x92.j(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        o13 o13Var = new o13(this, (byte) 0);
        int i = 0;
        while (o13Var.hasNext()) {
            i += o13Var.e();
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.u;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.w == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.q[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r6) {
        /*
            r5 = this;
            int r0 = r5.v
            int r0 = r0 + 1
            r5.v = r0
            int r0 = r5.t
            int r1 = r5.w
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.r = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.u = r6
        L1c:
            int r6 = r5.t
            if (r2 >= r6) goto L4d
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.o
            r0 = r0[r2]
            int r0 = r5.i(r0)
            int r1 = r5.s
        L2c:
            int[] r3 = r5.r
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.q
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.String r5 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            defpackage.kp.w(r5)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s13.j(int):void");
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.o;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.p;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int i5 = this.q[i];
        loop0: while (true) {
            int i6 = i5;
            int i7 = 0;
            do {
                i5 = i5 == 0 ? this.r.length - 1 : i5 - 1;
                int[] iArr2 = this.r;
                i2 = iArr2[i5];
                i7++;
                if (i7 > this.s) {
                    iArr2[i6] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i6] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.o[i3]) - i5;
                    iArr = this.r;
                }
            } while ((i4 & (iArr.length - 1)) < i7);
            iArr[i6] = i2;
            this.q[i3] = i6;
        }
        this.q[i] = -1;
        this.w--;
        this.v++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        t13 t13Var = this.x;
        if (t13Var != null) {
            return t13Var;
        }
        t13 t13Var2 = new t13(this, (byte) 1);
        this.x = t13Var2;
        return t13Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a = a(obj);
        Object[] objArr = this.p;
        if (objArr == null) {
            int length = this.o.length;
            if (length < 0) {
                kp.q("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.p = objArr;
        }
        if (a >= 0) {
            objArr[a] = obj2;
            return null;
        }
        int i = (-a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        f(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a = a(entry.getKey());
            Object[] objArr = this.p;
            if (objArr == null) {
                int length = this.o.length;
                if (length < 0) {
                    kp.q("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.p = objArr;
                }
            }
            if (a >= 0) {
                objArr[a] = entry.getValue();
            } else {
                int i = (-a) - 1;
                if (!x92.j(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int g = g(obj);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.p;
        objArr.getClass();
        Object obj2 = objArr[g];
        k(g);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb = new StringBuilder((this.w * 3) + 2);
        sb.append("{");
        int i = 0;
        o13 o13Var = new o13(this, (byte) (0 == true ? 1 : 0));
        while (o13Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            o13Var.d(sb);
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        u13 u13Var = this.y;
        if (u13Var != null) {
            return u13Var;
        }
        u13 u13Var2 = new u13(this, (byte) 0);
        this.y = u13Var2;
        return u13Var2;
    }

    public s13() {
        this(8);
    }
}
