package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class g80 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ g80(bg1 bg1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                break;
            case 1:
                List list = wm0.b;
                ((bg1) w83Var.getValue()).k(bg1Var.k(Float.valueOf(Float.intBitsToFloat((int) (((qc3) obj).a >> 32)))));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Float f = (Float) obj;
                f.getClass();
                ((bg1) w83Var.getValue()).k(bg1Var.k(f));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                lm4 lm4Var = sx2.a;
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                vy3 p = w70.p(ok2Var, true);
                w83Var.setValue(new qc3(p.f()));
                bg1Var.k(p);
                break;
            default:
                r40 r40Var = (r40) obj;
                r40Var.getClass();
                w83Var.setValue(r40Var);
                bg1Var.k(r40Var);
                break;
        }
        return t45Var;
    }
}
