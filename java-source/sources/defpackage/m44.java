package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m44 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        b33.l(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public m44(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m44)) {
            return false;
        }
        m44 m44Var = (m44) obj;
        return Float.compare(this.a, m44Var.a) == 0 && Float.compare(this.b, m44Var.b) == 0 && Float.compare(this.c, m44Var.c) == 0 && Float.compare(this.d, m44Var.d) == 0 && u42.r(this.e, m44Var.e) && u42.r(this.f, m44Var.f) && u42.r(this.g, m44Var.g) && u42.r(this.h, m44Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + yk2.b(yk2.b(yk2.b(ge.c(this.d, ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String a = qy6.a(this.a);
        String a2 = qy6.a(this.b);
        String a3 = qy6.a(this.c);
        String a4 = qy6.a(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(a);
        sb.append(", ");
        sb.append(a2);
        sb.append(", ");
        sb.append(a3);
        String q = ru3.q(sb, ", ", a4);
        long j = this.e;
        long j2 = this.f;
        boolean r = u42.r(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (r && u42.r(j2, j3) && u42.r(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return ru3.p("RoundRect(rect=", q, ", radius=", qy6.a(Float.intBitsToFloat(i)), ")");
            }
            String a5 = qy6.a(Float.intBitsToFloat(i));
            return ru3.q(ru3.t("RoundRect(rect=", q, ", x=", a5, ", y="), qy6.a(Float.intBitsToFloat(i2)), ")");
        }
        String V = u42.V(j);
        String V2 = u42.V(j2);
        String V3 = u42.V(j3);
        String V4 = u42.V(j4);
        StringBuilder t = ru3.t("RoundRect(rect=", q, ", topLeft=", V, ", topRight=");
        ru3.y(t, V2, ", bottomRight=", V3, ", bottomLeft=");
        return ru3.q(t, V4, ")");
    }
}
