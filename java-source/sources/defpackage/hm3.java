package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hm3 {
    public final ca a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public hm3(ca caVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = caVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final vy3 a(vy3 vy3Var) {
        return vy3Var.k((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(this.f) & 4294967295L));
    }

    public final long b(boolean z, long j) {
        if (z) {
            long j2 = aw4.b;
            if (aw4.b(j, j2)) {
                return j2;
            }
        }
        int i = aw4.c;
        int i2 = this.b;
        return im4.a(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final vy3 c(vy3 vy3Var) {
        float f = -this.f;
        return vy3Var.k((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return b33.y(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hm3) {
            hm3 hm3Var = (hm3) obj;
            if (this.a == hm3Var.a && this.b == hm3Var.b && this.c == hm3Var.c && this.d == hm3Var.d && this.e == hm3Var.e && Float.compare(this.f, hm3Var.f) == 0 && Float.compare(this.g, hm3Var.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + ge.c(this.f, ru3.c(this.e, ru3.c(this.d, ru3.c(this.c, ru3.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ", startLineIndex=" + this.d + ", endLineIndex=" + this.e + ", top=" + this.f + ", bottom=" + this.g + ")";
    }
}
