package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class px0 {
    public final float a;
    public final float b;
    public final boolean c;

    public px0(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean a() {
        return this.c;
    }

    public final float b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px0)) {
            return false;
        }
        px0 px0Var = (px0) obj;
        return ey0.b(this.a, px0Var.a) && ey0.b(this.b, px0Var.b) && this.c == px0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return yk2.g(ru3.t("DockLook(height=", ey0.c(this.a), ", icon=", ey0.c(this.b), ", glass="), this.c, ")");
    }

    public /* synthetic */ px0(float f) {
        this(103.0f, f, true);
    }
}
