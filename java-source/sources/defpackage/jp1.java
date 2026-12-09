package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jp1 {
    public static final jp1 o = new jp1(1.0f, 0, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, false);
    public final float a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final boolean n;

    public jp1(float f, int i, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z) {
        this.a = f;
        this.b = i;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = f8;
        this.j = f9;
        this.k = f10;
        this.l = f11;
        this.m = f12;
        this.n = z;
    }

    public final String a() {
        return v70.A0(w70.R("tint=" + this.a, ru3.j(this.b, "frost="), "band=" + this.c, "bend=" + this.d, "vibrancy=" + this.e, "rim=" + this.f, "glow=" + this.g, "focus=" + this.h, "shadow=" + this.i, "dispersion=" + this.j, "depth=" + this.k, "edgeLight=" + this.l, "magnification=" + this.m, "lip=" + this.n), ";", null, null, null, 62);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp1)) {
            return false;
        }
        jp1 jp1Var = (jp1) obj;
        return Float.compare(this.a, jp1Var.a) == 0 && this.b == jp1Var.b && Float.compare(this.c, jp1Var.c) == 0 && Float.compare(this.d, jp1Var.d) == 0 && Float.compare(this.e, jp1Var.e) == 0 && Float.compare(this.f, jp1Var.f) == 0 && Float.compare(this.g, jp1Var.g) == 0 && Float.compare(this.h, jp1Var.h) == 0 && Float.compare(this.i, jp1Var.i) == 0 && Float.compare(this.j, jp1Var.j) == 0 && Float.compare(this.k, jp1Var.k) == 0 && Float.compare(this.l, jp1Var.l) == 0 && Float.compare(this.m, jp1Var.m) == 0 && this.n == jp1Var.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + ge.c(this.m, ge.c(this.l, ge.c(this.k, ge.c(this.j, ge.c(this.i, ge.c(this.h, ge.c(this.g, ge.c(this.f, ge.c(this.e, ge.c(this.d, ge.c(this.c, ru3.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlassTuning(tint=");
        sb.append(this.a);
        sb.append(", frost=");
        sb.append(this.b);
        sb.append(", band=");
        ge.r(sb, this.c, ", bend=", this.d, ", vibrancy=");
        ge.r(sb, this.e, ", rim=", this.f, ", glow=");
        ge.r(sb, this.g, ", focus=", this.h, ", shadow=");
        ge.r(sb, this.i, ", dispersion=", this.j, ", depth=");
        ge.r(sb, this.k, ", edgeLight=", this.l, ", magnification=");
        sb.append(this.m);
        sb.append(", lip=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
