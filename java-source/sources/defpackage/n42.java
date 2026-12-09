package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n42 {
    public final boolean a;
    public final int b;
    public final int c;
    public final m42 d;
    public final String e;
    public final n32 f;
    public final boolean g;
    public final int h;
    public final boolean i;

    public n42(boolean z, int i, int i2, m42 m42Var, String str, n32 n32Var, boolean z2, int i3, boolean z3) {
        m42Var.getClass();
        n32Var.getClass();
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = m42Var;
        this.e = str;
        this.f = n32Var;
        this.g = z2;
        this.h = i3;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n42)) {
            return false;
        }
        n42 n42Var = (n42) obj;
        return this.a == n42Var.a && this.b == n42Var.b && this.c == n42Var.c && this.d == n42Var.d && x92.j(this.e, n42Var.e) && this.f == n42Var.f && this.g == n42Var.g && this.h == n42Var.h && this.i == n42Var.i;
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ru3.c(this.c, ru3.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31)) * 31;
        String str = this.e;
        return Boolean.hashCode(this.i) + ru3.c(this.h, yk2.c((this.f.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IconStyle(themed=");
        sb.append(this.a);
        sb.append(", themeBackground=");
        sb.append(this.b);
        sb.append(", themeForeground=");
        sb.append(this.c);
        sb.append(", shape=");
        sb.append(this.d);
        sb.append(", pack=");
        sb.append(this.e);
        sb.append(", appearance=");
        sb.append(this.f);
        sb.append(", darkVariant=");
        sb.append(this.g);
        sb.append(", tint=");
        sb.append(this.h);
        sb.append(", glassEdge=");
        return yk2.g(sb, this.i, ")");
    }

    public /* synthetic */ n42() {
        this(false, -1, -16777216, m42.o, null, n32.o, false, -13406748, true);
    }
}
