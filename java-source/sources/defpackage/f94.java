package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f94 {
    public static final f94 h;
    public final String a;
    public final s20 b;
    public final ug0 c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;

    static {
        s31 s31Var = s31.o;
        h = new f94("", null, null, s31Var, s31Var, s31Var, s31Var);
    }

    public f94(String str, s20 s20Var, ug0 ug0Var, List list, List list2, List list3, List list4) {
        str.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = str;
        this.b = s20Var;
        this.c = ug0Var;
        this.d = list;
        this.e = list2;
        this.f = list3;
        this.g = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f94)) {
            return false;
        }
        f94 f94Var = (f94) obj;
        return x92.j(this.a, f94Var.a) && x92.j(this.b, f94Var.b) && x92.j(this.c, f94Var.c) && x92.j(this.d, f94Var.d) && x92.j(this.e, f94Var.e) && x92.j(this.f, f94Var.f) && x92.j(this.g, f94Var.g);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        s20 s20Var = this.b;
        int hashCode2 = (hashCode + (s20Var == null ? 0 : s20Var.hashCode())) * 31;
        ug0 ug0Var = this.c;
        return this.g.hashCode() + yk2.e(this.f, yk2.e(this.e, yk2.e(this.d, (hashCode2 + (ug0Var != null ? ug0Var.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "SearchResults(query=" + this.a + ", calculation=" + this.b + ", conversion=" + this.c + ", apps=" + this.d + ", shortcuts=" + this.e + ", settings=" + this.f + ", contacts=" + this.g + ")";
    }
}
