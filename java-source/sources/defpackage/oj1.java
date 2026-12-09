package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oj1 {
    public final vy3 a;

    public oj1(vy3 vy3Var) {
        this.a = vy3Var;
    }

    public final vy3 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oj1) && this.a.equals(((oj1) obj).a) && ey0.b(28.0f, 28.0f);
    }

    public final int hashCode() {
        return Float.hashCode(28.0f) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GlassGroupShape(bounds=" + this.a + ", cornerRadius=" + ey0.c(28.0f) + ")";
    }
}
