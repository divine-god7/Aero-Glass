package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fc5 {
    public final String a;
    public final bk b;
    public final fw3 c;
    public final s52 d;

    public fc5(String str, bk bkVar, fw3 fw3Var, s52 s52Var) {
        str.getClass();
        s52Var.getClass();
        this.a = str;
        this.b = bkVar;
        this.c = fw3Var;
        this.d = s52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc5)) {
            return false;
        }
        fc5 fc5Var = (fc5) obj;
        return x92.j(this.a, fc5Var.a) && x92.j(this.b, fc5Var.b) && this.c == fc5Var.c && x92.j(this.d, fc5Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        bk bkVar = this.b;
        int hashCode2 = (hashCode + (bkVar == null ? 0 : bkVar.hashCode())) * 31;
        fw3 fw3Var = this.c;
        return this.d.hashCode() + ((hashCode2 + (fw3Var != null ? fw3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WidgetGroup(label=" + this.a + ", app=" + this.b + ", kind=" + this.c + ", widgets=" + this.d + ")";
    }
}
