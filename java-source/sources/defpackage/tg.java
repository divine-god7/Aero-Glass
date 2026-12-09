package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tg implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ tg(o50 o50Var, si1 si1Var, int i) {
        this.o = (byte) 2;
        this.q = o50Var;
        this.r = si1Var;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                vg.a((rg) obj4, (List) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                e20.a((d20) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                y50.e((o50) obj4, (si1) obj3, d53.a, 76, (ih1) obj, Z);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                et0.a((fu0) obj4, (zf1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                eu0.i((fu0) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                t61.f((a00) obj4, (fb2) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                t61.b((a00) obj4, (yy1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                mi1.a((a00) obj4, (zy1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                b33.d((yf) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                eb2.i((ra2) obj4, (zf1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                ((hm2) obj4).d(i, obj3, (ih1) obj, e44.Z(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ((so2) obj4).d(i, obj3, (ih1) obj, e44.Z(1));
                break;
            case w17.c /* 12 */:
                ((Integer) obj2).getClass();
                ez4.a((fu0) obj4, (os0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                fl5.e((p12) obj4, (gd5) obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ tg(nn2 nn2Var, int i, Object obj, int i2, byte b) {
        this.o = b;
        this.q = nn2Var;
        this.p = i;
        this.r = obj;
    }

    public /* synthetic */ tg(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = i;
    }
}
