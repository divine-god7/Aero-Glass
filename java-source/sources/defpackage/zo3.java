package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class zo3 extends r0 implements Map, xc2 {
    public vo3 o;
    public za6 p = new za6(17);
    public r25 q;
    public Object r;
    public int s;
    public int t;

    public zo3(vo3 vo3Var) {
        this.o = vo3Var;
        this.q = vo3Var.o;
        this.t = vo3Var.p;
    }

    @Override // defpackage.r0
    public final Set a() {
        return new dp3(this, (byte) 0);
    }

    @Override // defpackage.r0
    public final Set b() {
        return new dp3(this, (byte) 1);
    }

    @Override // defpackage.r0
    public final int c() {
        return this.t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.q = r25.e;
        g(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.q.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.r0
    public final Collection d() {
        return new u13(this, (byte) 2);
    }

    /* renamed from: e */
    public vo3 f() {
        r25 r25Var = this.q;
        vo3 vo3Var = this.o;
        if (r25Var != vo3Var.o) {
            this.p = new za6((byte) 17);
            vo3Var = new vo3(this.q, this.t);
        }
        this.o = vo3Var;
        return vo3Var;
    }

    public /* bridge */ vo3 f() {
        return f();
    }

    public final void g(int i) {
        this.t = i;
        this.s++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.q.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.r = null;
        this.q = this.q.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        vo3 vo3Var = null;
        vo3 vo3Var2 = map instanceof vo3 ? (vo3) map : null;
        if (vo3Var2 == null) {
            zo3 zo3Var = map instanceof zo3 ? (zo3) map : null;
            if (zo3Var != null) {
                vo3Var = zo3Var.f();
            }
        } else {
            vo3Var = vo3Var2;
        }
        if (vo3Var == null) {
            super.putAll(map);
            return;
        }
        zr0 zr0Var = new zr0();
        zr0Var.a = 0;
        int i = this.t;
        this.q = this.q.m(vo3Var.o, 0, zr0Var, this);
        int i2 = (vo3Var.p + i) - zr0Var.a;
        if (i != i2) {
            g(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.t;
        r25 o = this.q.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (o == null) {
            o = r25.e;
        }
        this.q = o;
        return i != this.t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.r = null;
        r25 n = this.q.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (n == null) {
            n = r25.e;
        }
        this.q = n;
        return this.r;
    }
}
