package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vv0 {
    public static final gr4 a = new gr4(new uv0((byte) 0));
    public static final gr4 b = new gr4(new uv0((byte) 1));
    public static final gr4 c = new gr4(new uv0((byte) 2));
    public static final gr4 d = new gr4(new uv0((byte) 3));
    public static final gr4 e = new gr4(new uv0((byte) 4));
    public static final gr4 f = new gr4(new uv0((byte) 5));
    public static final gr4 g = new gr4(new uv0((byte) 6));
    public static final gr4 h = new gr4(new uv0((byte) 7));

    public static final void a(hn3 hn3Var, float f2, float f3, float f4) {
        hn3Var.e(f2 - f4, f3);
        ArrayList arrayList = hn3Var.a;
        arrayList.add(new sn3(f4, f4, 0.0f, true, true, 2.0f * f4, 0.0f));
        arrayList.add(new sn3(f4, f4, 0.0f, true, true, (-2.0f) * f4, 0.0f));
        hn3Var.b();
    }

    public static final d52 b(wv0 wv0Var) {
        wv0Var.getClass();
        switch (wv0Var.ordinal()) {
            case u42.s /* 0 */:
                return (d52) a.getValue();
            case 1:
                return uf2.o();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return (d52) b.getValue();
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return (d52) c.getValue();
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return (d52) d.getValue();
            case 5:
                return (d52) e.getValue();
            case 6:
                return (d52) f.getValue();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return (d52) g.getValue();
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return (d52) h.getValue();
            case 9:
                return (d52) uf2.h0.getValue();
            default:
                g24.c();
                return null;
        }
    }

    public static final d52 c(String str, bg1 bg1Var) {
        c52 c52Var = new c52(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        bg1Var.k(new et1(c52Var));
        return c52Var.b();
    }

    public static final void d(hn3 hn3Var, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f2 + f6;
        hn3Var.e(f7, f3);
        float f8 = f4 - f6;
        hn3Var.d(f8, f3);
        float f9 = f3 + f6;
        hn3Var.a(f6, f6, false, true, f4, f9);
        float f10 = f5 - f6;
        hn3Var.d(f4, f10);
        hn3Var.a(f6, f6, false, true, f8, f5);
        hn3Var.d(f7, f5);
        hn3Var.a(f6, f6, false, true, f2, f10);
        hn3Var.d(f2, f9);
        hn3Var.a(f6, f6, false, true, f7, f3);
        hn3Var.b();
    }
}
