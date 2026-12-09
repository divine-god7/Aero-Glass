package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tg3 {
    public final bz4 a;
    public final String b;
    public final vy3 c;

    public tg3(bz4 bz4Var, String str, vy3 vy3Var) {
        this.a = bz4Var;
        this.b = str;
        this.c = vy3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg3)) {
            return false;
        }
        tg3 tg3Var = (tg3) obj;
        return this.a == tg3Var.a && x92.j(this.b, tg3Var.b) && x92.j(this.c, tg3Var.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        vy3 vy3Var = this.c;
        return hashCode2 + (vy3Var != null ? vy3Var.hashCode() : 0);
    }

    public final String toString() {
        return "Opened(collection=" + this.a + ", tip=" + this.b + ", from=" + this.c + ")";
    }
}
