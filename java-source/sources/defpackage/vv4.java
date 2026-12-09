package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vv4 {
    public final kk4 a;
    public final kk4 b;
    public final kk4 c;
    public final kk4 d;

    public vv4(kk4 kk4Var, kk4 kk4Var2, kk4 kk4Var3, kk4 kk4Var4) {
        this.a = kk4Var;
        this.b = kk4Var2;
        this.c = kk4Var3;
        this.d = kk4Var4;
    }

    public final kk4 a() {
        return this.b;
    }

    public final kk4 b() {
        return this.c;
    }

    public final kk4 c() {
        return this.d;
    }

    public final kk4 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vv4)) {
            return false;
        }
        vv4 vv4Var = (vv4) obj;
        return x92.j(this.a, vv4Var.a) && x92.j(this.b, vv4Var.b) && x92.j(this.c, vv4Var.c) && x92.j(this.d, vv4Var.d);
    }

    public final int hashCode() {
        kk4 kk4Var = this.a;
        int hashCode = (kk4Var != null ? kk4Var.hashCode() : 0) * 31;
        kk4 kk4Var2 = this.b;
        int hashCode2 = (hashCode + (kk4Var2 != null ? kk4Var2.hashCode() : 0)) * 31;
        kk4 kk4Var3 = this.c;
        int hashCode3 = (hashCode2 + (kk4Var3 != null ? kk4Var3.hashCode() : 0)) * 31;
        kk4 kk4Var4 = this.d;
        return hashCode3 + (kk4Var4 != null ? kk4Var4.hashCode() : 0);
    }

    public /* synthetic */ vv4(kk4 kk4Var) {
        this(kk4Var, null, null, null);
    }
}
