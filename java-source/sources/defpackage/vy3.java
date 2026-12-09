package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vy3 {
    public static final vy3 e = new vy3(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public vy3(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static vy3 b(vy3 vy3Var, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = vy3Var.a;
        }
        float f4 = vy3Var.b;
        if ((i & 4) != 0) {
            f2 = vy3Var.c;
        }
        if ((i & 8) != 0) {
            f3 = vy3Var.d;
        }
        return new vy3(f, f4, f2, f3);
    }

    public final boolean a(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (intBitsToFloat >= this.a) & (intBitsToFloat < this.c) & (intBitsToFloat2 >= this.b) & (intBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        float b = ru3.b(f, f2, 2.0f, f2);
        float f3 = this.b;
        float b2 = ru3.b(this.d, f3, 2.0f, f3);
        return (Float.floatToRawIntBits(b) << 32) | (Float.floatToRawIntBits(b2) & 4294967295L);
    }

    public final float d() {
        return Math.min(Math.abs(this.c - this.a), Math.abs(this.d - this.b));
    }

    public final long e() {
        float f = this.c - this.a;
        float f2 = this.d - this.b;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy3)) {
            return false;
        }
        vy3 vy3Var = (vy3) obj;
        return Float.compare(this.a, vy3Var.a) == 0 && Float.compare(this.b, vy3Var.b) == 0 && Float.compare(this.c, vy3Var.c) == 0 && Float.compare(this.d, vy3Var.d) == 0;
    }

    public final long f() {
        return (Float.floatToRawIntBits(this.a) << 32) | (Float.floatToRawIntBits(this.b) & 4294967295L);
    }

    public final vy3 g(vy3 vy3Var) {
        return new vy3(Math.max(this.a, vy3Var.a), Math.max(this.b, vy3Var.b), Math.min(this.c, vy3Var.c), Math.min(this.d, vy3Var.d));
    }

    public final boolean h() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i(vy3 vy3Var) {
        return (this.a < vy3Var.c) & (vy3Var.a < this.c) & (this.b < vy3Var.d) & (vy3Var.b < this.d);
    }

    public final vy3 j(float f, float f2) {
        return new vy3(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final vy3 k(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new vy3(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String a = qy6.a(this.a);
        String a2 = qy6.a(this.b);
        return ge.j(ru3.t("Rect.fromLTRB(", a, ", ", a2, ", "), qy6.a(this.c), ", ", qy6.a(this.d), ")");
    }
}
