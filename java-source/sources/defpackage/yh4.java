package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yh4 {
    public final bg1 a;
    public final lm4 b;

    public yh4(bg1 bg1Var, lm4 lm4Var) {
        this.a = bg1Var;
        this.b = lm4Var;
    }

    public static yh4 a(yh4 yh4Var, bg1 bg1Var) {
        lm4 lm4Var = yh4Var.b;
        yh4Var.getClass();
        return new yh4(bg1Var, lm4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh4)) {
            return false;
        }
        yh4 yh4Var = (yh4) obj;
        return x92.j(this.a, yh4Var.a) && this.b.equals(yh4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
