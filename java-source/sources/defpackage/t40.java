package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t40 {
    public final bg1 a;
    public final lm4 b;

    public t40(bg1 bg1Var, lm4 lm4Var) {
        this.a = bg1Var;
        this.b = lm4Var;
    }

    public static t40 a(t40 t40Var, bg1 bg1Var) {
        t40Var.getClass();
        lm4 lm4Var = t40Var.b;
        t40Var.getClass();
        t40Var.getClass();
        return new t40(bg1Var, lm4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t40)) {
            return false;
        }
        t40 t40Var = (t40) obj;
        hy hyVar = g70.x;
        return hyVar.equals(hyVar) && x92.j(this.a, t40Var.a) && this.b.equals(t40Var.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.b.hashCode() + ((this.a.hashCode() + ge.c(1.0f, Float.hashCode(1.0f) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + g70.x + ", size=" + this.a + ", animationSpec=" + this.b + ", clip=true)";
    }
}
