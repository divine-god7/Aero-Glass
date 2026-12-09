package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d61 {
    public final float a;
    public final j81 b;

    public d61(float f, j81 j81Var) {
        this.a = f;
        this.b = j81Var;
    }

    public static d61 a(d61 d61Var) {
        j81 j81Var = d61Var.b;
        d61Var.getClass();
        return new d61(1.0f, j81Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d61)) {
            return false;
        }
        d61 d61Var = (d61) obj;
        return Float.compare(this.a, d61Var.a) == 0 && x92.j(this.b, d61Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
