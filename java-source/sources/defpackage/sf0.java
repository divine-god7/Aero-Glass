package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sf0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ sf0(zf1 zf1Var, boolean z, byte b) {
        this.o = b;
        this.p = zf1Var;
        this.q = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.q;
        zf1 zf1Var = this.p;
        t24 t24Var = (t24) obj;
        switch (b) {
            case u42.s /* 0 */:
                t24Var.getClass();
                float floatValue = ((Number) zf1Var.a()).floatValue();
                t24Var.c(floatValue);
                t24Var.K(z ? 0.0f : t24Var.H.b() * cg0.k * (-(1.0f - floatValue)));
                break;
            case 1:
                t24Var.getClass();
                float floatValue2 = ((Number) zf1Var.a()).floatValue();
                t24Var.c(floatValue2);
                float f = z ? 1.0f : (floatValue2 * 0.13999999f) + 0.86f;
                t24Var.p(f);
                t24Var.q(f);
                t24Var.F(ok4.a(1.0f, 0.0f));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t24Var.getClass();
                float floatValue3 = ((Number) zf1Var.a()).floatValue();
                float f2 = (0.65f * floatValue3) + 0.35f;
                t24Var.p(f2);
                t24Var.q(f2);
                t24Var.c(b33.x(floatValue3, 0.0f, 1.0f));
                t24Var.F(ok4.a(z ? 1.0f : 0.0f, 0.0f));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24Var.getClass();
                if (z) {
                    t24Var.c(((Number) zf1Var.a()).floatValue());
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24Var.getClass();
                if (z) {
                    t24Var.c(b33.x((((Number) zf1Var.a()).floatValue() - 0.3f) / 0.3f, 0.0f, 1.0f));
                    break;
                }
                break;
            default:
                t24Var.getClass();
                t24Var.I(Float.intBitsToFloat((int) (t24Var.F >> 32)) * (-(1.0f - ((Number) zf1Var.a()).floatValue())) * (z ? -1 : 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ sf0(boolean z, zf1 zf1Var, byte b) {
        this.o = b;
        this.q = z;
        this.p = zf1Var;
    }
}
