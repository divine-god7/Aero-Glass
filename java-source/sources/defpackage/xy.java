package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xy implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ long p;
    public final /* synthetic */ long q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ xy(long j, ay ayVar, long j2, wv0 wv0Var) {
        this.p = j;
        this.r = ayVar;
        this.q = j2;
        this.s = wv0Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                il2 il2Var = (il2) obj;
                il2Var.a();
                h01.G(il2Var, (w00) obj3, this.p, this.q, 0.0f, (ux5) obj2, 0, 104);
                break;
            default:
                ay ayVar = (ay) obj3;
                wv0 wv0Var = (wv0) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(ps1.u);
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) - D;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - D;
                long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                float f = D / 2.0f;
                long floatToRawIntBits2 = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
                long j = this.p;
                h01.u(h01Var, b80.b(0.25f, j), 0.0f, 360.0f, false, floatToRawIntBits2, floatToRawIntBits, new to4(D, 0.0f, 0, 0, 30), 832);
                if (ayVar != null) {
                    h01.u(h01Var, this.q, -90.0f, (ayVar.a * 360.0f) / 100.0f, false, floatToRawIntBits2, floatToRawIntBits, new to4(D, 0.0f, 1, 0, 26), 832);
                    if (wv0Var == null) {
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.22f;
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.38f;
                        long floatToRawIntBits3 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
                        int i = (int) (floatToRawIntBits3 >> 32);
                        float intBitsToFloat5 = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) - Float.intBitsToFloat(i)) / 2.0f;
                        float intBitsToFloat6 = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - Float.intBitsToFloat((int) (floatToRawIntBits3 & 4294967295L))) / 2.0f;
                        long floatToRawIntBits4 = (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat5) << 32);
                        float intBitsToFloat7 = Float.intBitsToFloat(i) * 0.28f;
                        h01.J(h01Var, j, floatToRawIntBits4, floatToRawIntBits3, (Float.floatToRawIntBits(intBitsToFloat7) << 32) | (Float.floatToRawIntBits(intBitsToFloat7) & 4294967295L), new to4(D * 0.5f, 0.0f, 0, 0, 30), 224);
                        break;
                    }
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ xy(ck4 ck4Var, long j, long j2, ux5 ux5Var) {
        this.r = ck4Var;
        this.p = j;
        this.q = j2;
        this.s = ux5Var;
    }
}
