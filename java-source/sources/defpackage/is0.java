package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class is0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;

    public /* synthetic */ is0(fu0 fu0Var, byte b) {
        this.o = b;
        this.p = fu0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        fu0 fu0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float f = fu0Var.a;
                t24 t24Var = (t24) obj;
                float floatValue = ((Float) obj2).floatValue();
                t24Var.getClass();
                z05 z05Var = ns0.c;
                long e = qc3.e(floatValue < z05Var.g ? z05Var.a(floatValue) : a43.c(mt0.o(6), mt0.o(1), nz5.d(nz5.i(floatValue, 3100.0f, 3500.0f))), mt0.o(1));
                t24Var.I(t24Var.H.b() * Float.intBitsToFloat((int) (e >> 32)) * f);
                t24Var.K(t24Var.H.b() * Float.intBitsToFloat((int) (4294967295L & e)) * f);
                float i = (1.0f - nz5.i(floatValue, z05Var.g, z05Var.h)) * nz5.i(floatValue, z05Var.c, z05Var.e);
                float f2 = (0.1f * i) + 1.0f;
                t24Var.p(f2);
                t24Var.q(f2);
                t24Var.o((1.0f - i) * ns0.v(floatValue, 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ns0.d(fu0Var, (ih1) obj, e44.Z(49));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                ns0.r(fu0Var, (ih1) obj, e44.Z(49));
                break;
            default:
                t24 t24Var2 = (t24) obj;
                float floatValue2 = ((Float) obj2).floatValue();
                t24Var2.getClass();
                z05 z05Var2 = eu0.r;
                long e2 = qc3.e(z05Var2.a(floatValue2), z05Var2.b);
                float intBitsToFloat = Float.intBitsToFloat((int) (e2 >> 32));
                float f3 = fu0Var.a;
                t24Var2.I(t24Var2.H.b() * intBitsToFloat * f3);
                t24Var2.K(t24Var2.H.b() * Float.intBitsToFloat((int) (4294967295L & e2)) * f3);
                float f4 = z05Var2.c;
                float i2 = ((1.0f - nz5.i(floatValue2, z05Var2.g, z05Var2.h)) * nz5.i(floatValue2, f4, z05Var2.e) * 0.06f) + 1.0f;
                t24Var2.p(i2);
                t24Var2.q(i2);
                t24Var2.c((1.0f - nz5.d(nz5.i(floatValue2, 3300.0f, 3650.0f))) * nz5.e(nz5.i(floatValue2, f4, 260.0f + f4)));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ is0(fu0 fu0Var, int i, byte b) {
        this.o = b;
        this.p = fu0Var;
    }
}
