package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cw4 {
    public final long a;
    public final long b;

    public cw4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw4)) {
            return false;
        }
        cw4 cw4Var = (cw4) obj;
        long j = cw4Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && g45.a(this.b, cw4Var.b);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.p("SelectionColors(selectionHandleColor=", b80.h(this.a), ", selectionBackgroundColor=", b80.h(this.b), ")");
    }
}
