package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class um {
    public final s52 a;
    public final String b;
    public final s52 c;
    public final Set d;

    public um(s52 s52Var, String str, s52 s52Var2, Set set) {
        s52Var.getClass();
        str.getClass();
        s52Var2.getClass();
        set.getClass();
        this.a = s52Var;
        this.b = str;
        this.c = s52Var2;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um)) {
            return false;
        }
        um umVar = (um) obj;
        return x92.j(this.a, umVar.a) && x92.j(this.b, umVar.b) && x92.j(this.c, umVar.c) && x92.j(this.d, umVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + nt4.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "AppLibraryState(folders=" + this.a + ", query=" + this.b + ", list=" + this.c + ", onHome=" + this.d + ")";
    }
}
