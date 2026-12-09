package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ii implements pg1 {
    public final /* synthetic */ byte o = 5;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ii(s01 s01Var, si1 si1Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, bg1 bg1Var, boolean z, int i) {
        this.s = s01Var;
        this.q = si1Var;
        this.t = s32Var;
        this.u = pg1Var;
        this.v = pg1Var2;
        this.r = bg1Var;
        this.p = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.r;
        Object obj7 = this.q;
        Object obj8 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                mj.e((s01) obj8, (si1) obj7, (s32) obj5, (pg1) obj4, (pg1) obj3, (bg1) obj6, this.p, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                qm.d((String) obj8, this.p, (si1) obj7, (zf1) obj5, (bg1) obj6, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(3073));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                jg0.a((si1) obj7, (zf1) obj8, (g53) obj5, (eg0) obj4, (pb2) obj3, this.p, (qg0) obj6, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                rl0.a((j12) obj8, (List) obj7, this.p, (rd4) obj5, (zf1) obj4, (bg1) obj6, (zf1) obj3, (ih1) obj, e44.Z(196609));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                qr2 qr2Var = (qr2) obj8;
                hi1 hi1Var = (hi1) obj5;
                si1 si1Var = (si1) obj7;
                zf1 zf1Var = (zf1) obj4;
                ku1 ku1Var = (ku1) obj3;
                zf1 zf1Var2 = (zf1) obj6;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    g53 E = u42.E(e44.a0(th4.d(d53.a, 1.0f), new qr2(qr2Var, 15)), 16.0f, 0.0f, 2);
                    y80 a = w80.a(x92.b, g70.B, ih1Var, 0);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, E);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    boolean z = this.p;
                    uy6.b(!z ? hi1Var : null, si1Var, zf1Var, null, ih1Var, 0);
                    yz6.a(!z ? ku1Var : null, si1Var, zf1Var2, null, ih1Var, 0);
                    ih1Var.q(true);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                ng3.d((bv4) obj8, this.p, (si1) obj7, (bg1) obj6, (zf1) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ii(si1 si1Var, zf1 zf1Var, g53 g53Var, eg0 eg0Var, pb2 pb2Var, boolean z, qg0 qg0Var, int i) {
        this.q = si1Var;
        this.s = zf1Var;
        this.t = g53Var;
        this.u = eg0Var;
        this.v = pb2Var;
        this.p = z;
        this.r = qg0Var;
    }

    public /* synthetic */ ii(j12 j12Var, List list, boolean z, rd4 rd4Var, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, int i) {
        this.s = j12Var;
        this.q = list;
        this.p = z;
        this.t = rd4Var;
        this.u = zf1Var;
        this.r = bg1Var;
        this.v = zf1Var2;
    }

    public /* synthetic */ ii(qr2 qr2Var, hi1 hi1Var, si1 si1Var, zf1 zf1Var, ku1 ku1Var, zf1 zf1Var2, boolean z) {
        this.s = qr2Var;
        this.t = hi1Var;
        this.q = si1Var;
        this.u = zf1Var;
        this.v = ku1Var;
        this.r = zf1Var2;
        this.p = z;
    }

    public /* synthetic */ ii(bv4 bv4Var, boolean z, si1 si1Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, int i) {
        this.s = bv4Var;
        this.p = z;
        this.q = si1Var;
        this.r = bg1Var;
        this.t = zf1Var;
        this.u = zf1Var2;
        this.v = g53Var;
    }

    public /* synthetic */ ii(String str, boolean z, si1 si1Var, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, g53 g53Var, int i) {
        this.s = str;
        this.p = z;
        this.q = si1Var;
        this.t = zf1Var;
        this.r = bg1Var;
        this.u = zf1Var2;
        this.v = g53Var;
    }
}
