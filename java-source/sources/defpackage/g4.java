package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g4 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final zf1 d;

    public g4(String str, boolean z, zf1 zf1Var, int i) {
        boolean z2 = (i & 2) == 0;
        z = (i & 4) != 0 ? false : z;
        str.getClass();
        zf1Var.getClass();
        this.a = str;
        this.b = z2;
        this.c = z;
        this.d = zf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return x92.j(this.a, g4Var.a) && this.b == g4Var.b && this.c == g4Var.c && x92.j(this.d, g4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + yk2.c(yk2.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "AlertAction(label=" + this.a + ", cancel=" + this.b + ", destructive=" + this.c + ", onClick=" + this.d + ")";
    }
}
