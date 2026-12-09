package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bm4 {
    public final String a;
    public final f94 b;
    public final s52 c;
    public final s52 d;
    public final boolean e;
    public final bk f;
    public final bk g;

    public bm4(String str, f94 f94Var, s52 s52Var, s52 s52Var2, boolean z, bk bkVar, bk bkVar2) {
        str.getClass();
        f94Var.getClass();
        s52Var.getClass();
        s52Var2.getClass();
        this.a = str;
        this.b = f94Var;
        this.c = s52Var;
        this.d = s52Var2;
        this.e = z;
        this.f = bkVar;
        this.g = bkVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm4)) {
            return false;
        }
        bm4 bm4Var = (bm4) obj;
        return x92.j(this.a, bm4Var.a) && x92.j(this.b, bm4Var.b) && x92.j(this.c, bm4Var.c) && x92.j(this.d, bm4Var.d) && this.e == bm4Var.e && x92.j(this.f, bm4Var.f) && x92.j(this.g, bm4Var.g);
    }

    public final int hashCode() {
        int c = yk2.c((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e);
        bk bkVar = this.f;
        int hashCode = (c + (bkVar == null ? 0 : bkVar.hashCode())) * 31;
        bk bkVar2 = this.g;
        return hashCode + (bkVar2 != null ? bkVar2.hashCode() : 0);
    }

    public final String toString() {
        return "SpotlightState(query=" + this.a + ", results=" + this.b + ", suggestions=" + this.c + ", pinned=" + this.d + ", contactsAllowed=" + this.e + ", settingsApp=" + this.f + ", storeApp=" + this.g + ")";
    }
}
