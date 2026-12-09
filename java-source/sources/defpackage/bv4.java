package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bv4 {
    public final rg a;
    public final long b;
    public final aw4 c;

    public bv4(rg rgVar, long j, aw4 aw4Var) {
        aw4 aw4Var2;
        this.a = rgVar;
        this.b = im4.b(rgVar.p.length(), j);
        if (aw4Var != null) {
            aw4Var2 = new aw4(im4.b(rgVar.p.length(), aw4Var.a));
        } else {
            aw4Var2 = null;
        }
        this.c = aw4Var2;
    }

    public static bv4 a(bv4 bv4Var, rg rgVar, long j, int i) {
        if ((i & 1) != 0) {
            rgVar = bv4Var.a;
        }
        if ((i & 2) != 0) {
            j = bv4Var.b;
        }
        aw4 aw4Var = (i & 4) != 0 ? bv4Var.c : null;
        bv4Var.getClass();
        return new bv4(rgVar, j, aw4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv4)) {
            return false;
        }
        bv4 bv4Var = (bv4) obj;
        return aw4.b(this.b, bv4Var.b) && x92.j(this.c, bv4Var.c) && x92.j(this.a, bv4Var.a);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        int i = aw4.c;
        int b = yk2.b(hashCode, 31, this.b);
        aw4 aw4Var = this.c;
        return b + (aw4Var != null ? Long.hashCode(aw4Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + aw4.h(this.b) + ", composition=" + this.c + ")";
    }

    public bv4(int i, long j, String str) {
        this(new rg((i & 1) != 0 ? "" : str), (i & 2) != 0 ? aw4.b : j, (aw4) null);
    }
}
