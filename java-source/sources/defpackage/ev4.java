package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ev4 {
    public static final ev4 c = new ev4(wn4.f(0), wn4.f(0));
    public final long a;
    public final long b;

    public ev4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev4)) {
            return false;
        }
        ev4 ev4Var = (ev4) obj;
        return lw4.a(this.a, ev4Var.a) && lw4.a(this.b, ev4Var.b);
    }

    public final int hashCode() {
        mw4[] mw4VarArr = lw4.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.p("TextIndent(firstLine=", lw4.e(this.a), ", restLine=", lw4.e(this.b), ")");
    }
}
