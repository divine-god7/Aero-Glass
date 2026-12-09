package defpackage;

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class gh4 {
    public int[] o;
    public Object[] p;
    public int q;

    public gh4(int i) {
        this.o = i == 0 ? w70.a : new int[i];
        this.p = i == 0 ? w70.c : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.q * 2;
        Object[] objArr = this.p;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.q;
        if (i2 == 0) {
            return -1;
        }
        int m = w70.m(this.o, i2, i);
        if (m < 0 || x92.j(obj, this.p[m << 1])) {
            return m;
        }
        int i3 = m + 1;
        while (i3 < i2 && this.o[i3] == i) {
            if (x92.j(obj, this.p[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m - 1; i4 >= 0 && this.o[i4] == i; i4--) {
            if (x92.j(obj, this.p[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        int i = this.q;
        if (i > 0) {
            this.o = w70.a;
            this.p = w70.c;
            i = 0;
            this.q = 0;
        }
        if (i <= 0) {
            return;
        }
        kp.d();
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.q;
        if (i == 0) {
            return -1;
        }
        int m = w70.m(this.o, i, 0);
        if (m < 0 || this.p[m << 1] == null) {
            return m;
        }
        int i2 = m + 1;
        while (i2 < i && this.o[i2] == 0) {
            if (this.p[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m - 1; i3 >= 0 && this.o[i3] == 0; i3--) {
            if (this.p[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        if (i >= 0 && i < this.q) {
            return this.p[i << 1];
        }
        u26.c("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof gh4) {
                int i = this.q;
                if (i != ((gh4) obj).q) {
                    return false;
                }
                gh4 gh4Var = (gh4) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object e = e(i2);
                    Object h = h(i2);
                    Object obj2 = gh4Var.get(e);
                    if (h == null) {
                        if (obj2 != null || !gh4Var.containsKey(e)) {
                            return false;
                        }
                    } else if (!h.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.q != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.q;
            for (int i4 = 0; i4 < i3; i4++) {
                Object e2 = e(i4);
                Object h2 = h(i4);
                Object obj3 = ((Map) obj).get(e2);
                if (h2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(e2)) {
                        return false;
                    }
                } else if (!h2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.q)) {
            u26.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.p;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.o;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                aq.n0(iArr, iArr, i, i5, i2);
                Object[] objArr2 = this.p;
                aq.m0(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.p;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.o = Arrays.copyOf(iArr, i7);
            this.p = Arrays.copyOf(this.p, i7 << 1);
            if (i2 != this.q) {
                kp.d();
                return null;
            }
            if (i > 0) {
                aq.n0(iArr, this.o, 0, 0, i);
                aq.m0(0, 0, i3, objArr, this.p);
            }
            if (i < i4) {
                int i8 = i + 1;
                aq.n0(iArr, this.o, i, i8, i2);
                aq.m0(i3, i8 << 1, i2 << 1, objArr, this.p);
            }
        }
        if (i2 == this.q) {
            this.q = i4;
            return obj;
        }
        kp.d();
        return null;
    }

    public final Object g(int i, Object obj) {
        if (i < 0 || i >= this.q) {
            u26.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.p;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int c = c(obj);
        if (c >= 0) {
            return this.p[(c << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int c = c(obj);
        return c >= 0 ? this.p[(c << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        if (i >= 0 && i < this.q) {
            return this.p[(i << 1) + 1];
        }
        u26.c("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final int hashCode() {
        int[] iArr = this.o;
        Object[] objArr = this.p;
        int i = this.q;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final boolean isEmpty() {
        return this.q <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.q;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int b = obj != null ? b(hashCode, obj) : d();
        if (b >= 0) {
            int i2 = (b << 1) + 1;
            Object[] objArr = this.p;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~b;
        int[] iArr = this.o;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.o = Arrays.copyOf(iArr, i4);
            this.p = Arrays.copyOf(this.p, i4 << 1);
            if (i != this.q) {
                kp.d();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.o;
            int i5 = i3 + 1;
            aq.n0(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.p;
            aq.m0(i5 << 1, i3 << 1, this.q << 1, objArr2, objArr2);
        }
        int i6 = this.q;
        if (i == i6) {
            int[] iArr3 = this.o;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.p;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.q = i6 + 1;
                return null;
            }
        }
        kp.d();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int c = c(obj);
        if (c < 0 || !x92.j(obj2, h(c))) {
            return false;
        }
        f(c);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int c = c(obj);
        if (c < 0 || !x92.j(obj2, h(c))) {
            return false;
        }
        g(c, obj3);
        return true;
    }

    public final int size() {
        return this.q;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.q * 28);
        sb.append('{');
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object e = e(i2);
            if (e != sb) {
                sb.append(e);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object h = h(i2);
            if (h != sb) {
                sb.append(h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int c = c(obj);
        if (c >= 0) {
            return f(c);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int c = c(obj);
        if (c >= 0) {
            return g(c, obj2);
        }
        return null;
    }

    public gh4() {
        this(0);
    }
}
