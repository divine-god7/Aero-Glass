package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zv5 extends AbstractMap implements Serializable {
    public static final Object x = new Object();
    public transient Object o;
    public transient int[] p;
    public transient Object[] q;
    public transient Object[] r;
    public transient int s = Math.min(Math.max(12, 1), 1073741823);
    public transient int t;
    public transient pr5 u;
    public transient pr5 v;
    public transient o23 w;

    public final Map a() {
        Object obj = this.o;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void b(int i, int i2) {
        Object obj = this.o;
        obj.getClass();
        int[] iArr = this.p;
        iArr.getClass();
        Object[] objArr = this.q;
        objArr.getClass();
        Object[] objArr2 = this.r;
        objArr2.getClass();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArr[i3];
        objArr[i] = obj2;
        objArr2[i] = objArr2[i3];
        objArr[i3] = null;
        objArr2[i3] = null;
        iArr[i] = iArr[i3];
        iArr[i3] = 0;
        int b = hq6.b(obj2) & i2;
        int e = eq6.e(b, obj);
        if (e == size) {
            eq6.g(b, i4, obj);
            return;
        }
        while (true) {
            int i5 = e - 1;
            int i6 = iArr[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArr[i5] = ((~i2) & i6) | (i4 & i2);
                return;
            }
            e = i7;
        }
    }

    public final boolean c() {
        return this.o == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (c()) {
            return;
        }
        this.s += 32;
        Map a = a();
        if (a != null) {
            this.s = Math.min(Math.max(size(), 3), 1073741823);
            a.clear();
            this.o = null;
            this.t = 0;
            return;
        }
        Object[] objArr = this.q;
        objArr.getClass();
        Arrays.fill(objArr, 0, this.t, (Object) null);
        Object[] objArr2 = this.r;
        objArr2.getClass();
        Arrays.fill(objArr2, 0, this.t, (Object) null);
        Object obj = this.o;
        obj.getClass();
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        int[] iArr = this.p;
        iArr.getClass();
        Arrays.fill(iArr, 0, this.t, 0);
        this.t = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map a = a();
        return a != null ? a.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map a = a();
        if (a != null) {
            return a.containsValue(obj);
        }
        for (int i = 0; i < this.t; i++) {
            Object[] objArr = this.r;
            objArr.getClass();
            if (er6.b(obj, objArr[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.s & 31)) - 1;
    }

    public final int e(Object obj) {
        if (c()) {
            return -1;
        }
        int b = hq6.b(obj);
        int d = d();
        Object obj2 = this.o;
        obj2.getClass();
        int e = eq6.e(b & d, obj2);
        if (e != 0) {
            int i = ~d;
            int i2 = b & i;
            do {
                int i3 = e - 1;
                int[] iArr = this.p;
                iArr.getClass();
                int i4 = iArr[i3];
                if ((i4 & i) == i2) {
                    Object[] objArr = this.q;
                    objArr.getClass();
                    if (er6.b(obj, objArr[i3])) {
                        return i3;
                    }
                }
                e = i4 & d;
            } while (e != 0);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        pr5 pr5Var = this.v;
        if (pr5Var != null) {
            return pr5Var;
        }
        pr5 pr5Var2 = new pr5(this, (byte) 0);
        this.v = pr5Var2;
        return pr5Var2;
    }

    public final int f(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object f = eq6.f(i2);
        if (i4 != 0) {
            eq6.g(i3 & i5, i4 + 1, f);
        }
        Object obj = this.o;
        obj.getClass();
        int[] iArr = this.p;
        iArr.getClass();
        for (int i6 = 0; i6 <= i; i6++) {
            int e = eq6.e(i6, obj);
            while (e != 0) {
                int i7 = e - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int e2 = eq6.e(i10, f);
                eq6.g(i10, e, f);
                iArr[i7] = ((~i5) & i9) | (e2 & i5);
                e = i8 & i;
            }
        }
        this.o = f;
        this.s = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.s & (-32));
        return i5;
    }

    public final Object g(Object obj) {
        if (!c()) {
            int d = d();
            Object obj2 = this.o;
            obj2.getClass();
            int[] iArr = this.p;
            iArr.getClass();
            Object[] objArr = this.q;
            objArr.getClass();
            int d2 = eq6.d(obj, null, d, obj2, iArr, objArr, null);
            if (d2 != -1) {
                Object[] objArr2 = this.r;
                objArr2.getClass();
                Object obj3 = objArr2[d2];
                b(d2, d);
                this.t--;
                this.s += 32;
                return obj3;
            }
        }
        return x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map a = a();
        if (a != null) {
            return a.get(obj);
        }
        int e = e(obj);
        if (e == -1) {
            return null;
        }
        Object[] objArr = this.r;
        objArr.getClass();
        return objArr[e];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        pr5 pr5Var = this.u;
        if (pr5Var != null) {
            return pr5Var;
        }
        pr5 pr5Var2 = new pr5(this, (byte) 1);
        this.u = pr5Var2;
        return pr5Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 32;
        if (c()) {
            if (!c()) {
                kp.w("Arrays already allocated");
                return null;
            }
            int i3 = this.s;
            int max = Math.max(i3 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.o = eq6.f(max2);
            this.s = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.s & (-32));
            this.p = new int[i3];
            this.q = new Object[i3];
            this.r = new Object[i3];
        }
        Map a = a();
        if (a != null) {
            return a.put(obj, obj2);
        }
        int[] iArr = this.p;
        iArr.getClass();
        Object[] objArr = this.q;
        objArr.getClass();
        Object[] objArr2 = this.r;
        objArr2.getClass();
        int i4 = this.t;
        int i5 = i4 + 1;
        int b = hq6.b(obj);
        int d = d();
        int i6 = b & d;
        Object obj3 = this.o;
        obj3.getClass();
        int e = eq6.e(i6, obj3);
        if (e == 0) {
            if (i5 > d) {
                d = f(d, (d + 1) * (d < 32 ? 4 : 2), b, i4);
            } else {
                Object obj4 = this.o;
                obj4.getClass();
                eq6.g(i6, i5, obj4);
            }
            i = 1;
        } else {
            int i7 = ~d;
            int i8 = b & i7;
            int i9 = 0;
            while (true) {
                int i10 = e - 1;
                int i11 = iArr[i10];
                i = 1;
                int i12 = i11 & i7;
                int i13 = i2;
                if (i12 == i8 && er6.b(obj, objArr[i10])) {
                    Object obj5 = objArr2[i10];
                    objArr2[i10] = obj2;
                    return obj5;
                }
                int i14 = i11 & d;
                int i15 = i9 + 1;
                if (i14 != 0) {
                    e = i14;
                    i9 = i15;
                    i2 = i13;
                } else {
                    if (i15 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(d() + 1, 1.0f);
                        int i16 = isEmpty() ? -1 : 0;
                        while (i16 >= 0) {
                            Object[] objArr3 = this.q;
                            objArr3.getClass();
                            Object obj6 = objArr3[i16];
                            Object[] objArr4 = this.r;
                            objArr4.getClass();
                            linkedHashMap.put(obj6, objArr4[i16]);
                            int i17 = i16 + 1;
                            i16 = i17 < this.t ? i17 : -1;
                        }
                        this.o = linkedHashMap;
                        this.p = null;
                        this.q = null;
                        this.r = null;
                        this.s += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i5 > d) {
                        d = f(d, (d + 1) * (d < i13 ? 4 : 2), b, i4);
                    } else {
                        iArr[i10] = (i5 & d) | i12;
                    }
                }
            }
        }
        int[] iArr2 = this.p;
        iArr2.getClass();
        int length = iArr2.length;
        if (i5 > length) {
            int i18 = i;
            int min = Math.min(1073741823, (Math.max(i18, length >>> 1) + length) | i18);
            if (min != length) {
                int[] iArr3 = this.p;
                iArr3.getClass();
                this.p = Arrays.copyOf(iArr3, min);
                Object[] objArr5 = this.q;
                objArr5.getClass();
                this.q = Arrays.copyOf(objArr5, min);
                Object[] objArr6 = this.r;
                objArr6.getClass();
                this.r = Arrays.copyOf(objArr6, min);
            }
        }
        int i19 = (~d) & b;
        int[] iArr4 = this.p;
        iArr4.getClass();
        iArr4[i4] = i19;
        Object[] objArr7 = this.q;
        objArr7.getClass();
        objArr7[i4] = obj;
        Object[] objArr8 = this.r;
        objArr8.getClass();
        objArr8[i4] = obj2;
        this.t = i5;
        this.s += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map a = a();
        if (a != null) {
            return a.remove(obj);
        }
        Object g = g(obj);
        if (g == x) {
            return null;
        }
        return g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map a = a();
        return a != null ? a.size() : this.t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        o23 o23Var = this.w;
        if (o23Var != null) {
            return o23Var;
        }
        o23 o23Var2 = new o23(this, (byte) 1);
        this.w = o23Var2;
        return o23Var2;
    }
}
