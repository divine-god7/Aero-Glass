package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ya0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ya0(int i, Integer num, Integer num2, bg1 bg1Var, zf1 zf1Var, g53 g53Var, int i2) {
        this.o = (byte) 2;
        this.p = i;
        this.q = num;
        this.r = num2;
        this.s = bg1Var;
        this.t = zf1Var;
        this.u = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.p;
        Object obj3 = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        t45 t45Var = t45.a;
        Object obj7 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i) | 1;
                ((ab0) obj7).p(this.r, this.s, this.t, this.u, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                cg0.a((Set) obj7, (si1) obj6, (bg1) obj5, (zf1) obj4, (yf) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(196609);
                wm0.g(this.p, (Integer) obj7, (Integer) obj6, (bg1) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, Z2);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                lw6.a((String) obj7, (si1) obj6, (zf1) obj5, (zf1) obj4, (yf) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                bx6.b((g53) obj6, (mp) obj5, (pp) obj4, (t57) obj3, (ab0) obj7, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                uy6.c((cz4) obj7, (si1) obj6, (zf1) obj5, (String) obj4, (String) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                bz2.o((si1) obj7, (d52) obj6, (String) obj5, (String) obj4, (Float) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                pk4.a((a25) obj7, (y15) obj6, (Float) obj5, (Float) obj4, (j81) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                da5.a((si1) obj7, (bg1) obj6, (zf1) obj5, (g53) obj4, (yf) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                ac5.b((si1) obj7, (zf1) obj6, (g53) obj5, (z8) obj4, (yf) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                tg5.a((si1) obj7, (d52) obj6, (String) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ya0(g53 g53Var, mp mpVar, pp ppVar, t57 t57Var, ab0 ab0Var, int i) {
        this.o = (byte) 4;
        this.r = g53Var;
        this.s = mpVar;
        this.t = ppVar;
        this.u = t57Var;
        this.q = ab0Var;
        this.p = i;
    }

    public /* synthetic */ ya0(cz4 cz4Var, si1 si1Var, zf1 zf1Var, String str, String str2, int i) {
        this.o = (byte) 5;
        this.q = cz4Var;
        this.r = si1Var;
        this.s = zf1Var;
        this.t = str;
        this.u = str2;
        this.p = i;
    }

    public /* synthetic */ ya0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.u = obj5;
        this.p = i;
    }
}
