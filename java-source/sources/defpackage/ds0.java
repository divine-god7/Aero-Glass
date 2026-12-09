package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ds0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ ds0(fu0 fu0Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = fu0Var;
        this.q = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        fu0 fu0Var = this.p;
        bg1 bg1Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return fu0Var.b(new dg0((Object) bg1Var, ((Integer) obj).intValue(), (byte) 1));
            case 1:
                return fu0Var.b(new ks0(((Integer) obj).intValue(), bg1Var, fu0Var));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 341.5f;
                float floatValue = ((Number) bg1Var.k(Float.valueOf(fu0Var.a()))).floatValue();
                for (int i = 0; i < 2; i++) {
                    h01.a0(h01Var, b80.b(((1.0f - Math.abs(i - floatValue)) * 0.65f) + 0.35f, b80.d), 3.2f * intBitsToFloat, (Float.floatToRawIntBits(331.5f * intBitsToFloat) << 32) | (Float.floatToRawIntBits((((r4 - 0.5f) * 11.0f) + 84.0f) * intBitsToFloat) & 4294967295L), 0.0f, null, 120);
                }
                return t45.a;
            default:
                tu0 tu0Var = (tu0) obj;
                tu0Var.getClass();
                return new t82((tu0Var.d0(Float.intBitsToFloat((int) (r5 & 4294967295L)) * r0) & 4294967295L) | (tu0Var.d0(Float.intBitsToFloat((int) (((qc3) bg1Var.k(Float.valueOf(fu0Var.a()))).a >> 32)) * fu0Var.a) << 32));
        }
    }

    public /* synthetic */ ds0(bg1 bg1Var, fu0 fu0Var, byte b) {
        this.o = b;
        this.q = bg1Var;
        this.p = fu0Var;
    }
}
