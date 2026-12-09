package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class aa5 {
    public final long a;
    public final long b;

    public aa5(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a(float f) {
        long j = this.b;
        long j2 = this.a;
        float max = Math.max(0, ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) & 4294967295L) | (Float.floatToRawIntBits(b33.x(f, 0.0f, 1.0f) * Math.max(0, ((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa5)) {
            return false;
        }
        aa5 aa5Var = (aa5) obj;
        return b92.a(this.a, aa5Var.a) && b92.a(this.b, aa5Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.p("WallpaperLayout(viewport=", b92.b(this.a), ", drawnSize=", b92.b(this.b), ")");
    }
}
