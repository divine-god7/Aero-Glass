package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sb3 {
    public final String a;
    public final String b;
    public final String c;
    public final tb3 d;

    public sb3(String str, String str2, String str3, tb3 tb3Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tb3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb3)) {
            return false;
        }
        sb3 sb3Var = (sb3) obj;
        return this.a.equals(sb3Var.a) && this.b.equals(sb3Var.b) && this.c.equals(sb3Var.c) && this.d == sb3Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + nt4.a(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder t = ru3.t("Notice(name=", this.a, ", module=", this.b, ", holder=");
        t.append(this.c);
        t.append(", license=");
        t.append(this.d);
        t.append(")");
        return t.toString();
    }
}
