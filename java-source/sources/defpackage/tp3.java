package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tp3 extends r0 implements qp3 {
    public sp3 o;
    public Object p;
    public Object q;
    public final yo3 r;

    public tp3(sp3 sp3Var) {
        this.o = sp3Var;
        this.p = sp3Var.o;
        this.q = sp3Var.p;
        this.r = new yo3(sp3Var.q);
    }

    @Override // defpackage.r0
    public final Set a() {
        return new cp3(this, (byte) 1);
    }

    @Override // defpackage.r0
    public final Set b() {
        return new fp3(this, (byte) 1);
    }

    @Override // defpackage.qp3
    public final rp3 build() {
        sp3 sp3Var = this.o;
        if (sp3Var != null) {
            return sp3Var;
        }
        sp3 sp3Var2 = new sp3(this.p, this.q, this.r.build());
        this.o = sp3Var2;
        return sp3Var2;
    }

    @Override // defpackage.r0
    public final int c() {
        return this.r.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        yo3 yo3Var = this.r;
        if (!yo3Var.isEmpty()) {
            this.o = null;
        }
        yo3Var.clear();
        y57 y57Var = y57.r;
        this.p = y57Var;
        this.q = y57Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.r.containsKey(obj);
    }

    @Override // defpackage.r0
    public final Collection d() {
        return new u13(this, (byte) 3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        yo3 yo3Var = this.r;
        Map map = (Map) obj;
        if (yo3Var.c() != map.size()) {
            return false;
        }
        return map instanceof sp3 ? yo3Var.q.g(((sp3) obj).q.o, new nk3((byte) 13)) : map instanceof tp3 ? yo3Var.q.g(((tp3) obj).r.q, new nk3((byte) 14)) : map instanceof uo3 ? yo3Var.q.g(((uo3) obj).o, new nk3((byte) 15)) : map instanceof yo3 ? yo3Var.q.g(((yo3) obj).q, new nk3((byte) 16)) : super.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        ls2 ls2Var = (ls2) this.r.get(obj);
        if (ls2Var != null) {
            return ls2Var.a;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        y57 y57Var = y57.r;
        yo3 yo3Var = this.r;
        ls2 ls2Var = (ls2) yo3Var.get(obj);
        if (ls2Var != null) {
            Object obj3 = ls2Var.a;
            if (obj3 == obj2) {
                return obj2;
            }
            this.o = null;
            yo3Var.put(obj, new ls2(obj2, ls2Var.b, ls2Var.c));
            return obj3;
        }
        this.o = null;
        if (isEmpty()) {
            this.p = obj;
            this.q = obj;
            yo3Var.put(obj, new ls2(obj2, y57Var, y57Var));
            return null;
        }
        Object obj4 = this.q;
        Object obj5 = yo3Var.get(obj4);
        obj5.getClass();
        ls2 ls2Var2 = (ls2) obj5;
        yo3Var.put(obj4, new ls2(ls2Var2.a, ls2Var2.b, obj));
        yo3Var.put(obj, new ls2(obj2, obj4, y57Var));
        this.q = obj;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        yo3 yo3Var = this.r;
        ls2 ls2Var = (ls2) yo3Var.remove(obj);
        if (ls2Var == null) {
            return null;
        }
        Object obj2 = ls2Var.c;
        Object obj3 = ls2Var.b;
        this.o = null;
        y57 y57Var = y57.r;
        if (obj3 != y57Var) {
            Object obj4 = yo3Var.get(obj3);
            obj4.getClass();
            ls2 ls2Var2 = (ls2) obj4;
            yo3Var.put(obj3, new ls2(ls2Var2.a, ls2Var2.b, obj2));
        } else {
            this.p = obj2;
        }
        if (obj2 != y57Var) {
            Object obj5 = yo3Var.get(obj2);
            obj5.getClass();
            ls2 ls2Var3 = (ls2) obj5;
            yo3Var.put(obj2, new ls2(ls2Var3.a, obj3, ls2Var3.c));
        } else {
            this.q = obj3;
        }
        return ls2Var.a;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        ls2 ls2Var = (ls2) this.r.get(obj);
        if (ls2Var == null || !x92.j(ls2Var.a, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
