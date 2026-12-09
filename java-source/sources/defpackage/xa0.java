package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xa0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ xa0(int i, yy1 yy1Var, List list, bg1 bg1Var, bg1 bg1Var2, int i2) {
        this.o = (byte) 3;
        this.p = i;
        this.q = yy1Var;
        this.r = list;
        this.s = bg1Var;
        this.t = bg1Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.p;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        t45 t45Var = t45.a;
        Object obj6 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i) | 1;
                ((ab0) obj6).o(this.r, this.s, this.t, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                bz2.g((si1) obj6, (zb3) obj5, (mw2) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).intValue();
                rf3.w((List) obj6, (ef4) obj5, (z8) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                re4.i(this.p, (yy1) obj6, (List) obj5, (bg1) obj4, (bg1) obj3, (ih1) obj, Z2);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                xf6.o((dm3) obj6, (si1) obj5, (bg1) obj4, (zf1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                s05.b((xz4) obj6, (yy0) obj5, (zf1) obj4, (ed5) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                yb5.h((ve1) obj6, (String) obj5, (String) obj4, (fy) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ac5.c((si1) obj6, (zf1) obj5, (g53) obj4, (yf) obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ xa0(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = i;
    }
}
