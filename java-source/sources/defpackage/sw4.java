package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sw4 {
    public final String a;
    public final String b;
    public final long c;

    public sw4(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw4)) {
            return false;
        }
        sw4 sw4Var = (sw4) obj;
        return this.a.equals(sw4Var.a) && this.b.equals(sw4Var.b) && this.c == sw4Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + nt4.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("ThemeFile(path=", this.a, ", sha256=", this.b, ", bytes=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }
}
