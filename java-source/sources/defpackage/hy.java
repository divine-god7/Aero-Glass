package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hy implements h4 {
    public final float a;
    public final float b;

    public hy(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.h4
    public final long a(long j, long j2, pk2 pk2Var) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        pk2 pk2Var2 = pk2.o;
        float f3 = this.a;
        if (pk2Var != pk2Var2) {
            f3 *= -1.0f;
        }
        float f4 = (1.0f + this.b) * f2;
        int round = Math.round((f3 + 1.0f) * f);
        return (Math.round(f4) & 4294967295L) | (round << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy)) {
            return false;
        }
        hy hyVar = (hy) obj;
        return Float.compare(this.a, hyVar.a) == 0 && Float.compare(this.b, hyVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.m("BiasAlignment(horizontalBias=", this.a, ", verticalBias=", this.b, ")");
    }
}
