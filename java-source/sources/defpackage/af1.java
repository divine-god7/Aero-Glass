package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class af1 {
    public final String a;
    public final uk b;
    public final String c;
    public final String d;

    public af1(String str, uk ukVar, String str2, String str3) {
        this.a = str;
        this.b = ukVar;
        this.c = str2;
        this.d = str3;
    }

    public static af1 a(af1 af1Var, String str) {
        return new af1(af1Var.a, af1Var.b, af1Var.c, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af1)) {
            return false;
        }
        af1 af1Var = (af1) obj;
        return this.a.equals(af1Var.a) && this.b.equals(af1Var.b) && this.c.equals(af1Var.c) && this.d.equals(af1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + nt4.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoundShortcut(id=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", label=");
        return ge.j(sb, this.c, ", appLabel=", this.d, ")");
    }
}
