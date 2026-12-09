package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kc4 {
    public static final jc4 Companion = new jc4();
    public static final yl2[] d = {null, null, e44.K(kp2.o, new sr3((byte) 5))};
    public final pc4 a;
    public final ky4 b;
    public final Map c;

    public /* synthetic */ kc4(int i, pc4 pc4Var, ky4 ky4Var, Map map) {
        if (1 != (i & 1)) {
            hy5.a(i, 1, ic4.a.c());
            throw null;
        }
        this.a = pc4Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ky4Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static kc4 a(kc4 kc4Var, pc4 pc4Var, ky4 ky4Var, Map map, int i) {
        if ((i & 1) != 0) {
            pc4Var = kc4Var.a;
        }
        if ((i & 2) != 0) {
            ky4Var = kc4Var.b;
        }
        if ((i & 4) != 0) {
            map = kc4Var.c;
        }
        kc4Var.getClass();
        pc4Var.getClass();
        return new kc4(pc4Var, ky4Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc4)) {
            return false;
        }
        kc4 kc4Var = (kc4) obj;
        return x92.j(this.a, kc4Var.a) && x92.j(this.b, kc4Var.b) && x92.j(this.c, kc4Var.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ky4 ky4Var = this.b;
        int hashCode2 = (hashCode + (ky4Var == null ? 0 : Long.hashCode(ky4Var.a))) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public kc4(pc4 pc4Var, ky4 ky4Var, Map map) {
        pc4Var.getClass();
        this.a = pc4Var;
        this.b = ky4Var;
        this.c = map;
    }
}
