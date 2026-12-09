package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ic5 {
    public final fd5 a;
    public final String b;
    public final ld5 c;
    public final String d;
    public final id5 e;
    public final boolean f;

    public ic5(fd5 fd5Var, String str, ld5 ld5Var, String str2, id5 id5Var, boolean z) {
        id5Var.getClass();
        this.a = fd5Var;
        this.b = str;
        this.c = ld5Var;
        this.d = str2;
        this.e = id5Var;
        this.f = z;
    }

    public final String a() {
        return this.b;
    }

    public final fd5 b() {
        return this.a;
    }

    public final id5 c() {
        return this.e;
    }

    public final ld5 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic5)) {
            return false;
        }
        ic5 ic5Var = (ic5) obj;
        return x92.j(this.a, ic5Var.a) && x92.j(this.b, ic5Var.b) && x92.j(this.c, ic5Var.c) && x92.j(this.d, ic5Var.d) && this.e == ic5Var.e && this.f == ic5Var.f;
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + nt4.a(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "WidgetInfo(provider=" + this.a + ", label=" + this.b + ", size=" + this.c + ", description=" + this.d + ", setup=" + this.e + ", reconfigurable=" + this.f + ")";
    }

    public /* synthetic */ ic5(fd5 fd5Var, String str, ld5 ld5Var, id5 id5Var) {
        this(fd5Var, str, ld5Var, null, id5Var, false);
    }
}
