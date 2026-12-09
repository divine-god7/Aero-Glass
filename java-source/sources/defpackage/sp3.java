package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sp3 extends o0 implements rp3 {
    public static final sp3 r;
    public final Object o;
    public final Object p;
    public final uo3 q;

    static {
        y57 y57Var = y57.r;
        uo3 uo3Var = uo3.q;
        uo3Var.getClass();
        r = new sp3(y57Var, y57Var, uo3Var);
    }

    public sp3(Object obj, Object obj2, uo3 uo3Var) {
        this.o = obj;
        this.p = obj2;
        this.q = uo3Var;
    }

    @Override // defpackage.o0
    public final Set a() {
        return new wp3(this, (byte) 0);
    }

    @Override // defpackage.o0
    public final Set b() {
        return new wp3(this, (byte) 1);
    }

    @Override // defpackage.o0
    public final int c() {
        return this.q.c();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // defpackage.o0
    public final Collection d() {
        return new op3(this, (byte) 2);
    }

    @Override // defpackage.o0, java.util.Map
    public final boolean equals(Object obj) {
        uo3 uo3Var = this.q;
        q25 q25Var = uo3Var.o;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (uo3Var.c() != map.size()) {
            return false;
        }
        return map instanceof sp3 ? q25Var.g(((sp3) obj).q.o, new nk3((byte) 9)) : map instanceof tp3 ? q25Var.g(((tp3) obj).r.q, new nk3((byte) 10)) : map instanceof uo3 ? q25Var.g(((uo3) obj).o, new nk3((byte) 11)) : map instanceof yo3 ? q25Var.g(((yo3) obj).q, new nk3((byte) 12)) : super.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        ls2 ls2Var = (ls2) this.q.get(obj);
        if (ls2Var != null) {
            return ls2Var.a;
        }
        return null;
    }
}
