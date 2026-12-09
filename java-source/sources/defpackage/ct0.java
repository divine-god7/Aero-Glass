package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ct0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ long q;

    public /* synthetic */ ct0(zf1 zf1Var, long j, byte b) {
        this.o = b;
        this.p = zf1Var;
        this.q = j;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                if (((Number) zf1Var.a()).floatValue() > 0.0f) {
                    h01.a0(h01Var, b80.b(((Number) zf1Var.a()).floatValue(), this.q), 0.0f, 0L, 0.0f, null, 126);
                    break;
                }
                break;
            default:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float D = h01Var2.D(30.0f) / 2.0f;
                float D2 = h01Var2.D(3.0f);
                float x = b33.x(((Number) zf1Var.a()).floatValue(), (h01Var2.D(30.0f) / 2.0f) + D, (Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - D) - (h01Var2.D(30.0f) / 2.0f));
                ha a = ka.a();
                a.h(x - D, Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)));
                float f = D / 2.0f;
                a.e(x - f, Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)), x - D2, 0.0f, x, 0.0f);
                a.e(x + D2, 0.0f, x + f, Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)), x + D, Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)));
                a.d();
                h01.E(h01Var2, a, this.q, 0.0f, null, 60);
                break;
        }
        return t45Var;
    }
}
