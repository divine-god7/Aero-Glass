package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s01 {
    public static final s01 j;
    public final boolean a;
    public final s52 b;
    public final u01 c;
    public final String d;
    public final s52 e;
    public final s52 f;
    public final aw3 g;
    public final rp3 h;
    public final s52 i;

    static {
        u01 u01Var = u01.o;
        u0 U = o35.U(u01Var);
        sp3 sp3Var = sp3.r;
        sp3Var.getClass();
        gi4 gi4Var = gi4.p;
        j = new s01(true, U, u01Var, "", gi4Var, gi4Var, null, sp3Var, gi4Var);
    }

    public s01(boolean z, s52 s52Var, u01 u01Var, String str, s52 s52Var2, s52 s52Var3, aw3 aw3Var, rp3 rp3Var, s52 s52Var4) {
        s52Var.getClass();
        u01Var.getClass();
        str.getClass();
        s52Var2.getClass();
        s52Var3.getClass();
        rp3Var.getClass();
        s52Var4.getClass();
        this.a = z;
        this.b = s52Var;
        this.c = u01Var;
        this.d = str;
        this.e = s52Var2;
        this.f = s52Var3;
        this.g = aw3Var;
        this.h = rp3Var;
        this.i = s52Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s01)) {
            return false;
        }
        s01 s01Var = (s01) obj;
        return this.a == s01Var.a && x92.j(this.b, s01Var.b) && this.c == s01Var.c && x92.j(this.d, s01Var.d) && x92.j(this.e, s01Var.e) && x92.j(this.f, s01Var.f) && x92.j(this.g, s01Var.g) && x92.j(this.h, s01Var.h) && x92.j(this.i, s01Var.i);
    }

    public final int hashCode() {
        int hashCode = (this.f.hashCode() + ((this.e.hashCode() + nt4.a((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d)) * 31)) * 31;
        aw3 aw3Var = this.g;
        return this.i.hashCode() + ((this.h.hashCode() + ((hashCode + (aw3Var == null ? 0 : aw3Var.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "DrawerState(loading=" + this.a + ", tabs=" + this.b + ", tab=" + this.c + ", query=" + this.d + ", sections=" + this.e + ", results=" + this.f + ", profile=" + this.g + ", kinds=" + this.h + ", suggested=" + this.i + ")";
    }
}
