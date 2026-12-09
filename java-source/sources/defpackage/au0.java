package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class au0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;
    public final /* synthetic */ int q;

    public /* synthetic */ au0(fu0 fu0Var, int i, byte b) {
        this.o = b;
        this.p = fu0Var;
        this.q = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        fu0 fu0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                eu0.q(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                eu0.E(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                eu0.c(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                eu0.A(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                eu0.d(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                eu0.e(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                eu0.D(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                eu0.b(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                eu0.s(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                eu0.g(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                eu0.o(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                eu0.z(fu0Var, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                float f = fu0Var.a;
                t24 t24Var = (t24) obj;
                float floatValue = ((Float) obj2).floatValue();
                t24Var.getClass();
                z05 z05Var = eu0.p;
                float f2 = z05Var.g;
                long j = z05Var.a;
                long e = qc3.e(floatValue < f2 ? z05Var.a(floatValue) : a43.c(z05Var.b, j, nz5.d(nz5.i(floatValue, 3100.0f, 3500.0f))), j);
                t24Var.I(t24Var.H.b() * Float.intBitsToFloat((int) (e >> 32)) * f);
                t24Var.K(t24Var.H.b() * Float.intBitsToFloat((int) (e & 4294967295L)) * f);
                float i2 = (1.0f - nz5.i(floatValue, z05Var.g, z05Var.h)) * nz5.i(floatValue, z05Var.c, z05Var.e);
                float f3 = (0.12f * i2) + 1.0f;
                t24Var.p(f3);
                t24Var.q(f3);
                t24Var.o((1.0f - i2) * ns0.v(floatValue, i));
                break;
        }
        return t45Var;
    }
}
