package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class at4 {
    public final rg a;
    public rg b;
    public boolean c = false;
    public u63 d = null;

    public at4(rg rgVar, rg rgVar2) {
        this.a = rgVar;
        this.b = rgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at4)) {
            return false;
        }
        at4 at4Var = (at4) obj;
        return x92.j(this.a, at4Var.a) && x92.j(this.b, at4Var.b) && this.c == at4Var.c && x92.j(this.d, at4Var.d);
    }

    public final int hashCode() {
        int c = yk2.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        u63 u63Var = this.d;
        return c + (u63Var == null ? 0 : u63Var.hashCode());
    }

    public final String toString() {
        rg rgVar = this.b;
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) rgVar) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ")";
    }
}
