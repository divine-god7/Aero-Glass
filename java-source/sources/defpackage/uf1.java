package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uf1 {
    public final fr3 a;
    public final ArrayList b;
    public final ArrayList c;

    public uf1(fr3 fr3Var, ArrayList arrayList, ArrayList arrayList2) {
        this.a = fr3Var;
        this.b = arrayList;
        this.c = arrayList2;
    }

    public final List a() {
        return this.c;
    }

    public final List b() {
        return this.b;
    }

    public final fr3 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf1)) {
            return false;
        }
        uf1 uf1Var = (uf1) obj;
        return this.a.equals(uf1Var.a) && this.b.equals(uf1Var.b) && this.c.equals(uf1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Placed(placement=" + this.a + ", others=" + this.b + ", homeless=" + this.c + ")";
    }
}
