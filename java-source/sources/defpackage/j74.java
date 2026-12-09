package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j74 {
    public static final j74 d;
    public final long a;
    public final List b;
    public final List c;

    static {
        s31 s31Var = s31.o;
        d = new j74(0L, s31Var, s31Var);
    }

    public j74(long j, List list, List list2) {
        list2.getClass();
        this.a = j;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j74)) {
            return false;
        }
        j74 j74Var = (j74) obj;
        return this.a == j74Var.a && this.b.equals(j74Var.b) && x92.j(this.c, j74Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + yk2.e(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "ScreenTimeToday(totalMillis=" + this.a + ", apps=" + this.b + ", hours=" + this.c + ")";
    }
}
