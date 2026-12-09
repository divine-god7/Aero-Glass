package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kb implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ kb(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.p;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                jm6.a((uc3) obj5, (h4) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                b60.a(Z, (bg1) obj5, (bg1) obj3, (ih1) obj, (g53) obj4);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                oo6.a((g53) obj5, (ww3) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                le0.a((ge0) obj5, (g53) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).intValue();
                vq0.c((ut4) obj5, (ht4) obj4, (zf1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ns0.a((fu0) obj5, (d52) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                et0.l((fu0) obj5, (g53) obj4, (pg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                mt0.h((fu0) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                t61.a((a00) obj5, (o50) obj4, (si1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                zk1.d((si1) obj5, (al1) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                sn1.a((ArrayList) obj5, this.p, (bg1) obj4, (g53) obj3, (ih1) obj, Z2);
                break;
            case 11:
                ((Integer) obj2).getClass();
                rf3.n((String) obj5, (ym4) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case w17.c /* 12 */:
                ((Integer) obj2).intValue();
                rf3.e((String) obj5, (si1) obj4, (zf1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                rf3.s((cm4) obj5, (si1) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                bh4.c((vg4) obj5, (kd5) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case ho4.e /* 15 */:
                ((Integer) obj2).getClass();
                d66.a((si1) obj5, (String) obj4, (hm4) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((uv4) obj5).b((Object[]) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(385);
                oh6.a((x41) obj5, this.p, (bg1) obj4, (g53) obj3, (ih1) obj, Z3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ kb(Object obj, int i, bg1 bg1Var, g53 g53Var, int i2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
        this.r = bg1Var;
        this.s = g53Var;
    }
}
