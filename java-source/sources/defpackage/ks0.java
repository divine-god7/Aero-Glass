package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ks0 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ int q;
    public final /* synthetic */ fu0 r;

    public /* synthetic */ ks0(int i, bg1 bg1Var, fu0 fu0Var) {
        this.q = i;
        this.p = bg1Var;
        this.r = fu0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        fu0 fu0Var = this.r;
        int i = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float f = fu0Var.a;
                t24 t24Var = (t24) obj;
                Float f2 = (Float) obj2;
                float floatValue = f2.floatValue();
                t24Var.getClass();
                t24Var.o(ns0.v(floatValue, i));
                if (2 <= i && i < 7) {
                    long g = qc3.g(((Number) bg1Var.k(f2)).floatValue(), qc3.e(mt0.n(i - 1), mt0.n(i)));
                    t24Var.I(t24Var.H.b() * Float.intBitsToFloat((int) (g >> 32)) * f);
                    t24Var.K(t24Var.H.b() * Float.intBitsToFloat((int) (g & 4294967295L)) * f);
                    break;
                }
                break;
            default:
                t24 t24Var2 = (t24) obj;
                Float f3 = (Float) obj2;
                float floatValue2 = f3.floatValue();
                t24Var2.getClass();
                float floatValue3 = ((Number) bg1Var.k(f3)).floatValue();
                float f4 = eu0.f[i];
                float i2 = (1.0f - nz5.i(floatValue2, 3550.0f, 3800.0f)) * nz5.e(nz5.i(floatValue2, f4, 380.0f + f4));
                float f5 = i;
                float f6 = 1.0f - (0.05f * f5);
                float f7 = ((1.0f - f6) * floatValue3) + f6;
                t24Var2.p(f7);
                t24Var2.q(f7);
                t24Var2.F(ok4.a(0.5f, 1.0f));
                t24Var2.K(t24Var2.H.b() * (((1.0f - i2) * 50.0f) + ((((f5 * 84.0f) + 300.0f) - 420.0f) * floatValue3) + ((1.0f - floatValue3) * 12.0f * f5)) * fu0Var.a);
                t24Var2.c(i2 * (i != 0 ? (floatValue3 * 0.25f) + 0.75f : 1.0f));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ks0(bg1 bg1Var, int i, fu0 fu0Var) {
        this.p = bg1Var;
        this.q = i;
        this.r = fu0Var;
    }
}
