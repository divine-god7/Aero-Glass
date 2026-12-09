package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dz implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ dz(int i, Object obj, byte b) {
        this.o = b;
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        float f = 1.0f;
        float f2 = 0.0f;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                fz fzVar = (fz) obj2;
                eg egVar = (eg) obj;
                egVar.getClass();
                if (fzVar.e == i) {
                    fzVar.a.i(((Number) egVar.e.getValue()).floatValue());
                } else {
                    egVar.a();
                }
                return t45Var;
            case 1:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue = ((Number) ((hn4) obj2).getValue()).floatValue() - (i * 0.12f);
                if (0.0f <= floatValue && floatValue <= 0.3f) {
                    f2 = (float) Math.sin((floatValue / 0.3f) * 3.1415927f);
                }
                float f3 = (f2 * 0.08f) + 1.0f;
                t24Var.p(f3);
                t24Var.q(f3);
                t24Var.F(o15.b);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zf1 zf1Var = (zf1) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                if (i == 2) {
                    f = ((Number) zf1Var.a()).floatValue();
                } else if (i != 3) {
                    f = 0.0f;
                }
                h01.a0(h01Var, x92.G(et0.b, ro.a, f), 0.0f, 0L, 0.0f, null, 126);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean l1 = ((zc1) obj).l1(i);
                ((ez3) obj2).o = Boolean.valueOf(l1);
                return Boolean.valueOf(l1);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                co2 co2Var = (co2) obj;
                cq0 cq0Var = ((ym2) obj2).a;
                xi4 x = x92.x();
                x92.Z(x, x92.I(x), x != null ? x.e() : null);
                cq0Var.getClass();
                int i2 = co2Var.a;
                int i3 = i2 != -1 ? i2 : 2;
                for (int i4 = 0; i4 < i3; i4++) {
                    co2Var.a(i + i4);
                }
                return t45Var;
            case 5:
                return Boolean.valueOf(((List) obj).addAll(i, (Collection) obj2));
            default:
                vy3 vy3Var = (vy3) obj;
                vy3Var.getClass();
                ((zz0) obj2).a.put(Integer.valueOf(i), vy3Var);
                return t45Var;
        }
    }

    public /* synthetic */ dz(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }
}
