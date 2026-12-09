package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fu1 implements nj1 {
    public final List a;

    public fu1(List list) {
        this.a = list;
        if (list.size() <= 6) {
            return;
        }
        kp.q("a glass group merges at most 6 shapes");
        throw null;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fu1) && this.a.equals(((fu1) obj).a) && ey0.b(32.0f, 32.0f);
    }

    public final int hashCode() {
        return Float.hashCode(32.0f) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GroupGeometry(shapes=" + this.a + ", smoothness=" + ey0.c(32.0f) + ")";
    }
}
