package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class js0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;

    public /* synthetic */ js0(fu0 fu0Var, byte b) {
        this.o = b;
        this.p = fu0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        int i = -1;
        int i2 = 0;
        fu0 fu0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Float.valueOf((1.0f - nz5.i(fu0Var.a(), 3000.0f, 3300.0f)) * nz5.g(nz5.i(fu0Var.a(), 1250.0f, 1500.0f)));
            case 1:
                z05 z05Var = ns0.c;
                float a = fu0Var.a();
                return Float.valueOf(1.0f - ((1.0f - nz5.i(a, z05Var.g, z05Var.h)) * nz5.i(a, z05Var.c, z05Var.e)));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int a2 = (int) (fu0Var.a() / 1200.0f);
                return (m42) m42.r.get(b33.y(a2, 0, r0.b() - 1));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                float a3 = fu0Var.a();
                float f = eu0.q.c;
                return Float.valueOf((1.0f - nz5.i(fu0Var.a(), 3450.0f, 3750.0f)) * nz5.i(a3, f, 140.0f + f));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                float a4 = fu0Var.a();
                if (a4 >= 650.0f && a4 < 2210.0f) {
                    i2 = 3 - ((int) ((a4 - 650.0f) / 520.0f));
                }
                return Integer.valueOf(i2);
            case 5:
                float a5 = fu0Var.a();
                float f2 = eu0.n.c;
                float f3 = eu0.o.c;
                return Float.valueOf(1.0f - nz5.h(a5, f2 + 70.0f, f2 + 280.0f, 70.0f + f3, f3 + 280.0f));
            case 6:
                z05 z05Var2 = eu0.b;
                return Float.valueOf((1.0f - nz5.i(fu0Var.a(), 1800.0f, 2000.0f)) * nz5.i(fu0Var.a(), z05Var2.c + z05Var2.d, z05Var2.e));
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf((1.0f - nz5.i(fu0Var.a(), 1800.0f, 2000.0f)) * nz5.g(nz5.i(fu0Var.a(), 1000.0f, 1250.0f)));
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                float f4 = eu0.c.c;
                float a6 = fu0Var.a();
                if (f4 <= a6 && a6 <= 2000.0f) {
                    i = 0;
                }
                return Integer.valueOf(i);
            default:
                float f5 = eu0.y.c;
                float a7 = fu0Var.a();
                if (f5 <= a7 && a7 <= 1900.0f) {
                    i = 0;
                }
                return Integer.valueOf(i);
        }
    }
}
