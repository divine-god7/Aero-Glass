package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t23 extends AbstractMap implements ConcurrentMap, Serializable {
    public static final /* synthetic */ int x = 0;
    public final transient int o;
    public final transient int p;
    public final transient h23[] q;
    public final int r = Math.min(4, 65536);
    public final xv6 s;
    public final transient g23 t;
    public transient e23 u;
    public transient o23 v;
    public transient e23 w;

    public t23(c23 c23Var, g23 g23Var) {
        xv6 xv6Var = (xv6) c23Var.q;
        k23 k23Var = (j23) c23Var.p;
        this.s = xv6Var == null ? (k23Var == null ? k23.o : k23Var).a() : xv6Var;
        this.t = g23Var;
        int min = Math.min(16, 1073741824);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.r) {
            i3++;
            i4 <<= 1;
        }
        this.p = 32 - i3;
        this.o = i4 - 1;
        this.q = new h23[i4];
        int i5 = min / i4;
        while (i2 < (i4 * i5 < min ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            h23[] h23VarArr = this.q;
            if (i >= h23VarArr.length) {
                return;
            }
            h23VarArr[i] = this.t.g(this, i2);
            i++;
        }
    }

    public final int a(Object obj) {
        int b = this.s.b(obj);
        int i = b + ((b << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return (i5 >>> 16) ^ i5;
    }

    public final h23 b(int i) {
        return this.q[(i >>> this.p) & this.o];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (h23 h23Var : this.q) {
            if (h23Var.p != 0) {
                h23Var.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = h23Var.s;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    h23Var.c();
                    h23Var.t.set(0);
                    h23Var.q++;
                    h23Var.p = 0;
                    h23Var.unlock();
                } catch (Throwable th) {
                    h23Var.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int a = a(obj);
        h23 b = b(a);
        b.getClass();
        try {
            if (b.p != 0) {
                return b.b(a, obj) != null;
            }
            return false;
        } finally {
            b.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        b23 b23Var;
        if (obj != null) {
            h23[] h23VarArr = this.q;
            long j = -1;
            int i = 0;
            while (i < 3) {
                long j2 = 0;
                for (h23 h23Var : h23VarArr) {
                    int i2 = h23Var.p;
                    AtomicReferenceArray atomicReferenceArray = h23Var.s;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        for (f23 f23Var = (f23) atomicReferenceArray.get(i3); f23Var != null; f23Var = f23Var.a()) {
                            if (f23Var.getKey() == null) {
                                h23Var.k();
                                b23Var = null;
                            } else {
                                b23Var = b23.o;
                            }
                            if (b23Var != null) {
                                this.t.getClass();
                                if (obj == b23Var ? true : obj.equals(b23Var)) {
                                    return true;
                                }
                            }
                        }
                    }
                    j2 += h23Var.q;
                }
                if (j2 == j) {
                    return false;
                }
                i++;
                j = j2;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        e23 e23Var = this.w;
        if (e23Var != null) {
            return e23Var;
        }
        e23 e23Var2 = new e23(this, (byte) 0);
        this.w = e23Var2;
        return e23Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int a = a(obj);
        h23 b = b(a);
        b.getClass();
        try {
            if (b.b(a, obj) == null) {
                return null;
            }
            return b23.o;
        } finally {
            b.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        h23[] h23VarArr = this.q;
        long j = 0;
        for (int i = 0; i < h23VarArr.length; i++) {
            if (h23VarArr[i].p != 0) {
                return false;
            }
            j += h23VarArr[i].q;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < h23VarArr.length; i2++) {
            if (h23VarArr[i2].p != 0) {
                return false;
            }
            j -= h23VarArr[i2].q;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        e23 e23Var = this.u;
        if (e23Var != null) {
            return e23Var;
        }
        e23 e23Var2 = new e23(this, (byte) 1);
        this.u = e23Var2;
        return e23Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int a = a(obj);
        return b(a).f(a, obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int a = a(obj);
        return b(a).f(a, obj, obj2, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int a = a(obj);
        h23 b = b(a);
        b.lock();
        try {
            b.h();
            AtomicReferenceArray atomicReferenceArray = b.s;
            int length = (atomicReferenceArray.length() - 1) & a;
            f23 f23Var = (f23) atomicReferenceArray.get(length);
            for (f23 f23Var2 = f23Var; f23Var2 != null; f23Var2 = f23Var2.a()) {
                Object key = f23Var2.getKey();
                if (f23Var2.b() == a && key != null && b.o.s.c(obj, key)) {
                    b23 b23Var = b23.o;
                    b.o.t.getClass();
                    if (!(obj2 == b23Var ? true : obj2.equals(b23Var))) {
                        return false;
                    }
                    b.q++;
                    f23 g = b.g(f23Var, f23Var2);
                    int i = b.p - 1;
                    atomicReferenceArray.set(length, g);
                    b.p = i;
                    return true;
                }
            }
            return false;
        } finally {
            b.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int a = a(obj);
        h23 b = b(a);
        b.lock();
        try {
            b.h();
            AtomicReferenceArray atomicReferenceArray = b.s;
            for (f23 f23Var = (f23) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & a); f23Var != null; f23Var = f23Var.a()) {
                Object key = f23Var.getKey();
                if (f23Var.b() == a && key != null && b.o.s.c(obj, key)) {
                    b23 b23Var = b23.o;
                    b.o.t.getClass();
                    if (!(obj2 == b23Var ? true : obj2.equals(b23Var))) {
                        return false;
                    }
                    b.q++;
                    b.j(f23Var, obj3);
                    return true;
                }
            }
            return false;
        } finally {
            b.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j = 0;
        for (int i = 0; i < this.q.length; i++) {
            j += r5[i].p;
        }
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        o23 o23Var = this.v;
        if (o23Var != null) {
            return o23Var;
        }
        o23 o23Var2 = new o23(this, (byte) 0);
        this.v = o23Var2;
        return o23Var2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int a = a(obj);
        h23 b = b(a);
        b.lock();
        try {
            b.h();
            for (f23 f23Var = (f23) b.s.get((r1.length() - 1) & a); f23Var != null; f23Var = f23Var.a()) {
                Object key = f23Var.getKey();
                if (f23Var.b() == a && key != null && b.o.s.c(obj, key)) {
                    b23 b23Var = b23.o;
                    b.q++;
                    b.j(f23Var, obj2);
                    return b23Var;
                }
            }
            b.unlock();
            return null;
        } finally {
            b.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int a = a(obj);
        h23 b = b(a);
        b.lock();
        try {
            b.h();
            AtomicReferenceArray atomicReferenceArray = b.s;
            int length = (atomicReferenceArray.length() - 1) & a;
            f23 f23Var = (f23) atomicReferenceArray.get(length);
            for (f23 f23Var2 = f23Var; f23Var2 != null; f23Var2 = f23Var2.a()) {
                Object key = f23Var2.getKey();
                if (f23Var2.b() == a && key != null && b.o.s.c(obj, key)) {
                    b23 b23Var = b23.o;
                    b.q++;
                    f23 g = b.g(f23Var, f23Var2);
                    int i = b.p - 1;
                    atomicReferenceArray.set(length, g);
                    b.p = i;
                    return b23Var;
                }
            }
            return null;
        } finally {
            b.unlock();
        }
    }
}
