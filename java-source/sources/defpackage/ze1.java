package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ze1 {
    public final long a;
    public final String b;
    public final String c;

    public ze1(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze1)) {
            return false;
        }
        ze1 ze1Var = (ze1) obj;
        return this.a == ze1Var.a && this.b.equals(ze1Var.b) && this.c.equals(ze1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + nt4.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoundContact(id=");
        sb.append(this.a);
        sb.append(", lookupKey=");
        sb.append(this.b);
        return yk2.f(sb, ", name=", this.c, ")");
    }
}
