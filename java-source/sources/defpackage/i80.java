package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class i80 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ float q;

    public /* synthetic */ i80(long j, float f, byte b) {
        this.o = b;
        this.p = j;
        this.q = f;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        float f = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((tu0) obj).getClass();
                long j = this.p;
                float f2 = f / 2.0f;
                return new t82((b33.W(Float.intBitsToFloat((int) (j >> 32)) - f2) << 32) | (b33.W(Float.intBitsToFloat((int) (j & 4294967295L)) - f2) & 4294967295L));
            default:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(ps1.P);
                long floatToRawIntBits = (Float.floatToRawIntBits(r8) << 32) | (Float.floatToRawIntBits(r8) & 4294967295L);
                long j2 = this.p;
                float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f) - (D / 2.0f);
                h01.J(h01Var, b80.b(0.35f, j2), (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() >> 32))) << 32) | (Float.floatToRawIntBits(D) & 4294967295L), floatToRawIntBits, null, 240);
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * f;
                h01.J(h01Var, j2, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(D) & 4294967295L), floatToRawIntBits, null, 240);
                float f3 = ps1.Q;
                float D2 = h01Var.D(f3) / 2.0f;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var.d() >> 32));
                float D3 = h01Var.D(f3);
                float f4 = D3 / 2.0f;
                h01.a0(h01Var, j2, D2, (Float.floatToRawIntBits(intBitsToFloat3 < D3 ? intBitsToFloat3 / 2.0f : b33.x(intBitsToFloat2, f4, intBitsToFloat3 - f4)) << 32) | (Float.floatToRawIntBits(r18) & 4294967295L), 0.0f, null, 120);
                return t45.a;
        }
    }
}
