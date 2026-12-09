package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lm4 implements j81 {
    public final float a;
    public final float b;
    public final Object c;

    public lm4(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.fg
    public final q65 a(n35 n35Var) {
        Object obj = this.c;
        return new tz5(this.a, this.b, obj == null ? null : (lg) n35Var.a.k(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lm4) {
            lm4 lm4Var = (lm4) obj;
            if (lm4Var.a == this.a && lm4Var.b == this.b && x92.j(lm4Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + ge.c(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ lm4(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
