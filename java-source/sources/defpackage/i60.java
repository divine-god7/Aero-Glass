package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i60 {
    public final vy3 a;
    public final ArrayList b;
    public final int c;
    public final bg1 d;

    public i60(vy3 vy3Var, ArrayList arrayList, int i, bg1 bg1Var) {
        vy3Var.getClass();
        bg1Var.getClass();
        this.a = vy3Var;
        this.b = arrayList;
        this.c = i;
        this.d = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) obj;
        return x92.j(this.a, i60Var.a) && this.b.equals(i60Var.b) && this.c == i60Var.c && x92.j(this.d, i60Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ru3.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Choice(anchor=" + this.a + ", options=" + this.b + ", selected=" + this.c + ", onChoose=" + this.d + ")";
    }
}
