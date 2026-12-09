package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class p50 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ re p;
    public final /* synthetic */ float q;

    public /* synthetic */ p50(float f, re reVar) {
        this.o = (byte) 3;
        this.q = f;
        this.p = reVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        float f = this.q;
        re reVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float floatValue = (1.0f - ((Number) reVar.d()).floatValue()) * Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                ha a = ka.a();
                a.h(0.0f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)));
                a.g(0.0f, floatValue);
                int i = 0;
                while (true) {
                    a.g((Float.intBitsToFloat((int) (h01Var.d() >> 32)) * i) / 24.0f, (h01Var.D(y50.g) * ((float) Math.sin(((r8 / 24.0f) + f) * 2.0f * 3.141592653589793d))) + floatValue);
                    if (i == 24) {
                        a.g(Float.intBitsToFloat((int) (h01Var.d() >> 32)), Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)));
                        a.d();
                        h01.E(h01Var, a, b80.b(0.85f, y50.a), 0.0f, null, 60);
                        return t45Var;
                    }
                    i++;
                }
            case 1:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.p(((Number) reVar.d()).floatValue());
                t24Var.q(((Number) reVar.d()).floatValue());
                t24Var.h(true);
                t24Var.t(q44.a(f));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                float abs = Math.abs(((Number) reVar.d()).floatValue());
                if (f < 1.0f) {
                    f = 1.0f;
                }
                t24Var2.c(b33.x(1.0f - (abs / f), 0.0f, 1.0f));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((tu0) obj).getClass();
                return new t82(b33.W(((Number) reVar.d()).floatValue() + f) << 32);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((tu0) obj).getClass();
                return new t82(b33.W(((Number) reVar.d()).floatValue() - f) << 32);
            default:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.c(b33.x(((Number) reVar.d()).floatValue() / f, 0.0f, 1.0f));
                return t45Var;
        }
    }

    public /* synthetic */ p50(re reVar, float f, byte b) {
        this.o = b;
        this.p = reVar;
        this.q = f;
    }
}
