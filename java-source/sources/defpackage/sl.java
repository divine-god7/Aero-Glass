package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sl implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ hn4 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ sl(ym4 ym4Var, zf1 zf1Var, hn4 hn4Var, boolean z, boolean z2) {
        this.s = ym4Var;
        this.t = zf1Var;
        this.p = hn4Var;
        this.q = z;
        this.r = z2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.r;
        boolean z2 = this.q;
        hn4 hn4Var = this.p;
        Object obj2 = this.t;
        Object obj3 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float h = (((qm3) obj3).h() - ((qm3) obj2).h()) / 2.0f;
                float f2 = h < 0.0f ? 0.0f : h;
                float floatValue = z2 ? (1.0f - ((Number) hn4Var.getValue()).floatValue()) * f2 : ((Number) hn4Var.getValue()).floatValue() * (-f2);
                if (z) {
                    floatValue = -floatValue;
                }
                t24Var.I(floatValue);
                break;
            default:
                zf1 zf1Var = (zf1) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = (h01Var.D(rf3.d0) / 2.0f) + h01Var.D(rf3.e0);
                float floatValue2 = ((Number) ((ym4) obj3).k.d()).floatValue();
                float floatValue3 = 1.0f - ((Number) zf1Var.a()).floatValue();
                float cos = z2 ? 0.0f : 0.5f - (((float) Math.cos(((hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 0.5f) * 2.0f) * 3.1415927f)) * 0.5f);
                float z3 = ru3.z(floatValue2, 0.35f, ru3.z(cos, 0.55f, 0.45f, 0.5f), floatValue3);
                Float valueOf = Float.valueOf(0.0f);
                long j = b80.d;
                dm3[] dm3VarArr = {new dm3(valueOf, new b80(b80.b(b33.x(z3, 0.0f, 1.0f), j))), new dm3(Float.valueOf(1.0f), new b80(b80.k))};
                long o0 = h01Var.o0();
                float z4 = ru3.z(cos, 0.25f, 1.7f, D);
                h01.s0(h01Var, o63.t(dm3VarArr, o0, z4, 8), z4, 0L, 0.0f, 124);
                h01.a0(h01Var, b80.b(floatValue3 * 0.35f, j), D, 0L, 0.0f, new to4(h01Var.D(rf3.g0), 0.0f, 0, 0, 30), 108);
                if (floatValue2 > 0.0f) {
                    float f3 = (z ? -1.0f : 1.0f) * 360.0f * floatValue2;
                    long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.o0() & 4294967295L)) - D) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.o0() >> 32)) - D) << 32);
                    float f4 = D * 2.0f;
                    f = D;
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
                    h01.u(h01Var, b80.b(floatValue3 * 0.22f, j), -90.0f, f3, false, floatToRawIntBits, floatToRawIntBits2, new to4(h01Var.D(rf3.i0), 0.0f, 1, 0, 26), 832);
                    h01.u(h01Var, b80.b(floatValue3, j), -90.0f, f3, false, floatToRawIntBits, floatToRawIntBits2, new to4(h01Var.D(rf3.h0), 0.0f, 1, 0, 26), 832);
                } else {
                    f = D;
                }
                float floatValue4 = ((Number) zf1Var.a()).floatValue();
                if (floatValue4 > 0.0f && floatValue4 < 1.0f) {
                    float f5 = 1.0f - floatValue4;
                    h01.a0(h01Var, b80.b(0.7f * f5, j), ru3.z(floatValue4, 7.0f, 1.0f, f), 0L, 0.0f, new to4((h01Var.D(rf3.k0) * f5) + 1.0f, 0.0f, 0, 0, 30), 108);
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ sl(boolean z, boolean z2, qm3 qm3Var, qm3 qm3Var2, hn4 hn4Var) {
        this.q = z;
        this.r = z2;
        this.s = qm3Var;
        this.t = qm3Var2;
        this.p = hn4Var;
    }
}
