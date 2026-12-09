package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class km implements bg1 {
    public final /* synthetic */ long o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;

    public km(float f, float f2, long j) {
        this.o = j;
        this.p = f;
        this.q = f2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        h01 h01Var = (h01) obj;
        h01Var.getClass();
        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
        h01.H0(h01Var, this.o, (Float.floatToRawIntBits(this.p) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat3)), this.q, 0, null, 496);
        return t45.a;
    }
}
