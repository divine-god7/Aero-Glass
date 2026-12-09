package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uj4 implements qn4, Map, xc2 {
    public tj4 o;
    public final fj4 p;
    public final fj4 q;
    public final fj4 r;

    public uj4() {
        vo3 vo3Var = vo3.q;
        xi4 h = ej4.h();
        tj4 tj4Var = new tj4(h.g(), vo3Var);
        if (!(h instanceof ws1)) {
            tj4Var.b = new tj4(1L, vo3Var);
        }
        this.o = tj4Var;
        this.p = new fj4(this, (byte) 0);
        this.q = new fj4(this, (byte) 1);
        this.r = new fj4(this, (byte) 2);
    }

    public static boolean a(tj4 tj4Var, int i, vo3 vo3Var) {
        boolean z;
        synchronized (tf6.a) {
            int i2 = tj4Var.d;
            if (i2 == i) {
                tj4Var.c = vo3Var;
                z = true;
                tj4Var.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.qn4
    public final sn4 b() {
        return this.o;
    }

    public final tj4 c() {
        return (tj4) ej4.s(this.o, this);
    }

    @Override // java.util.Map
    public final void clear() {
        xi4 h;
        vo3 vo3Var = ((tj4) ej4.f(this.o)).c;
        vo3 vo3Var2 = vo3.q;
        if (vo3Var2 != vo3Var) {
            tj4 tj4Var = this.o;
            synchronized (ej4.c) {
                h = ej4.h();
                tj4 tj4Var2 = (tj4) ej4.w(tj4Var, this, h);
                synchronized (tf6.a) {
                    tj4Var2.c = vo3Var2;
                    tj4Var2.d++;
                }
            }
            ej4.l(h, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return c().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return c().c.containsValue(obj);
    }

    @Override // defpackage.qn4
    public final void e(sn4 sn4Var) {
        this.o = (tj4) sn4Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.p;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return c().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return c().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.q;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        vo3 vo3Var;
        int i;
        Object put;
        xi4 h;
        boolean a;
        do {
            synchronized (tf6.a) {
                tj4 tj4Var = (tj4) ej4.f(this.o);
                vo3Var = tj4Var.c;
                i = tj4Var.d;
            }
            vo3Var.getClass();
            zo3 f = vo3Var.f();
            put = f.put(obj, obj2);
            vo3 f2 = f.f();
            if (x92.j(f2, vo3Var)) {
                break;
            }
            tj4 tj4Var2 = this.o;
            synchronized (ej4.c) {
                h = ej4.h();
                a = a((tj4) ej4.w(tj4Var2, this, h), i, f2);
            }
            ej4.l(h, this);
        } while (!a);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        vo3 vo3Var;
        int i;
        xi4 h;
        boolean a;
        do {
            synchronized (tf6.a) {
                tj4 tj4Var = (tj4) ej4.f(this.o);
                vo3Var = tj4Var.c;
                i = tj4Var.d;
            }
            vo3Var.getClass();
            zo3 f = vo3Var.f();
            f.putAll(map);
            vo3 f2 = f.f();
            if (x92.j(f2, vo3Var)) {
                return;
            }
            tj4 tj4Var2 = this.o;
            synchronized (ej4.c) {
                h = ej4.h();
                a = a((tj4) ej4.w(tj4Var2, this, h), i, f2);
            }
            ej4.l(h, this);
        } while (!a);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        vo3 vo3Var;
        int i;
        V remove;
        xi4 h;
        boolean a;
        do {
            synchronized (tf6.a) {
                tj4 tj4Var = (tj4) ej4.f(this.o);
                vo3Var = tj4Var.c;
                i = tj4Var.d;
            }
            vo3Var.getClass();
            zo3 f = vo3Var.f();
            remove = f.remove(obj);
            vo3 f2 = f.f();
            if (x92.j(f2, vo3Var)) {
                break;
            }
            tj4 tj4Var2 = this.o;
            synchronized (ej4.c) {
                h = ej4.h();
                a = a((tj4) ej4.w(tj4Var2, this, h), i, f2);
            }
            ej4.l(h, this);
        } while (!a);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        return c().c.c();
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((tj4) ej4.f(this.o)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.r;
    }
}
