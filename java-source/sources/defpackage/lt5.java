package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lt5 extends AbstractMap {
    public volatile sp r;
    public boolean q = false;
    public Object[] o = null;
    public int p = 0;

    public final kt5 a() {
        if (this.p <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        ge.q(this.o[0]);
        return null;
    }

    public final void b(int i) {
        int length;
        Object[] objArr = this.o;
        if (objArr == null || (length = objArr.length) == 0) {
            this.o = new Object[Math.max(16, i)];
            return;
        }
        if (i > length) {
            int length2 = objArr.length;
            int i2 = length2 + (length2 >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if ((-2147483639) + i > 0) {
                i = 2147483639;
            }
            this.o = Arrays.copyOf(objArr, i);
        }
    }

    public final void c() {
        int i = this.p - 1;
        if (i < 0) {
            return;
        }
        ge.q(this.o[i >>> 1]);
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        d();
        if (this.p != 0) {
            this.o = null;
            this.p = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            c();
            return false;
        }
        kp.x();
        return false;
    }

    public final void d() {
        if (this.q) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.r == null) {
            this.r = new sp(this, (byte) 3);
        }
        return this.r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt5)) {
            return super.equals(obj);
        }
        lt5 lt5Var = (lt5) obj;
        int i = this.p;
        if (i == lt5Var.p) {
            Object[] objArr = this.o;
            Object[] objArr2 = lt5Var.o;
            for (int i2 = 0; i2 < i; i2++) {
                if (objArr[i2].equals(objArr2[i2])) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            c();
            return null;
        }
        kp.x();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.p;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += this.o[i3].hashCode();
        }
        return i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.p == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        d();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        d();
        boolean z = map instanceof lt5;
        int i = this.p;
        if (z) {
            lt5 lt5Var = (lt5) map;
            b(i + lt5Var.p);
            int i2 = this.p;
            if (i2 < lt5Var.p + i2) {
                throw ge.g(lt5Var.o[0]);
            }
            return;
        }
        b(map.size() + i);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                kp.x();
            } else {
                entry.getValue();
                d();
                throw null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        d();
        if (obj == null) {
            c();
            return null;
        }
        kp.x();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.p;
    }
}
