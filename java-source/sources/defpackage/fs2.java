package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fs2 extends hs2 {
    public final String a;
    public final vv4 b;

    public fs2(String str, vv4 vv4Var) {
        this.a = str;
        this.b = vv4Var;
    }

    @Override // defpackage.hs2
    public final vv4 a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs2)) {
            return false;
        }
        fs2 fs2Var = (fs2) obj;
        return this.a.equals(fs2Var.a) && x92.j(this.b, fs2Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        vv4 vv4Var = this.b;
        return (hashCode + (vv4Var != null ? vv4Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return ru3.o("LinkAnnotation.Clickable(tag=", this.a, ")");
    }
}
