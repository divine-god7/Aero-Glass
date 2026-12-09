package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s64 {
    public final float a;
    public final long b;
    public final j81 c;

    public s64(float f, long j, j81 j81Var) {
        this.a = f;
        this.b = j;
        this.c = j81Var;
    }

    public static s64 a(s64 s64Var) {
        long j = s64Var.b;
        j81 j81Var = s64Var.c;
        s64Var.getClass();
        return new s64(1.0f, j, j81Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s64)) {
            return false;
        }
        s64 s64Var = (s64) obj;
        return Float.compare(this.a, s64Var.a) == 0 && o15.a(this.b, s64Var.b) && x92.j(this.c, s64Var.c);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.a) * 31;
        int i = o15.c;
        return this.c.hashCode() + yk2.b(hashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + o15.b(this.b) + ", animationSpec=" + this.c + ")";
    }

    public /* synthetic */ s64(float f, long j, j81 j81Var, int i) {
        this(f, j, j81Var);
    }
}
