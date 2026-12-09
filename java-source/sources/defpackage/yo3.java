package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yo3 extends r0 implements qp3 {
    public uo3 o;
    public y57 p = new y57((byte) 21);
    public q25 q;
    public Object r;
    public int s;
    public int t;
    public int u;

    public yo3(uo3 uo3Var) {
        this.o = uo3Var;
        this.q = uo3Var.o;
        this.u = uo3Var.p;
    }

    @Override // defpackage.r0
    public final int c() {
        return this.u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        q25 q25Var = q25.e;
        q25Var.getClass();
        f(q25Var);
        g(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.q.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.qp3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final uo3 build() {
        uo3 uo3Var = this.o;
        if (uo3Var != null) {
            return uo3Var;
        }
        uo3 uo3Var2 = new uo3(this.q, c());
        this.o = uo3Var2;
        this.p = new y57((byte) 21);
        return uo3Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.u != map.size()) {
            return false;
        }
        return map instanceof uo3 ? this.q.g(((uo3) obj).o, new nk3((byte) 5)) : map instanceof yo3 ? this.q.g(((yo3) obj).q, new nk3((byte) 6)) : map instanceof sp3 ? this.q.g(((sp3) obj).q.o, new nk3((byte) 7)) : map instanceof tp3 ? this.q.g(((tp3) obj).r.q, new nk3((byte) 8)) : super.equals(obj);
    }

    public final void f(q25 q25Var) {
        if (q25Var != this.q) {
            this.q = q25Var;
            this.o = null;
        }
    }

    public final void g(int i) {
        this.u = i;
        this.s++;
        this.t++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.q.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.r = null;
        f(this.q.n(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this));
        return this.r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return;
        }
        uo3 uo3Var = null;
        uo3 uo3Var2 = map instanceof uo3 ? (uo3) map : null;
        if (uo3Var2 == null) {
            yo3 yo3Var = map instanceof yo3 ? (yo3) map : null;
            if (yo3Var != null) {
                uo3Var = yo3Var.build();
            }
        } else {
            uo3Var = uo3Var2;
        }
        if (uo3Var == null) {
            super.putAll(map);
            return;
        }
        yr0 yr0Var = new yr0();
        yr0Var.a = 0;
        int c = c();
        q25 q25Var = this.q;
        q25 q25Var2 = uo3Var.o;
        q25Var2.getClass();
        f(q25Var.o(q25Var2, 0, yr0Var, this));
        int c2 = (uo3Var.c() + c) - yr0Var.a;
        if (c != c2) {
            g(c2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int c = c();
        q25 q = this.q.q(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (q == null) {
            q = q25.e;
            q.getClass();
        }
        f(q);
        return c != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        this.r = null;
        q25 p = this.q.p(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (p == null) {
            p = q25.e;
            p.getClass();
        }
        f(p);
        return this.r;
    }
}
