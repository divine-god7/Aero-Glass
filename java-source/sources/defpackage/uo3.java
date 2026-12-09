package defpackage;

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uo3 extends o0 implements rp3 {
    public static final uo3 q = new uo3(q25.e, 0);
    public final q25 o;
    public final int p;

    public uo3(q25 q25Var, int i) {
        q25Var.getClass();
        this.o = q25Var;
        this.p = i;
    }

    @Override // defpackage.o0
    public final Set a() {
        return new ip3(this, (byte) 0);
    }

    @Override // defpackage.o0
    public final Set b() {
        return new ip3(this, (byte) 1);
    }

    @Override // defpackage.o0
    public final int c() {
        return this.p;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.o.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.o0, java.util.Map
    public final boolean equals(Object obj) {
        byte b = 1;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.p != map.size()) {
            return false;
        }
        boolean z = map instanceof sp3;
        q25 q25Var = this.o;
        return z ? q25Var.g(((sp3) obj).q.o, new nk3(b)) : map instanceof tp3 ? q25Var.g(((tp3) obj).r.q, new nk3((byte) 2)) : map instanceof uo3 ? q25Var.g(((uo3) obj).o, new nk3((byte) 3)) : map instanceof yo3 ? q25Var.g(((yo3) obj).q, new nk3((byte) 4)) : super.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.o.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
