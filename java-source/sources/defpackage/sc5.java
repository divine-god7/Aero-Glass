package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sc5 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ bg1 t;

    public /* synthetic */ sc5(ll1 ll1Var, String str, float f, bg1 bg1Var, String str2) {
        this.o = (byte) 2;
        this.p = ll1Var;
        this.r = str;
        this.q = f;
        this.t = bg1Var;
        this.s = str2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.p;
        int i = 0;
        switch (b) {
            case u42.s /* 0 */:
                ArrayList arrayList = (ArrayList) obj6;
                r40 r40Var = (r40) obj5;
                si1 si1Var = (si1) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    y80 a = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, d53Var);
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
                    nv4.b(ho4.d(2131756087, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
                    bx6.a(null, new np(12.0f, true, new kp((byte) 0)), new np(16.0f, true, new kp((byte) 0)), null, 0, 0, d7.I(1216177195, new sc5(arrayList, this.q, r40Var, si1Var, this.t, (byte) 1), ih1Var), ih1Var, 1573296, 57);
                    ih1Var.q(true);
                    break;
                }
            case 1:
                ArrayList arrayList2 = (ArrayList) obj6;
                r40 r40Var2 = (r40) obj5;
                si1 si1Var2 = (si1) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((ub1) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj7 = arrayList2.get(i);
                        i++;
                        xc5.a((uq1) obj7, this.q, r40Var2, si1Var2, this.t, ih1Var2, 0);
                    }
                    break;
                }
            default:
                ll1 ll1Var = (ll1) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                w44 w44Var = (w44) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                w44Var.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(w44Var) ? 4 : 2;
                }
                if (!ih1Var3.U(1 & intValue3, (intValue3 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    iw4 iw4Var = uo.j;
                    nv4.b(str, null, ll1Var.b, 0L, 0L, null, 0L, 0, false, 1, 0, iw4Var, ih1Var3, 0, 24576, 114682);
                    ez6.a(this.q, this.t, w44Var.a(d53Var), null, 0, false, ih1Var3, 0, 56);
                    nv4.b(str2, null, ll1Var.b, 0L, 0L, null, 0L, 0, false, 1, 0, iw4Var, ih1Var3, 0, 24576, 114682);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ sc5(ArrayList arrayList, float f, r40 r40Var, si1 si1Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = arrayList;
        this.q = f;
        this.r = r40Var;
        this.s = si1Var;
        this.t = bg1Var;
    }
}
