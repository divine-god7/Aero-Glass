package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o11 implements pf4 {
    public final vy3 a;
    public final float b;

    public o11(vy3 vy3Var, float f) {
        vy3Var.getClass();
        this.a = vy3Var;
        this.b = f;
    }

    @Override // defpackage.pf4
    public final n63 a(long j, pk2 pk2Var, tu0 tu0Var) {
        pk2Var.getClass();
        tu0Var.getClass();
        float f = this.b;
        long floatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
        vy3 vy3Var = this.a;
        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        return new pi3(new m44(vy3Var.a, vy3Var.b, vy3Var.c, vy3Var.d, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2));
    }
}
