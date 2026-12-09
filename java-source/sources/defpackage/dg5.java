package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dg5 implements pf4 {
    public final float a;
    public final float b;

    public dg5(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.pf4
    public final n63 a(long j, pk2 pk2Var, tu0 tu0Var) {
        pk2Var.getClass();
        tu0Var.getClass();
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float f = this.a;
        float f2 = f > intBitsToFloat2 ? intBitsToFloat2 : f;
        float f3 = this.b;
        return new pi3(b33.l(0.0f, 0.0f, intBitsToFloat, f2, (Float.floatToRawIntBits(f3) << 32) | (4294967295L & Float.floatToRawIntBits(f3))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg5)) {
            return false;
        }
        dg5 dg5Var = (dg5) obj;
        return Float.compare(this.a, dg5Var.a) == 0 && Float.compare(this.b, dg5Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.m("WindowShape(height=", this.a, ", radius=", this.b, ")");
    }
}
